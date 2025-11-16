package com.utp.hackaton.core.calendario

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.utp.hackaton.data.db.entity.EventEntity
import com.utp.hackaton.ui.theme.AppColors
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.*

@Composable
fun EventCardSkeleton() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(20.dp)
                            .background(
                                color = AppColors.textSecondary.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .width(100.dp)
                            .height(14.dp)
                            .background(
                                color = AppColors.textSecondary.copy(alpha = 0.15f),
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                }
                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(24.dp)
                        .background(
                            color = AppColors.textSecondary.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp)
                        )
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(16.dp)
                    .background(
                        color = AppColors.textSecondary.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(4.dp)
                    )
            )
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(16.dp)
                    .background(
                        color = AppColors.textSecondary.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(4.dp)
                    )
            )
        }
    }
}

@Composable
fun CalendarioScreen(
    nav: NavHostController,
    viewModel: CalendarioViewModel = hiltViewModel()
) {
    val currentMonth = remember { mutableStateOf(YearMonth.now()) }
    val selectedDate = remember { mutableStateOf<LocalDate?>(null) }
    val selectedFilter = remember { mutableStateOf("proximos") }
    val events by viewModel.events.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val today = LocalDate.now()

    LaunchedEffect(Unit) {
        viewModel.getEvents()
    }

    val filteredEvents = remember(events, selectedFilter.value, today) {
        when (selectedFilter.value) {
            "proximos" -> events.filter {
                it.fecha != null && !LocalDate.parse(it.fecha).isBefore(today)
            }
            else -> events
        }
    }

    val eventsByDate = remember(filteredEvents) {
        filteredEvents.filter { it.fecha != null }.groupBy {
            LocalDate.parse(it.fecha)
        }
    }

    val eventColorsByDate = remember(filteredEvents) {
        filteredEvents.filter { it.fecha != null }.groupBy(
            { LocalDate.parse(it.fecha) },
            { when(it.tipo) {
                "convocatoria" -> Color(0xFF1976D2)
                "eleccion" -> Color(0xFFC2185B)
                else -> Color(0xFF689F38)
            }}
        )
    }

    val selectedDateEvents = remember(selectedDate.value, filteredEvents) {
        selectedDate.value?.let { date ->
            filteredEvents.filter { it.fecha != null && LocalDate.parse(it.fecha) == date }
        } ?: emptyList()
    }

    val (pastEvents, upcomingEvents) = remember(events, today) {
        val eventsWithDate = events.filter { it.fecha != null }
        eventsWithDate.partition { LocalDate.parse(it.fecha).isBefore(today) }
    }

    val displayEvents = remember(filteredEvents, today) {
        filteredEvents.filter { it.fecha != null }.sortedBy { it.fecha }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item { CalendarioHeaderCard() }
            item {
                FiltrosRapidosSection(
                    selectedFilter = selectedFilter.value,
                    onFilterSelected = { selectedFilter.value = it }
                )
            }
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    MonthHeader(currentMonth.value) { currentMonth.value = it }
                    Spacer(modifier = Modifier.height(16.dp))
                    DayOfWeekHeader()
                    Spacer(modifier = Modifier.height(8.dp))
                    CalendarGrid(
                        month = currentMonth.value,
                        selectedDate = selectedDate.value,
                        eventColorsByDate = eventColorsByDate,
                        onDateSelected = { selectedDate.value = if (selectedDate.value == it) null else it }
                    )
                }
            }

            item {
                Text(
                    text = "Eventos",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textPrimary
                    ),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            if (isLoading) {
                items(3) {
                    EventCardSkeleton()
                }
            } else if (selectedDateEvents.isNotEmpty()) {
                item {
                    Text(
                        text = "Eventos del ${selectedDate.value?.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}",
                        style = MaterialTheme.typography.bodyMedium.copy(color = AppColors.textSecondary)
                    )
                }
                items(selectedDateEvents) { event ->
                    EventCard(event, isPast = LocalDate.parse(event.fecha!!).isBefore(today))
                }
            } else if (selectedDate.value != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = AppColors.surface)
                    ) {
                        Text(
                            text = "No hay eventos para esta fecha",
                            modifier = Modifier.padding(16.dp),
                            color = AppColors.textSecondary
                        )
                    }
                }
            } else {
                items(displayEvents) { event ->
                    EventCard(event, isPast = LocalDate.parse(event.fecha!!).isBefore(today))
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun EventCard(event: EventEntity, isPast: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPast) AppColors.surface.copy(alpha = 0.6f) else AppColors.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = event.titulo,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isPast) AppColors.textSecondary else AppColors.textPrimary,
                            textDecoration = if (isPast) androidx.compose.ui.text.style.TextDecoration.LineThrough else null
                        )
                    )
                    event.fecha?.let {
                        Text(
                            text = LocalDate.parse(it).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                            style = MaterialTheme.typography.bodySmall.copy(color = AppColors.textSecondary),
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
                Card(
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = when(event.tipo) {
                            "convocatoria" -> Color(0xFFE3F2FD)
                            "eleccion" -> Color(0xFFFCE4EC)
                            else -> Color(0xFFF1F8E9)
                        }.copy(alpha = if (isPast) 0.5f else 1f)
                    )
                ) {
                    Text(
                        text = event.tipo.replaceFirstChar { it.uppercase() },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = when(event.tipo) {
                                "convocatoria" -> Color(0xFF1976D2)
                                "eleccion" -> Color(0xFFC2185B)
                                else -> Color(0xFF689F38)
                            }.copy(alpha = if (isPast) 0.6f else 1f),
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }
            Text(
                text = event.descripcion,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = if (isPast) AppColors.textSecondary.copy(alpha = 0.7f) else AppColors.textSecondary
                ),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun CalendarioHeaderCard() {
    Card(
        modifier = Modifier.fillMaxWidth().height(140.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.primary),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Calendario Electoral",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Consulta las fechas clave del proceso electoral",
                style = MaterialTheme.typography.bodyLarge.copy(color = Color.White.copy(alpha = 0.9f))
            )
        }
    }
}

@Composable
fun FiltrosRapidosSection(
    selectedFilter: String,
    onFilterSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FiltroChip(
            text = "Próximos",
            isSelected = selectedFilter == "proximos",
            onClick = { onFilterSelected("proximos") },
            modifier = Modifier.weight(1f)
        )
        FiltroChip(
            text = "Todos",
            isSelected = selectedFilter == "todos",
            onClick = { onFilterSelected("todos") },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun FiltroChip(text: String, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(48.dp).clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) AppColors.primary else AppColors.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = if (isSelected) Color.White else AppColors.textPrimary
                )
            )
        }
    }
}

@Composable
fun MonthHeader(month: YearMonth, onMonthChange: (YearMonth) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = month.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
                .replaceFirstChar { it.uppercaseChar() } + " ${month.year}",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "<",
                color = AppColors.primary,
                modifier = Modifier.clickable { onMonthChange(month.minusMonths(1)) }
            )
            Text(
                text = ">",
                color = AppColors.primary,
                modifier = Modifier.clickable { onMonthChange(month.plusMonths(1)) }
            )
        }
    }
}

@Composable
fun DayOfWeekHeader() {
    val days = DayOfWeek.values()
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
        days.forEach { day ->
            Text(
                text = day.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textSecondary
                )
            )
        }
    }
}

@Composable
fun CalendarGrid(
    month: YearMonth,
    selectedDate: LocalDate?,
    eventColorsByDate: Map<LocalDate, List<Color>>,
    onDateSelected: (LocalDate) -> Unit
) {
    val firstDayOfMonth = month.atDay(1)
    val totalDays = month.lengthOfMonth()
    val firstDayOfWeek = firstDayOfMonth.dayOfWeek.value % 7

    var dayCounter = 1
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for (week in 0..5) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                for (dayOfWeek in 0..6) {
                    if (week == 0 && dayOfWeek < firstDayOfWeek || dayCounter > totalDays) {
                        Box(modifier = Modifier.size(36.dp))
                    } else {
                        val date = month.atDay(dayCounter)
                        DayCell(
                            date = date,
                            isSelected = date == selectedDate,
                            isToday = date == LocalDate.now(),
                            eventColors = eventColorsByDate[date] ?: emptyList()
                        ) { onDateSelected(date) }
                        dayCounter++
                    }
                }
            }
        }
    }
}

@Composable
fun DayCell(
    date: LocalDate,
    isSelected: Boolean,
    isToday: Boolean,
    eventColors: List<Color>,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isSelected -> AppColors.primary
        eventColors.isNotEmpty() -> eventColors.first().copy(alpha = 0.2f)
        else -> Color.Transparent
    }

    Box(
        modifier = Modifier.size(36.dp).clickable { onClick() }
            .background(color = backgroundColor, shape = CircleShape)
            .border(
                width = if (isToday) 2.dp else if (eventColors.isNotEmpty()) 1.dp else 0.dp,
                color = when {
                    isToday -> AppColors.primary
                    eventColors.isNotEmpty() -> eventColors.first()
                    else -> Color.Transparent
                },
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = date.dayOfMonth.toString(),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = when {
                    isSelected -> FontWeight.Bold
                    eventColors.isNotEmpty() -> FontWeight.SemiBold
                    else -> FontWeight.Normal
                },
                color = if (isSelected) Color.White else when {
                    eventColors.isNotEmpty() -> eventColors.first()
                    else -> AppColors.textPrimary
                }
            )
        )
    }
}