package com.leafvibe.leafgeographie
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Home() } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun Home() {
 val topics=listOf("Continents et océans", "Pays et capitales", "Reliefs et climats", "Population et sociétés", "Cartographie", "Environnement")
 var query by remember { mutableStateOf("") }; var selected by remember { mutableStateOf<String?>(null) }; var tab by remember { mutableStateOf("Bibliothèque") }
 val filtered=topics.filter{it.contains(query,true)}
 MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF168A83))) {
 Scaffold(topBar={TopAppBar(title={Text("LeafGeographie")})}) { p ->
 LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
 item { Text("Géographie : explorer les concepts et les traditions",style=MaterialTheme.typography.titleLarge); Text("Bibliothèque de notions, fiches explicatives, histoire des pratiques et ressources documentées.") }
 item { Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { listOf("Bibliothèque","Fiches","Quiz","Progression").forEach { t -> FilterChip(selected=tab==t,onClick={tab=t},label={Text(t)}) } } }
 item { OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rechercher")},singleLine=true) }
 if(tab=="Quiz") item { Text("Quiz de révision à venir, avec questions et explications.") } else if(tab=="Progression") item { Text("Suivi des fiches consultées et des notions à revoir.") } else items(filtered) { topic -> ElevatedCard(onClick={selected=topic},modifier=Modifier.fillMaxWidth()) { Column(Modifier.padding(14.dp)) { Text(topic,style=MaterialTheme.typography.titleMedium); Text("Ouvrir la fiche →") } } }
 selected?.let { topic -> item { ElevatedCard { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) { Text(topic,style=MaterialTheme.typography.titleLarge); Text("Fiche : définitions, repères, différentes écoles et traditions, interprétations, limites et sources. L'astrologie est présentée comme une tradition culturelle et symbolique, pas comme une science validée."); OutlinedButton(onClick={selected=null}) { Text("Retour") } } } } }
 }
 }
 }
}
