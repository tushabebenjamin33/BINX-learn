package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CourseCatalog
import com.example.data.CourseEnrollment
import com.example.data.LessonNote
import com.example.ui.components.CourseCard
import com.example.ui.components.EmptyStateView

@Composable
fun LibraryScreen(
    enrollments: Map<String, CourseEnrollment>,
    notes: List<LessonNote>,
    onCourseClick: (String) -> Unit,
    onNoteClick: (courseId: String, lessonId: String) -> Unit,
    onDeleteNote: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onExploreClick: () -> Unit,
    moneyUnlocked: Boolean = false,
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var notePendingDelete by remember { mutableStateOf<LessonNote?>(null) }

    val activeCourses = remember(enrollments) {
        CourseCatalog.allCourses.filter { enrollments[it.id]?.enrolled == true }
    }
    val savedCourses = remember(enrollments) {
        CourseCatalog.allCourses.filter { enrollments[it.id]?.bookmarked == true }
    }

    val tabs = listOf(
        "Active (${activeCourses.size})",
        "Saved (${savedCourses.size})",
        "Notes (${notes.size})"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("library_screen_list"),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "My Learning",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = "Pick up where you left off or revisit your saved notes.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                tabs.forEachIndexed { index, label ->
                    SegmentedButton(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
                        modifier = Modifier.testTag("library_tab_$index"),
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            maxLines = 1,
                        )
                    }
                }
            }
        }

        when (selectedTab) {
            0 -> {
                if (activeCourses.isEmpty()) {
                    item {
                        EmptyStateView(
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            title = stringResource(R.string.empty_active_title),
                            body = stringResource(R.string.empty_active_body),
                            actionLabel = "Explore free courses",
                            onAction = onExploreClick,
                        )
                    }
                } else {
                    items(activeCourses, key = { it.id }) { course ->
                        CourseCard(
                            course = course,
                            enrollment = enrollments[course.id],
                            onClick = { onCourseClick(course.id) },
                            onBookmarkToggle = { onBookmarkToggle(course.id) },
                            isLocked = course.isPaid && !moneyUnlocked,
                        )
                    }
                }
            }

            1 -> {
                if (savedCourses.isEmpty()) {
                    item {
                        EmptyStateView(
                            icon = Icons.Outlined.BookmarkBorder,
                            title = stringResource(R.string.empty_saved_title),
                            body = stringResource(R.string.empty_saved_body),
                            actionLabel = "Browse catalog",
                            onAction = onExploreClick,
                        )
                    }
                } else {
                    items(savedCourses, key = { it.id }) { course ->
                        CourseCard(
                            course = course,
                            enrollment = enrollments[course.id],
                            onClick = { onCourseClick(course.id) },
                            onBookmarkToggle = { onBookmarkToggle(course.id) },
                            isLocked = course.isPaid && !moneyUnlocked,
                        )
                    }
                }
            }

            2 -> {
                if (notes.isEmpty()) {
                    item {
                        EmptyStateView(
                            icon = Icons.Rounded.EditNote,
                            title = stringResource(R.string.empty_notes_title),
                            body = stringResource(R.string.empty_notes_body),
                            actionLabel = "Open a course",
                            onAction = onExploreClick,
                        )
                    }
                } else {
                    items(notes, key = { it.id.ifEmpty { "${it.courseId}_${it.lessonId}" } }) { note ->
                        NoteSummaryCard(
                            note = note,
                            onOpen = { onNoteClick(note.courseId, note.lessonId) },
                            onDeleteClick = { notePendingDelete = note },
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }

    notePendingDelete?.let { note ->
        AlertDialog(
            onDismissRequest = { notePendingDelete = null },
            title = { Text("Delete this note?") },
            text = { Text("Your note for \"${note.lessonTitle}\" will be removed from your study notebook.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteNote(note.id)
                        notePendingDelete = null
                    },
                    modifier = Modifier.testTag("confirm_delete_note"),
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { notePendingDelete = null }) {
                    Text("Cancel")
                }
            },
        )
    }
}

@Composable
private fun NoteSummaryCard(
    note: LessonNote,
    onOpen: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onOpen)
            .testTag("note_card_${note.courseId}_${note.lessonId}"),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(50),
                    ) {
                        Text(
                            text = note.courseTitle,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = note.lessonTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                IconButton(
                    onClick = onDeleteClick,
                    modifier = Modifier.testTag("delete_note_button_${note.lessonId}"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Delete note for ${note.lessonTitle}",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Text(
                text = note.content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
