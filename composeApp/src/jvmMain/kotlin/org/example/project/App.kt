package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import proglangproject.composeapp.generated.resources.Res
import proglangproject.composeapp.generated.resources.compose_multiplatform
import java.io.File
import javax.swing.JFileChooser
import javax.swing.SwingUtilities

@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        var change: () ->Unit = {showContent = true}
        if (showContent == false){
            Landing(change)
        }
        else{
            second()
        }



        }
    }


@Composable
fun ArtistCard(){
    Text("Welcome ")
    Text("File Compression / Decompression")
}

@Composable
fun Landing(change :()->Unit){
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ArtistCard()
        Button(onClick = change){
            Text("Get Started")
        }
    }
}

@Composable
fun second (){
    var pickedFile by remember {
        mutableStateOf<File?>(null)
    }
    Column( modifier = Modifier
        .background(MaterialTheme.colorScheme.primaryContainer)
        .safeContentPadding()
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){


        Text("Please Choose the file you want to compress or Decompress")
        FilePickerButton { file ->
            pickedFile = file
        }

        if (pickedFile != null) {
            Text("Picked: ${pickedFile!!.absolutePath}")
        }

    }
}




@Composable
fun FilePickerButton(onFilePicked: (File?) -> Unit) {
    Button(onClick = {

        SwingUtilities.invokeLater {
            val chooser = JFileChooser()
            chooser.dialogTitle = "Select a file"
            val result = chooser.showOpenDialog(null)
            val file = if (result == JFileChooser.APPROVE_OPTION) chooser.selectedFile else null

            onFilePicked(file)
        }
    }) {
        Text("Pick file")
    }
}