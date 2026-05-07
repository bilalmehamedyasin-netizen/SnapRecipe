package com.example.snaprecipe

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.remember
import androidx.core.content.FileProvider
import com.example.snaprecipe.camera.CameraManager
import com.example.snaprecipe.ui.Screens.ResultScreen
import com.example.snaprecipe.ui.theme.SnapRecipeTheme
import com.example.snaprecipe.utils.ImageUtils
import com.example.snaprecipe.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val cameraManager = CameraManager(this)

        setContent {
            val context = this
            val photoFile = remember { cameraManager.createImageFile() }
            val photoUri = remember {
                FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    photoFile
                )
            }

            val takePhotoLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.TakePicture()
            ) { success ->
                if (success) {
                    val base64 = ImageUtils.encodeToBase64(photoFile)
                    viewModel.analyze(base64)
                }
            }

            val pickImageLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.GetContent()
            ) { uri: Uri? ->
                uri?.let {
                    val base64 = ImageUtils.encodeUriToBase64(context, it)
                    base64?.let { viewModel.analyze(it) }
                }
            }

            SnapRecipeTheme(
                darkTheme = true,
                dynamicColor = false
            ) {
                ResultScreen(
                    resultText = viewModel.uiState,
                    selectedLanguage = viewModel.selectedLanguage,
                    onLanguageChange = { viewModel.selectedLanguage = it },
                    onTakePhoto = {
                        takePhotoLauncher.launch(photoUri)
                    },
                    onUploadImage = {
                        pickImageLauncher.launch("image/*")
                    }
                )
            }
        }
    }
}
