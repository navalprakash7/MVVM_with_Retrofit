import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.retrofit_mvvm.viewmodel.ImageViewModel

@OptIn(ExperimentalMaterial3Api::class)


@Composable
@Preview(showSystemUi = true)
fun HomeScreen(viewModel: ImageViewModel = ImageViewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var query by rememberSaveable { mutableStateOf("") }
    var isActive by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFF23CBE0))
    ) {

        // 🔹 Search Bar
        SearchBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            query = query,
            onQueryChange = { newQuery ->
                query = newQuery
                viewModel.updateQuery(newQuery)
            },
            onSearch = {
                isActive = false
            },
            active = isActive,
            onActiveChange = { isActive = it },
            placeholder = {
                Text("Search Images", fontWeight = FontWeight.Bold, color = Color(0xFF000000))
            },
            colors = SearchBarDefaults.colors(
                containerColor = Color(0xFFC6C8C7), // Background color
                dividerColor = Color.Transparent
            )
        ) {
            // You can add suggestions here later
        }

        // 🔹 Content Area
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            // 🔸 Loading
            if (uiState.isLoading) {
                CircularProgressIndicator()
            }

            // 🔸 Error
            else if (uiState.error.isNotEmpty()) {
                Text(text = uiState.error)
            }

            // 🔸 Empty State
            else if (uiState.data.isNullOrEmpty()) {
                Text("Start searching for images 🚀")
            }

            // 🔸 Image List
            else {
                LazyColumn {
                    items(uiState.data!!) { image ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(6.dp)
                        ) {
                            AsyncImage(
                                model = image.largeImageURL,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(220.dp),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }
        }
    }
}
