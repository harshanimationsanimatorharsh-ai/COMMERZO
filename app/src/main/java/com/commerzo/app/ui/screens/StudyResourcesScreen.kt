
package com.commerzo.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.commerzo.app.data.repository.content.StudyResourceCatalog
import com.commerzo.app.data.repository.content.StudyResourceCategory
import com.commerzo.app.data.repository.content.StudyResourceDocument
import com.commerzo.app.ui.components.CommerzoContentBranding

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyResourcesScreen(onBack: () -> Unit) {
    var selectedBoard by remember { mutableStateOf("mp_board") }
    var selectedClass by remember { mutableStateOf("class_12") }
    var selectedSubject by remember { mutableStateOf("accountancy") }
    var selectedCategory by remember { mutableStateOf<StudyResourceCategory?>(null) }
    var selectedDocument by remember { mutableStateOf<StudyResourceDocument?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var boardMenu by remember { mutableStateOf(false) }
    var subjectMenu by remember { mutableStateOf(false) }

    val subjects = listOf(
        "accountancy" to "Accountancy",
        "business_studies" to "Business Studies",
        "economics" to "Economics",
        "mathematics" to "Mathematics",
        "english" to "English",
        "hindi" to "Hindi"
    )

    val documents = StudyResourceCatalog.getDocuments(
        boardId = selectedBoard,
        classId = selectedClass,
        subjectId = selectedSubject
    )

    val categories = if (selectedBoard == "mp_board") {
        listOf(
            StudyResourceCategory.NOTES,
            StudyResourceCategory.MODEL_PAPER,
            StudyResourceCategory.SAMPLE_PAPER,
            StudyResourceCategory.PREVIOUS_YEAR_PAPER,
            StudyResourceCategory.PRACTICE,
            StudyResourceCategory.MOCK_TEST,
            StudyResourceCategory.MIND_MAPS,
            StudyResourceCategory.IMPORTANT_TOPICS
        )
    } else {
        listOf(
            StudyResourceCategory.NOTES,
            StudyResourceCategory.PRACTICE,
            StudyResourceCategory.MOCK_TEST,
            StudyResourceCategory.MIND_MAPS,
            StudyResourceCategory.IMPORTANT_TOPICS
        )
    }

    val visibleDocuments = documents.filter { document ->
        (selectedCategory == null || document.category == selectedCategory) &&
            (document.title.contains(searchQuery, true) ||
                document.subjectName.contains(searchQuery, true))
    }

    fun categoryLabel(category: StudyResourceCategory): String =
        when (category) {
            StudyResourceCategory.NOTES -> "Notes"
            StudyResourceCategory.MODEL_PAPER -> "Model Papers"
            StudyResourceCategory.SAMPLE_PAPER -> "Sample Papers"
            StudyResourceCategory.PREVIOUS_YEAR_PAPER -> "Previous Year Papers"
            StudyResourceCategory.PRACTICE -> "Practice"
            StudyResourceCategory.MOCK_TEST -> "Mock Tests"
            StudyResourceCategory.MIND_MAPS -> "Mind Maps"
            StudyResourceCategory.IMPORTANT_TOPICS -> "Important Topics"
        }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Study Resources", fontWeight = FontWeight.Bold)
                        Text(
                            "COMMERZO Learning Library",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text(
                            "Learn. Practice. Score.",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Class 12 study material for MP Board and CBSE.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            item {
                Text("Select Board", fontWeight = FontWeight.SemiBold)
                Box {
                    OutlinedButton(
                        onClick = { boardMenu = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (selectedBoard == "mp_board") "MP Board" else "CBSE")
                    }
                    DropdownMenu(
                        expanded = boardMenu,
                        onDismissRequest = { boardMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("MP Board") },
                            onClick = {
                                selectedBoard = "mp_board"
                                selectedCategory = null
                                selectedDocument = null
                                boardMenu = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("CBSE") },
                            onClick = {
                                selectedBoard = "cbse"
                                selectedCategory = null
                                selectedDocument = null
                                boardMenu = false
                            }
                        )
                    }
                }
            }

            item {
                Text("Class 12", fontWeight = FontWeight.SemiBold)
                Text(
                    "Class selection is fixed to Class 12.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                Text("Select Subject", fontWeight = FontWeight.SemiBold)
                Box {
                    OutlinedButton(
                        onClick = { subjectMenu = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            subjects.firstOrNull { it.first == selectedSubject }?.second
                                ?: "Select Subject"
                        )
                    }
                    DropdownMenu(
                        expanded = subjectMenu,
                        onDismissRequest = { subjectMenu = false }
                    ) {
                        subjects.forEach { subject ->
                            DropdownMenuItem(
                                text = { Text(subject.second) },
                                onClick = {
                                    selectedSubject = subject.first
                                    selectedCategory = null
                                    selectedDocument = null
                                    subjectMenu = false
                                }
                            )
                        }
                    }
                }
            }

            item {
                Text("Resource Categories", fontWeight = FontWeight.Bold)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    categories.forEach { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = {
                                selectedCategory =
                                    if (selectedCategory == category) null else category
                                selectedDocument = null
                            },
                            label = { Text(categoryLabel(category)) }
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Search study material") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
            }

            item {
                Text("Available Resources", fontWeight = FontWeight.Bold)
            }

            if (visibleDocuments.isEmpty()) {
                item {
                    Text(
                        "No resource is available in this category yet. Content will appear here after verification.",
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            items(visibleDocuments, key = { it.id + it.boardId }) { document ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable {
                        selectedDocument = document
                    },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = if (
                                document.category == StudyResourceCategory.NOTES
                            ) Icons.Default.MenuBook else Icons.Default.Description,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column(Modifier.weight(1f)) {
                            Text(document.title, fontWeight = FontWeight.SemiBold)
                            Text(
                                document.subjectName,
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                categoryLabel(document.category),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            "Open",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            selectedDocument?.let { document ->
                item(key = "selected_${document.id}") {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        CommerzoContentBranding(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    document.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "${if (selectedBoard == "mp_board") "MP Board" else "CBSE"} • Class 12 • ${document.subjectName}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                HorizontalDivider()
                                Text(
                                    when (document.category) {
                                        StudyResourceCategory.MIND_MAPS ->
                                            "Chapter-wise and topic-wise mind maps will be published here after syllabus verification."

                                        StudyResourceCategory.IMPORTANT_TOPICS ->
                                            "Exam-focused topics, definitions, concepts, formulas, examples and diagrams will be published here after verification."

                                        else ->
                                            "Content is being prepared and verified for the COMMERZO library."
                                    },
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    "Unclear OCR text and damaged questions will be checked before publishing.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
