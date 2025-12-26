package com.example.tmdb_movie_list_app

import android.os.Bundle
import android.util.Log
import android.widget.SeekBar
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.tmdb_movie_list_app.Efffect.ShimmerEffect
import com.example.tmdb_movie_list_app.data.api.respository.Viewmodel.MovieDetailsModel
import com.example.tmdb_movie_list_app.data.api.respository.Viewmodel.MovieViewmodel
import com.example.tmdb_movie_list_app.screens.moviedetails
import com.example.tmdb_movie_list_app.utli.Contants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeScreen()

        }
    }
}

@Composable
fun HomeScreen(viewModel: MovieViewmodel = viewModel()) {
    val movieResponse by viewModel.movie.observeAsState()
    val movies = movieResponse?.results ?: emptyList()
    var searchQuery by remember { mutableStateOf("") }








    Column(modifier = Modifier.fillMaxSize()) {
        Text("Welcome to my movies")

        Column(modifier = Modifier, verticalArrangement = Arrangement.Center) {

//            SearchBar(query = searchQuery, onQueryChange = {}) { }
        }





        Spacer(modifier = Modifier.height(15.dp))
        LazyVerticalGrid (
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)

        ) {

            items(movies) { movie ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth().background(brush = ShimmerEffect())
                            ,shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(4.dp), onClick = {
                        movie.id

                    }
                )


                {
                    AsyncImage(
                        model = Contants.Image_URL + movie.posterPath,
                        contentDescription =null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(2f / 3f),
                        contentScale = ContentScale.Crop

                    )

//                    Log.d("movieid",movie.id.toString())

                }


                  val id: Int=movie.id

                detailedscreen(id = 982843)
            }
        }


    }



}

@Composable

fun detailedscreen(viewmodel: MovieDetailsModel=viewModel(),id: Int){
    LaunchedEffect(Unit) {
        viewmodel.moviedetails(982843)
    }



}

