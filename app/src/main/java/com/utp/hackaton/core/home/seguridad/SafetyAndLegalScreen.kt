package com.utp.hackaton.core.home.seguridad


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.utp.hackaton.ui.theme.AppColors

data class SafetyRecommendation(val icon: ImageVector, val title: String, val description: String)
data class LegalItem(val icon: ImageVector, val title: String, val description: String, val details: List<String>)

@Composable
fun SafetyAndLegalScreen(nav: NavHostController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Recomendaciones", "Marco Legal")

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = AppColors.primary,
            contentColor = Color.White
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontWeight = FontWeight.Bold) }
                )
            }
        }

        when (selectedTab) {
            0 -> SafetyRecommendationsTab()
            1 -> LegalFrameworkTab()
        }
    }
}

@Composable
fun SafetyRecommendationsTab() {
    val recommendations = listOf(
        SafetyRecommendation(Icons.Default.Shield, "Protege tu Identidad", "Lleva solo tu DNI original. No muestres documentos innecesarios ni compartas tu número de mesa con desconocidos."),
        SafetyRecommendation(Icons.Default.Warning, "Evita Confrontaciones", "No participes en discusiones políticas dentro del local de votación. Respeta las opiniones de otros ciudadanos."),
        SafetyRecommendation(Icons.Default.Phone, "Mantén Contacto", "Informa a familiares sobre tu ubicación. Ten cargado tu celular y números de emergencia (105 PNP, 116 Bomberos)."),
        SafetyRecommendation(Icons.Default.Group, "Viaja Acompañado", "Si es posible, dirígete al local de votación con familiares o vecinos conocidos."),
        SafetyRecommendation(Icons.Default.Camera, "Denuncia Irregularidades", "Si observas extorsión, amenazas o irregularidades, repórtalo al JNE (0800-43-3000) o a la PNP inmediatamente."),
        SafetyRecommendation(Icons.Default.Place, "Conoce tu Local", "Llega temprano y ubica las salidas de emergencia. Evita llevar objetos de valor."),
        SafetyRecommendation(Icons.Default.Security, "Miembros de Mesa", "Si eres miembro de mesa, coordina con autoridades electorales para garantizar tu seguridad durante el proceso."),
        SafetyRecommendation(Icons.Default.CheckCircle, "Verifica tu Mesa", "Consulta tu local y mesa en la web de ONPE para evitar confusiones el día de la elección.")
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.primary)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Icon(Icons.Default.Security, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Recomendaciones de Seguridad", style = MaterialTheme.typography.headlineSmall.copy(color = Color.White, fontWeight = FontWeight.Bold))
                    Text("Para ejercer tu voto de forma segura", style = MaterialTheme.typography.bodyMedium.copy(color = Color.White.copy(alpha = 0.9f)))
                }
            }
        }

        items(recommendations) { rec ->
            RecommendationCard(rec)
        }
    }
}

@Composable
fun RecommendationCard(rec: SafetyRecommendation) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(rec.icon, contentDescription = null, tint = AppColors.primary, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(rec.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold, color = AppColors.textPrimary))
                Spacer(modifier = Modifier.height(4.dp))
                Text(rec.description, style = MaterialTheme.typography.bodyMedium.copy(color = AppColors.textSecondary))
            }
        }
    }
}

@Composable
fun LegalFrameworkTab() {
    val legalItems = listOf(
        LegalItem(Icons.Default.CalendarToday, "Fecha de las Elecciones", "Domingo 12 de abril de 2026", listOf("Horario: 7:00 a.m. a 5:00 p.m.", "Establecido por Ley N.º 32166", "Jornada electoral completa de 10 horas")),
        LegalItem(Icons.Default.HowToVote, "Voto Digital", "Implementación para sectores específicos", listOf("Disponible para Fuerzas Armadas", "Disponible para Policía Nacional", "Disponible para peruanos en el extranjero", "Con requisitos de verificación de identidad", "Garantiza seguridad y confidencialidad")),
        LegalItem(Icons.Default.Description, "Cédula Única", "Una sola hoja para todas las elecciones", listOf("Diseño uniforme para todos los electores", "Simplifica el proceso de conteo", "Reduce errores en el escrutinio", "Votarás 5 veces en una misma cédula")),
        LegalItem(Icons.Default.List, "Padrón Electoral", "Cerrado el 14 de octubre de 2025", listOf("Actualizaciones mensuales por RENIEC", "Incluye defunciones y nuevos mayores de edad", "Cambios de domicilio registrados", "No se modifica salvo para retirar fallecidos")),
        LegalItem(Icons.Default.Speed, "Voto Rápido", "Sin hacer fila para FF.AA. y PNP", listOf("Aplicable a miembros en actividad", "Se respeta prioridad de personas con discapacidad", "Se respeta prioridad de gestantes", "Se respeta prioridad de adultos mayores")),
        LegalItem(Icons.Default.Gavel, "Conservación de Cédulas", "Mínimo 90 días después de la votación", listOf("Cédulas no impugnadas se conservan", "A cargo de la ONPE", "Medida de transparencia", "Permite verificación posterior")),
        LegalItem(Icons.Default.Refresh, "Recuento de Votos", "Solo una vez por Ley N.º 32299", listOf("Cuando hay errores materiales", "Si no existe ningún acta electoral", "Procedimiento estandarizado por ONPE", "Define cadena de custodia")),
        LegalItem(Icons.Default.Shield, "Seguridad Electoral", "Comisión Interinstitucional activa", listOf("Protección a candidatos y autoridades", "Coordinación entre JNE, Mininter y PNP", "Prevención de extorsión y amenazas", "Línea de denuncia: 0800-43-3000"))
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.primary)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Icon(Icons.Default.Gavel, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Marco Legal Electoral 2026", style = MaterialTheme.typography.headlineSmall.copy(color = Color.White, fontWeight = FontWeight.Bold))
                    Text("Conoce tus derechos y obligaciones", style = MaterialTheme.typography.bodyMedium.copy(color = Color.White.copy(alpha = 0.9f)))
                }
            }
        }

        items(legalItems) { item ->
            LegalItemCard(item)
        }
    }
}

@Composable
fun LegalItemCard(item: LegalItem) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Icon(item.icon, contentDescription = null, tint = AppColors.primary, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(item.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold, color = AppColors.textPrimary))
                    Text(item.description, style = MaterialTheme.typography.bodyMedium.copy(color = AppColors.textSecondary))
                }
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore, contentDescription = null, tint = AppColors.primary)
                }
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = AppColors.textTertiary.copy(alpha = 0.3f))
                Spacer(modifier = Modifier.height(12.dp))
                item.details.forEach { detail ->
                    Row(modifier = Modifier.padding(vertical = 4.dp)) {
                        Text("• ", style = MaterialTheme.typography.bodyMedium.copy(color = AppColors.primary))
                        Text(detail, style = MaterialTheme.typography.bodyMedium.copy(color = AppColors.textSecondary))
                    }
                }
            }
        }
    }
}