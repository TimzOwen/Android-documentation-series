package com.timzowen.unittwo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.timzowen.unittwo.ui.theme.UnitTwoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitTwoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpaceApp(
                        modifier = Modifier
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceAppPreview() {
    UnitTwoTheme {
        ArtSpaceApp()
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 1280)
@Composable
fun ArtSpaceAppTabletPreview() {
    UnitTwoTheme {
        ArtSpaceApp()
    }
}

@Preview(showBackground = true, widthDp = 1280, heightDp = 800)
@Composable
fun ArtSpaceAppLandscapePreview() {
    UnitTwoTheme {
        ArtSpaceApp()
    }
}

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {

    var currentArt by remember { mutableStateOf(1) }

    when (currentArt) {
        1 -> {
            ArtSpace(
                artImage = R.drawable.nature_1,
                artTitle = "The Green Forest KE",
                artAuthor = "Timz Owen",
                artYearOfMake = "2005",
                onPreviousArt = {
                    currentArt--
                },
                onNextArt = {
                    currentArt++
                }
            )
        }

        2 -> {
            ArtSpace(
                artImage = R.drawable.nature_2,
                artTitle = "Green MotherLad of Kenya",
                artAuthor = "Migori Kaunda",
                artYearOfMake = "1993",
                onPreviousArt = {
                    currentArt--
                },
                onNextArt = {
                    currentArt++
                }
            )
        }

        3 -> {
            ArtSpace(
                artImage = R.drawable.nature_3,
                artTitle = "Agriculture is the go",
                artAuthor = "Sakaja Johnson",
                artYearOfMake = "2045",
                onPreviousArt = {
                    currentArt--
                },
                onNextArt = {
                    currentArt++
                }
            )
        }

        else -> {
            ArtSpace(
                artImage = R.drawable.nature_4,
                artTitle = "Karura Forest Kiambu County",
                artAuthor = "Hello Obiri",
                artYearOfMake = "1994",
                onPreviousArt = {
                    currentArt--
                },
                onNextArt = {
                    currentArt++
                }
            )
        }
    }
}


@Composable
fun ArtSpace(
    modifier: Modifier = Modifier,
    artImage: Int,
    artTitle: String,
    artAuthor: String,
    artYearOfMake: String,
    onPreviousArt: () -> Unit,
    onNextArt: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 500.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ArtImageComponent(
                modifier = Modifier.padding(top = 100.dp),
                artImage = artImage
            )

            Spacer(modifier = Modifier.height(16.dp))

            ArtDetailsComponent(
                modifier = Modifier.padding(bottom = 40.dp),
                artDescription = artTitle,
                artAuthor = artAuthor,
                artYearOfMake = artYearOfMake
            )

            ArtControlsComponent(
                modifier = Modifier.padding(bottom = 40.dp),
                onPreviousArt = onPreviousArt,
                onNextArt = onNextArt
            )
        }
    }
}


@Composable
fun ArtImageComponent(
    modifier: Modifier = Modifier,
    artImage: Int
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(4.dp),
        color = Color(0xFFE1E8E8)
    ) {
        Image(
            modifier = Modifier
                .padding(16.dp)
                .height(350.dp)
                .fillMaxWidth(0.8f)
                .aspectRatio(1f),
            painter = painterResource(artImage),
            contentDescription = null
        )
    }
}

@Composable
fun ArtDetailsComponent(
    modifier: Modifier = Modifier,
    artDescription: String,
    artAuthor: String,
    artYearOfMake: String
) {
    Surface(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        color = Color(0xFFD0D2E0)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = artDescription,
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append(artAuthor)
                    }
                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp
                        )
                    ) {
                        append(" ($artYearOfMake)")
                    }
                }
            )
        }
    }
}

@Composable
fun ArtControlsComponent(
    modifier: Modifier = Modifier,
    onPreviousArt: () -> Unit,
    onNextArt: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(
            onClick = onPreviousArt
        ) {
            Text(
                text = "Previous"
            )
        }
        Button(
            onClick = onNextArt
        ) {
            Text("Next")
        }
    }
}