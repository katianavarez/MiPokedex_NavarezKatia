package navarez.katia.composepokedex.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import navarez.katia.composepokedex.ui.theme.Red

@Composable
fun Ability (type: String, label: String, value: String) {
    if (type == "Row") {
        Row {
            Label(label)
            Text(value,
                fontSize = 22.sp)
        }
    } else {
        Column {
            Label(label)
            Text(value,
                fontSize = 22.sp)
        }
    }
}

@Composable
fun Label (text: String) {
    Text(text, color = Red, fontSize = 22.sp, fontWeight = FontWeight.Bold)
}