package com.example.m2t2

import android.os.Bundle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.contentType
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.m2t2.ui.theme.M2t2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            M2t2Theme {
                WaterTracker()
            }
        }
    }
}

@Composable
fun ContactColumn(
    name: String,
    patronymic: String,
    surname: String,
    phone: String,
    address: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
    ) {
        Text(text = "Имя: $name")
        Text(text = "Отчество: $patronymic")
        Text(text = "Фамилия: $surname")
        Text(text = "Мобильный телефон: $phone")
        Text(text = "Адрес: $address")
    }
}

@Preview(showBackground = true)
@Composable
fun ContactColumnPreview() {
    ContactColumn(
        name = "Евгений",
        patronymic = "Андреевич",
        surname = "Лукашин",
        phone = "+7 495 495 95 95",
        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
    )
}

@Composable
fun ContactCard(
    name: String,
    patronymic: String,
    surname: String,
    phone: String,
    address: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically // Выравнивание текста и картинки по вертикальному центру
    ) {
        Column(
            modifier = Modifier.weight(1F)
                .fillMaxWidth()
                .background(Color.LightGray) // Серый фон карточки
                .padding(vertical = 8.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally // Выравнивание строк по центру
        ) {
            Text(text = "Имя: $name")
            Text(text = "Отчество: $patronymic")
            Text(text = "Фамилия: $surname")
            Text(text = "Мобильный телефон: $phone")
            Text(text = "Адрес: $address")
        }
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Изображение контакта",
            modifier = Modifier.size(64.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp) // Расстояние между карточками
    ) {
        ContactCard(
            name = "Евгений",
            patronymic = "Андреевич",
            surname = "Лукашин",
            phone = "+7 495 495 95 95",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
        )
        ContactCard(
            name = "Василий",
            patronymic = "Егорович",
            surname = "Кузякин",
            phone = "—",
            address = "Ивановская область, дер. Крутово, д. 4"
        )
        ContactCard(
            name = "Людмила",
            patronymic = "Прокофьевна",
            surname = "Калугина",
            phone = "+7 495 788 78 78",
            address = "Москва, Большая Никитская, д. 43, кв. 290"
        )
    }
}

@Composable
fun WaterTracker() {
    var waterCount by remember { mutableStateOf(0) }
    var streakDays by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color =Color.Blue
        )

            Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            color = Color(0xFF4A4E5A)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
            onClick = { waterCount += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
            onClick = {
                if (waterCount >= 1500) {
                    streakDays++
                } else {
                    streakDays = 0
                }
                waterCount = 0
            }
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Дней подряд (≥ 1500 мл): $streakDays",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF4A4E5A)
        )
    }
}
