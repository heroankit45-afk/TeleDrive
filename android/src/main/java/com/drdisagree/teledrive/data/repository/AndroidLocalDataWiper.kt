package com.drdisagree.teledrive.data.repository

import android.content.Context
import com.drdisagree.teledrive.core.common.SafeLog
import com.drdisagree.teledrive.core.crypto.CryptoKeys
import com.drdisagree.teledrive.core.crypto.WrappedKeyRepository
import com.drdisagree.teledrive.data.local.database.TeleDriveDatabase
import com.drdisagree.teledrive.domain.repository.CacheRepository
import com.drdisagree.teledrive.domain.repository.SettingsRepository
import java.io.File

/**
 * Rows point at messages in a channel the next account cannot read, so logging out leaves no index;
 * Telegram files stay untouched.
 */
class AndroidLocalDataWiper(
    private val context: Context,
    private val database: TeleDriveDatabase,
    private val cacheRepository: CacheRepository,
    private val wrappedKeyRepository: WrappedKeyRepository,
    private val settingsRepository: SettingsRepository
) : LocalDataWiper {

    override suspend fun wipe() {
        // Turn off account encryption before removing keys. If cleanup fails or the app is killed
        // mid-wipe, no subsequent upload can silently use a stale key with a stale "key backed up" flag.
        settingsRepository.update {
            it.copy(
                encryptFiles = false,
                encryptThumbnails = false,
                keyBackupCreated = false
            )
        }

        // Content and thumbnail keys belong to the Telegram drive being signed out. Remove their
        // disk and in-memory copies before another account can use this process. Keep the TDLib
        // database key: it is a device-local storage key, not a drive encryption key.
        wrappedKeyRepository.delete(CryptoKeys.CONTENT)
        wrappedKeyRepository.delete(CryptoKeys.THUMBNAIL)
        wrappedKeyRepository.delete(CryptoKeys.CACHE)

        runCatching { cacheRepository.clearAll() }
            .onFailure { SafeLog.w(TAG, "Cache clear failed during wipe", it) }

        runCatching { database.clearAllTables() }
            .onFailure { SafeLog.w(TAG, "Database clear failed during wipe", it) }

        for (name in APP_DIRECTORIES) {
            runCatching { File(context.filesDir, name).deleteRecursively() }
        }
        for (name in CACHE_ENTRIES) {
            runCatching { File(context.cacheDir, name).deleteRecursively() }
        }
        SafeLog.d(TAG, "Local drive data and account-scoped encryption state cleared")
    }

    private companion object {
        const val TAG = "LocalDataWiper"

        /** Import staging and generated previews; the key store is left alone. */
        val APP_DIRECTORIES = listOf("imports", "previews", "notes")
        val CACHE_ENTRIES = listOf("drive-photos", "teledrive-log.txt")
    }
}
