package com.vibrantimpact.discoverbanff.ui.components

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Interactive certificate overlay allowing the player to enter their name,
 * review run stats and date, and save a PNG copy to the device gallery.
 */
@Composable
fun ResearcherCertificateOverlay(
    photoCount: Int,
    totalPhotoCount: Int,
    hasGoldNugget: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var playerName by remember { mutableStateOf("") }
    var isSaving by remember { mutableStateOf(false) }

    val formattedDate = remember {
        SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date())
    }

    val runSummaryText = remember(photoCount, totalPhotoCount, hasGoldNugget) {
        val nuggetStatus = if (hasGoldNugget) "Gold Nugget Found" else "No Nugget"
        "$photoCount/$totalPhotoCount Photos • $nuggetStatus"
    }

    val certificateResId = remember {
        context.resources.getIdentifier("certificate", "drawable", context.packageName)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.8f))
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .background(Color(0xFF1B2028), RoundedCornerShape(24.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Master Lorekeeper Certificate",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close Certificate",
                        tint = Color.White
                    )
                }
            }

            if (certificateResId != 0) {
                Image(
                    painter = painterResource(id = certificateResId),
                    contentDescription = "Certificate of Master Lorekeeper",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 260.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
            }

            OutlinedTextField(
                value = playerName,
                onValueChange = { playerName = it },
                label = { Text("Your Name") },
                placeholder = { Text("e.g. Steph") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.06f), RoundedCornerShape(14.dp))
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Run Summary: $runSummaryText",
                    fontSize = 13.sp,
                    color = Color(0xFFFFD54F),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Date: $formattedDate",
                    fontSize = 13.sp,
                    color = Color.LightGray
                )
            }

            Button(
                enabled = !isSaving,
                onClick = {
                    val finalName = playerName.trim().ifEmpty { "Banff Explorer" }
                    isSaving = true
                    coroutineScope.launch {
                        val savedOk = withContext(Dispatchers.IO) {
                            saveCertificateBitmapToGallery(
                                context = context,
                                drawableResId = certificateResId,
                                playerName = finalName,
                                runSummary = runSummaryText,
                                dateText = formattedDate
                            )
                        }
                        isSaving = false
                        Toast.makeText(
                            context,
                            if (savedOk) "Saved certificate to Photos!" else "Could not save certificate.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(imageVector = Icons.Default.Download, contentDescription = null)
                Text(
                    text = if (isSaving) "  Saving..." else "  Download Certificate",
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Close")
            }
        }
    }
}

private fun saveCertificateBitmapToGallery(
    context: Context,
    drawableResId: Int,
    playerName: String,
    runSummary: String,
    dateText: String
): Boolean {
    if (drawableResId == 0) return false

    val boundsOptions = BitmapFactory.Options().apply {
        inJustDecodeBounds = true
    }
    BitmapFactory.decodeResource(context.resources, drawableResId, boundsOptions)

    // Target a crisp 2000px width export so saving is fast and light on memory
    val targetWidth = 2000
    val sampleSize = maxOf(1, boundsOptions.outWidth / targetWidth)

    val decodeOptions = BitmapFactory.Options().apply {
        inSampleSize = sampleSize
        inMutable = true
    }

    val decodedBitmap = BitmapFactory.decodeResource(context.resources, drawableResId, decodeOptions) ?: return false
    val aspectRatio = if (decodedBitmap.width > 0) {
        decodedBitmap.height.toFloat() / decodedBitmap.width.toFloat()
    } else {
        0.67f
    }
    val targetHeight = (targetWidth * aspectRatio).toInt().coerceAtLeast(1)

    val exportBitmap = if (decodedBitmap.width != targetWidth || decodedBitmap.height != targetHeight) {
        val scaled = Bitmap.createScaledBitmap(decodedBitmap, targetWidth, targetHeight, true)
        if (scaled != decodedBitmap) {
            decodedBitmap.recycle()
        }
        scaled
    } else {
        decodedBitmap
    }

    val canvas = Canvas(exportBitmap)
    val width = exportBitmap.width.toFloat()
    val height = exportBitmap.height.toFloat()

    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.rgb(34, 30, 24)
        textSize = height * 0.032f
        typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC)
    }

    // Aligned to the underline blanks below the labels on certificate.jpg
    canvas.drawText(playerName, width * 0.39f, height * 0.717f, textPaint)
    canvas.drawText(runSummary, width * 0.40f, height * 0.782f, textPaint)
    canvas.drawText(dateText, width * 0.28f, height * 0.855f, textPaint)

    val values = ContentValues().apply {
        put(MediaStore.Images.Media.DISPLAY_NAME, "DiscoverBanff_Lorekeeper_Certificate.png")
        put(MediaStore.Images.Media.MIME_TYPE, "image/png")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/DiscoverBanff")
            put(MediaStore.Images.Media.IS_PENDING, 1)
        }
    }

    val resolver = context.contentResolver
    val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: run {
        exportBitmap.recycle()
        return false
    }

    return try {
        resolver.openOutputStream(uri)?.use { outputStream ->
            exportBitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
        } ?: return false

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.clear()
            values.put(MediaStore.Images.Media.IS_PENDING, 0)
            resolver.update(uri, values, null, null)
        }
        true
    } catch (_: Exception) {
        false
    } finally {
        exportBitmap.recycle()
    }
}