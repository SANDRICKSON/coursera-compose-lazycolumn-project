package com.example.courseracomposelazycolumnproject

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.*
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    private val animals = listOf(
        "🐶 Dog","🐱 Cat","🦁 Lion","🐯 Tiger","🐘 Elephant","🦒 Giraffe",
        "🦓 Zebra","🐒 Monkey","🐻 Bear","🐺 Wolf","🦊 Fox","🐰 Rabbit",
        "🦌 Deer","🐴 Horse","🐮 Cow","🐑 Sheep","🐐 Goat","🐷 Pig",
        "🐔 Chicken","🦆 Duck","🦅 Eagle","🦉 Owl","🦜 Parrot","🐬 Dolphin",
        "🦈 Shark","🐋 Whale","🐙 Octopus","🐧 Penguin","🦭 Seal","🐊 Crocodile",
        "🐍 Snake","🦎 Lizard","🐸 Frog","🐢 Turtle","🦘 Kangaroo","🐨 Koala",
        "🐼 Panda","🐆 Leopard","🐆 Cheetah","🦝 Raccoon","🦡 Badger","🦦 Otter"
    )

    private val animalColors = mapOf(
        "🐶 Dog" to Color(0xFFFFCDD2),
        "🐱 Cat" to Color(0xFFE1BEE7),
        "🦁 Lion" to Color(0xFFFFF59D),
        "🐯 Tiger" to Color(0xFFFFCC80),
        "🐘 Elephant" to Color(0xFFB0BEC5)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val navController = rememberNavController()

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {

                NavHost(navController, startDestination = "list") {

                    composable("list") {
                        AnimalsList(animals, navController)
                    }

                    composable("detail/{animal}") { backStack ->

                        val animal = backStack.arguments?.getString("animal") ?: ""
                        val decoded = Uri.decode(animal)

                        val color = animalColors[decoded] ?: Color.LightGray

                        AnimalDetail(decoded, color)
                    }
                }
            }
        }
    }
}

@Composable
fun AnimalsList(animals: List<String>, navController: NavController) {

    LazyColumn(
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(animals) { animal ->
            AnimalsRow(animal, navController)
        }
    }
}

@Composable
fun AnimalsRow(animal:String, navController: NavController){

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{
                navController.navigate("detail/${Uri.encode(animal)}")
            }
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ){
        Text(
            text = animal,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
fun AnimalDetail(animal:String, initialColor: Color){

    val colors = listOf(
        Color.Red, Color.Green, Color.Blue,
        Color.Yellow, Color.Cyan, Color.Magenta
    )

    var currentColor by remember { mutableStateOf(initialColor) }

    val animatedColor by animateColorAsState(
        targetValue = currentColor,
        animationSpec = tween(2000),
        label = ""
    )

    LaunchedEffect(Unit){
        while(true){
            delay(2000)
            currentColor = colors.random()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(8.dp)
        ){
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = animatedColor
            ){}
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = animal,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(10.dp))

        Text("Animated background changes every 2 seconds")
    }
}