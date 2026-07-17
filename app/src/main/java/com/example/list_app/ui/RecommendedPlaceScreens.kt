package com.example.list_app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.list_app.R
import com.example.list_app.ui.theme.LIstappTheme
import com.example.list_app.ui.theme.PurpleGrey80

@Composable
fun RecommendedPlace(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.secondary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.image9),
            contentDescription = "Imagem de uma paisagem",
            modifier = Modifier
                .size(350.dp)
        )
        Text(
            text = stringResource(R.string.nome_do_lugar),
            fontSize = 20.sp,
            color = Color.Black,
            modifier = Modifier.padding(top = 8.dp)
        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(16.dp),


        ) {
            Text(
                text = stringResource(R.string.nome),
                fontSize = 20.sp,
                color = Color.Black,
                modifier = Modifier.padding( 8.dp)
            )
            Text(
                text = stringResource(R.string.descricao),
                fontSize = 20.sp,
                color = Color.Black,
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = stringResource(R.string.endereco),
                fontSize = 20.sp,
                color = Color.Black,
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = stringResource(R.string.avaliacao),
                fontSize = 20.sp,
                color = Color.Black,
                modifier = Modifier.padding(8.dp)
            )

        }
    }

}




@Preview
@Composable
fun RecommendedPLacePreview(){
    LIstappTheme() {
        RecommendedPlace()
    }
}