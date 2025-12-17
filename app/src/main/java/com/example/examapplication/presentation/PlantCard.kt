package com.example.examapplication.presentation

import androidx.annotation.Size
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.example.examapplication.domain.models.Plants

@Composable
fun PlantCard(plants: Plants){
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column() {
            val imgState = rememberAsyncImagePainter(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(plants.image)
                    .size(coil.size.Size.ORIGINAL)
                    .build()

            ).state
            if(imgState is AsyncImagePainter.State.Loading){
                CircularProgressIndicator()
            }
            if(imgState is AsyncImagePainter.State.Error){
                CircularProgressIndicator()
            }
            if(imgState is AsyncImagePainter.State.Success){
                Image(
                    painter = imgState.painter,
                    contentDescription = ""
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(plants.name)
            Spacer(modifier = Modifier.height(10.dp))
            Text(plants.description.toString())
            Spacer(modifier = Modifier.height(10.dp))
        }
    }

}