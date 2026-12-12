package com.drdisagree.teledrive.presentation.preview

import android.graphics.Color
import android.graphics.RectF
import android.graphics.pdf.PdfRenderer
import android.os.Build
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.core.graphics.createBitmap
import com.drdisagree.teledrive.presentation.common.add
import com.drdisagree.teledrive.presentation.components.ErrorState
import com.drdisagree.teledrive.presentation.components.LoadingState
import com.drdisagree.teledrive.resources.Res
import com.drdisagree.teledrive.resources.common_cancel
import com.drdisagree.teledrive.resources.preview_pdf_password_title
import com.drdisagree.teledrive.resources.preview_pdf_password_message
import com.drdisagree.teledrive.resources.preview_pdf_password_label
import com.drdisagree.teledrive.resources.preview_pdf_password_wrong
import com.drdisagree.teledrive.resources.preview_pdf_unlock
import com.drdisagree.teledrive.resources.preview_pdf_show_password
import com.drdisagree.teledrive.resources.preview_pdf_hide_password
import com.drdisagree.teledrive.resources.preview_page_number
import com.drdisagree.teledrive.resources.preview_pdf_open_failed
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.stringResource

/**
 * Rendering is serialized because PdfRenderer is not thread-safe; bitmaps are kept only while
 * visible.
 */
@Composable
fun PdfPreview(path: String, isActivePage: Boolean = true, modifier: Modifier = Modifier) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val scale = remember(path) { Animatable(1f) }
    val offset = remember(path) { Animatable(Offset.Zero, Offset.VectorConverter) }
    var viewport by remember(path) { mutableStateOf(IntSize.Zero) }
    var result by remember(path) { mutableStateOf<PdfOpenResult?>(null) }
    var wrongPassword by remember(path) { mutableStateOf(false) }
    var showDialog by remember(path) { mutableStateOf(true) }
    val disposed = remember(path) { AtomicBoolean(false) }
    val opening = remember(path) { AtomicBoolean(false) }
    val renderMutex = remember(path) { Mutex() }

    fun open(password: String?) {
        if (!opening.compareAndSet(false, true)) return
        result = null
        scope.launch(Dispatchers.IO) {
            val opened = openPdfDocument(path, password)
            // A document opened after navigation must still be closed even if this job was cancelled.
            withContext(NonCancellable + Dispatchers.Main.immediate) {
                opening.set(false)
                if (disposed.get() || !scope.isActive) {
                    (opened as? PdfOpenResult.Open)?.handle?.close()
                } else {
                    wrongPassword = password != null && opened == PdfOpenResult.PasswordRequired
                    result = opened
                }
            }
        }
    }

    DisposableEffect(path) {
        open(null)
        onDispose {
            disposed.set(true)
            runCatching { (result as? PdfOpenResult.Open)?.handle?.close() }
        }
    }

    val current = result
    when (current) {
        null -> {
            LoadingState(modifier = modifier)
            return
        }
        PdfOpenResult.Failed -> {
            ErrorState(message = stringResource(Res.string.preview_pdf_open_failed), modifier = modifier)
            return
        }
        PdfOpenResult.PasswordRequired -> {
            ErrorState(
                message = stringResource(Res.string.preview_pdf_password_title),
                modifier = modifier,
                onRetry = { showDialog = true }
            )
            if (showDialog && isActivePage) {
                PdfPasswordDialog(
                    wrongPassword = wrongPassword,
                    onDismiss = { showDialog = false },
                    onUnlock = { password -> open(password) }
                )
            }
            return
        }
        is PdfOpenResult.Open -> Unit
    }
    val document = current.handle

    Box(
        modifier = modifier
            .fillMaxSize()
            .onSizeChanged { viewport = it }
            .pointerInput(path) {
                detectTapGestures(
                    onDoubleTap = { tapOffset ->
                        val zoomedIn = scale.value > 1f
                        val target = if (zoomedIn) 1f else DOUBLE_TAP_SCALE
                        val focus = if (zoomedIn) {
                            Offset.Zero
                        } else {
                            clampPdfOffset(
                                Offset(
                                    (viewport.width / 2f - tapOffset.x) * (target - 1f),
                                    (viewport.height / 2f - tapOffset.y) * (target - 1f)
                                ),
                                target,
                                viewport
                            )
                        }
                        scope.launch {
                            launch { scale.animateTo(target, tween(ZOOM_ANIMATION_MS)) }
                            launch { offset.animateTo(focus, tween(ZOOM_ANIMATION_MS)) }
                        }
                    }
                )
            }
            .pointerInput(path) {
                detectTransformGestures(panZoomLock = true) { _, pan, zoom, _ ->
                    val target = (scale.value * zoom).coerceIn(1f, MAX_SCALE)
                    val moved = if (target > 1f) {
                        clampPdfOffset(offset.value + pan, target, viewport)
                    } else {
                        Offset.Zero
                    }
                    scope.launch {
                        launch { scale.snapTo(target) }
                        launch { offset.snapTo(moved) }
                    }
                }
            }
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale.value
                    scaleY = scale.value
                    translationX = offset.value.x
                    translationY = offset.value.y
                },
            contentPadding = WindowInsets.systemBars
                .asPaddingValues()
                .add(top = PreviewTopBarHeight + 8.dp, bottom = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(count = document.pageCount, key = { it }) { pageIndex ->
                PdfPage(
                    document = document,
                    renderMutex = renderMutex,
                    pageIndex = pageIndex,
                    onJumpToPage = { target ->
                        scope.launch { listState.animateScrollToItem(target) }
                    }
                )
            }
        }
    }
}

@Composable
private fun PdfPage(
    document: PdfDocumentHandle,
    renderMutex: Mutex,
    pageIndex: Int,
    onJumpToPage: (Int) -> Unit
) {
    val uriHandler = LocalUriHandler.current
    val rendered by produceState<RenderedPage?>(initialValue = null, document, pageIndex) {
        value = withContext(Dispatchers.IO) {
            renderMutex.withLock {
                runCatching {
                    document.access {
                        when (document) {
                            is PdfDocumentHandle.Platform -> document.renderer.openPage(pageIndex).use { page ->
                                val scale = TARGET_WIDTH.toFloat() / page.width
                                val bitmap = createBitmap(TARGET_WIDTH, (page.height * scale).toInt().coerceAtLeast(1))
                                bitmap.eraseColor(Color.WHITE)
                                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                                RenderedPage(bitmap, linksOf(page))
                            }
                            is PdfDocumentHandle.Protected -> document.document.openPage(pageIndex)?.use { page ->
                                val width = page.getPageWidthPoint().coerceAtLeast(1)
                                val height = page.getPageHeightPoint().coerceAtLeast(1)
                                val targetHeight = (height.toFloat() * TARGET_WIDTH / width).toInt().coerceAtLeast(1)
                                val bitmap = createBitmap(TARGET_WIDTH, targetHeight)
                                bitmap.eraseColor(Color.WHITE)
                                page.renderPageBitmap(bitmap, 0, 0, TARGET_WIDTH, targetHeight, renderAnnot = true)
                                val links = runCatching {
                                    page.getPageLinks().map { link ->
                                        val a = page.mapPageCoordsToDevice(0, 0, TARGET_WIDTH, targetHeight, 0,
                                            link.bounds.left.toDouble(), link.bounds.top.toDouble())
                                        val b = page.mapPageCoordsToDevice(0, 0, TARGET_WIDTH, targetHeight, 0,
                                            link.bounds.right.toDouble(), link.bounds.bottom.toDouble())
                                        RectF(minOf(a.x, b.x).toFloat(), minOf(a.y, b.y).toFloat(),
                                            maxOf(a.x, b.x).toFloat(), maxOf(a.y, b.y).toFloat())
                                            .toLink(TARGET_WIDTH.toFloat(), targetHeight.toFloat(), link.uri, link.destPageIdx)
                                    }
                                }.getOrDefault(emptyList())
                                RenderedPage(bitmap, links)
                            }
                        }
                    }
                }.getOrNull()
            }
        }
    }

    val page = rendered
    if (page == null) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(PLACEHOLDER_RATIO)
        )
        return
    }

    val ratio = page.bitmap.width.toFloat() / page.bitmap.height
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(ratio)
    ) {
        Image(
            bitmap = page.bitmap.asImageBitmap(),
            contentDescription = stringResource(Res.string.preview_page_number, pageIndex + 1),
            modifier = Modifier.fillMaxSize()
        )
        page.links.forEach { link ->
            val linkLabel = link.uri
                ?: link.targetPage?.let { stringResource(Res.string.preview_page_number, it + 1) }
            Box(
                modifier = Modifier
                    .offset(x = maxWidth * link.left, y = maxHeight * link.top)
                    .size(
                        width = maxWidth * (link.right - link.left),
                        height = maxHeight * (link.bottom - link.top)
                    )
                    .clickable(role = Role.Button) {
                        link.uri?.let { uri ->
                            if (uri.substringBefore(':').lowercase() in setOf("http", "https")) {
                                runCatching { uriHandler.openUri(uri) }
                            }
                        }
                            ?: link.targetPage?.let(onJumpToPage)
                    }
                    .semantics { linkLabel?.let { contentDescription = it } }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PdfPasswordDialog(
    wrongPassword: Boolean,
    onDismiss: () -> Unit,
    onUnlock: (String) -> Unit
) {
    // Deliberately not rememberSaveable: never persist the password through saved state.
    var password by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }
    fun submit() {
        if (password.isNotEmpty()) {
            val entered = password
            password = ""
            onUnlock(entered)
        }
    }
    AlertDialog(
        onDismissRequest = { password = ""; onDismiss() },
        title = { Text(stringResource(Res.string.preview_pdf_password_title)) },
        text = {
            Column {
                Text(
                    text = stringResource(Res.string.preview_pdf_password_message),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(stringResource(Res.string.preview_pdf_password_label)) },
                    singleLine = true,
                    isError = wrongPassword,
                    supportingText = if (wrongPassword) {
                        { Text(stringResource(Res.string.preview_pdf_password_wrong)) }
                    } else null,
                    visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { submit() }),
                    trailingIcon = {
                        IconButton(onClick = { visible = !visible }) {
                            Icon(
                                imageVector = if (visible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                contentDescription = stringResource(
                                    if (visible) Res.string.preview_pdf_hide_password else Res.string.preview_pdf_show_password
                                )
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { submit() }, enabled = password.isNotEmpty(), shapes = ButtonDefaults.shapes()) {
                Text(stringResource(Res.string.preview_pdf_unlock))
            }
        },
        dismissButton = {
            OutlinedButton(onClick = { password = ""; onDismiss() }, shapes = ButtonDefaults.shapes()) {
                Text(stringResource(Res.string.common_cancel))
            }
        }
    )
}

/**
 * The platform only exposes link rectangles from Android 15; older releases render without them
 * rather than ship a parser.
 */
private fun linksOf(page: PdfRenderer.Page): List<PdfLink> {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) return emptyList()
    val width = page.width.toFloat()
    val height = page.height.toFloat()
    if (width <= 0f || height <= 0f) return emptyList()

    return runCatching {
        val external = page.linkContents.flatMap { content ->
            content.bounds.map { bounds -> bounds to content.uri.toString() }
        }.map { (bounds, uri) -> bounds.toLink(width, height, uri = uri) }

        val internal = page.gotoLinks.flatMap { content ->
            content.bounds.map { bounds -> bounds to content.destination.pageNumber }
        }.map { (bounds, target) -> bounds.toLink(width, height, targetPage = target) }

        external + internal
    }.getOrDefault(emptyList())
}

private fun RectF.toLink(
    pageWidth: Float,
    pageHeight: Float,
    uri: String? = null,
    targetPage: Int? = null
): PdfLink = PdfLink(
    left = (left / pageWidth).coerceIn(0f, 1f),
    top = (top / pageHeight).coerceIn(0f, 1f),
    right = (right / pageWidth).coerceIn(0f, 1f),
    bottom = (bottom / pageHeight).coerceIn(0f, 1f),
    uri = uri,
    targetPage = targetPage
)

private const val TARGET_WIDTH = 1080
private const val PLACEHOLDER_RATIO = 0.7f

private fun clampPdfOffset(target: Offset, scale: Float, viewport: IntSize): Offset {
    val maxX = viewport.width * (scale - 1f) / 2f
    val maxY = viewport.height * (scale - 1f) / 2f
    return Offset(
        x = target.x.coerceIn(-maxX, maxX),
        y = target.y.coerceIn(-maxY, maxY)
    )
}

private const val MAX_SCALE = 6f
private const val DOUBLE_TAP_SCALE = 2.5f
private const val ZOOM_ANIMATION_MS = 250
