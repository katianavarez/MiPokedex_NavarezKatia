package navarez.katia.composepokedex.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image

@Composable
fun PokemonNav(position: String, image: Int, name: String, number: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(image),
            contentDescription = name,
            modifier = Modifier.size(80.dp)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (position == "left") {
                ArrowCircle(direction = "left")
                Spacer(modifier = Modifier.width(8.dp))
                Text("$name N.º ${"%04d".format(number)}")
            } else {
                Text("$name N.º ${"%04d".format(number)}")
                Spacer(modifier = Modifier.width(8.dp))
                ArrowCircle(direction = "right")
            }
        }
    }
}

@Composable
fun ArrowCircle(direction: String) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .background(Color.DarkGray, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (direction == "left") "‹" else "›",
            color = Color.White
        )
    }
}
