package com.ng7.widgets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF070B16)
private val Ice = Color(0xFF9AD9FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NG7Home() }
    }
}

@Composable
private fun NG7Home() {
    var glass by remember { mutableFloatStateOf(72f) }
    var blur by remember { mutableFloatStateOf(55f) }
    var use24h by remember { mutableStateOf(true) }
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Ice, background = Night, surface = Color(0xFF111B2B),
        onBackground = Color(0xFFF3F8FF), onSurface = Color(0xFFF3F8FF)
    )) {
        Column(
            Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF142C49), Night, Color(0xFF05070D))))
                .verticalScroll(rememberScrollState()).padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text("NG7", color = Ice, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 5.sp)
            Text("WIDGETS", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Light, letterSpacing = 2.sp)
            Text("LIQUID GLASS COLLECTION", color = Color(0xFF9FB5CC), fontSize = 10.sp, letterSpacing = 2.sp)
            Box(Modifier.fillMaxWidth().height(190.dp).background(
                Brush.linearGradient(listOf(Color(0xAA75CFFF), Color(0x663B6F9B), Color(0xAA111C36))),
                RoundedCornerShape(30.dp)
            ).padding(22.dp), contentAlignment = Alignment.CenterStart) {
                Column {
                    Text("11:25", color = Color.White, fontSize = 54.sp, fontWeight = FontWeight.Light)
                    Text("SATURDAY  •  26 DECEMBER", color = Color(0xFFD4ECFF), fontSize = 10.sp, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(18.dp))
                    Text("GLASS CLOCK  /  PREVIEW", color = Color.White.copy(alpha = .8f), fontSize = 9.sp, letterSpacing = 1.4.sp)
                }
            }
            SectionTitle("APPEARANCE")
            GlassCard {
                SettingLabel("Glass intensity", "${glass.toInt()}%")
                Slider(value = glass, onValueChange = { glass = it }, valueRange = 0f..100f)
                SettingLabel("Blur strength", "${blur.toInt()}%")
                Slider(value = blur, onValueChange = { blur = it }, valueRange = 0f..100f)
            }
            SectionTitle("CLOCK")
            GlassCard {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(Modifier.weight(1f)) {
                        Text("24-hour format", color = Color.White, fontSize = 15.sp)
                        Text("Choose how time is displayed", color = Color(0xFF9FB5CC), fontSize = 11.sp)
                    }
                    Switch(checked = use24h, onCheckedChange = { use24h = it })
                }
                Text("System clock", color = Ice, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Text("The home-screen clock uses Android TextClock, not a restarting app timer.", color = Color(0xFF9FB5CC), fontSize = 11.sp, lineHeight = 17.sp)
            }
            SectionTitle("WIDGET LIBRARY")
            GlassCard {
                WidgetRow("01", "Liquid Glass Clock", "AVAILABLE IN V1")
                HorizontalDivider(color = Color.White.copy(alpha = .10f))
                WidgetRow("02", "Analog Clock", "IN DEVELOPMENT")
                HorizontalDivider(color = Color.White.copy(alpha = .10f))
                WidgetRow("03", "Calendar & Agenda", "PLANNED")
                HorizontalDivider(color = Color.White.copy(alpha = .10f))
                WidgetRow("04", "Weather / Battery / Music", "PLANNED")
            }
            Text("NG7 WIDGETS  •  V1.0 FOUNDATION", color = Color(0xFF70869F), fontSize = 9.sp, letterSpacing = 1.5.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(vertical = 12.dp))
        }
    }
}
@Composable private fun SectionTitle(s: String) { Text(s, color = Ice, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp) }
@Composable private fun SettingLabel(a: String, b: String) { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text(a, color = Color.White, fontSize = 13.sp); Text(b, color = Ice, fontSize = 12.sp) } }
@Composable private fun GlassCard(content: @Composable ColumnScope.() -> Unit) { Column(Modifier.fillMaxWidth().background(Color(0x99202D42), RoundedCornerShape(22.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp), content = content) }
@Composable private fun WidgetRow(n: String, title: String, state: String) { Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) { Text(n, color = Ice, fontSize = 12.sp, modifier = Modifier.width(34.dp)); Column(Modifier.weight(1f)) { Text(title, color = Color.White, fontSize = 14.sp); Text(state, color = Color(0xFF91A9C3), fontSize = 9.sp, letterSpacing = 1.sp) } } }
