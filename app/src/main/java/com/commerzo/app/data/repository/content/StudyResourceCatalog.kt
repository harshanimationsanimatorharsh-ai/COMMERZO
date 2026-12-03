
package com.commerzo.app.data.repository.content

enum class StudyResourceCategory {
    NOTES,
    MODEL_PAPER,
    SAMPLE_PAPER,
    PREVIOUS_YEAR_PAPER,
    PRACTICE,
    MOCK_TEST,
    MIND_MAPS,
    IMPORTANT_TOPICS,
    MARKING_SCHEME
}

data class StudyResourceDocument(
    val id: String,
    val title: String,
    val subjectId: String,
    val subjectName: String,
    val category: StudyResourceCategory,
    val boardId: String,
    val classId: String = "class_12"
)

object StudyResourceCatalog {

    private val subjects = listOf(
        "accountancy" to "Accountancy",
        "business_studies" to "Business Studies",
        "economics" to "Economics",
        "mathematics" to "Mathematics",
        "english" to "English",
        "hindi" to "Hindi"
    )

    private val sourceDocuments = buildList {
        add(
            StudyResourceDocument(
                id = "accountancy_partnership_notes",
                title = "Partnership Notes",
                subjectId = "accountancy",
                subjectName = "Accountancy",
                category = StudyResourceCategory.NOTES,
                boardId = "mp_board"
            )
        )

        addAll(
            listOf(
                "hindi" to "Hindi",
                "english" to "English",
                "mathematics" to "Higher Mathematics",
                "business_studies" to "Business Studies"
            ).map { (id, name) ->
                StudyResourceDocument(
                    id = "${id}_model_2027",
                    title = "$name Model Paper 2027",
                    subjectId = id,
                    subjectName = name,
                    category = StudyResourceCategory.MODEL_PAPER,
                    boardId = "mp_board"
                )
            }
        )

        addAll(
            listOf(
                "accountancy" to "Accountancy",
                "economics" to "Economics"
            ).map { (id, name) ->
                StudyResourceDocument(
                    id = "${id}_sample",
                    title = "$name Sample Paper",
                    subjectId = id,
                    subjectName = name,
                    category = StudyResourceCategory.SAMPLE_PAPER,
                    boardId = "mp_board"
                )
            }
        )

        subjects.forEach { (id, name) ->
            add(
                StudyResourceDocument(
                    id = "${id}_class12_mind_maps",
                    title = "$name — Complete Syllabus Mind Maps",
                    subjectId = id,
                    subjectName = name,
                    category = StudyResourceCategory.MIND_MAPS,
                    boardId = "mp_board"
                )
            )

            add(
                StudyResourceDocument(
                    id = "${id}_class12_important_topics",
                    title = "$name — Important Topics & Concepts",
                    subjectId = id,
                    subjectName = name,
                    category = StudyResourceCategory.IMPORTANT_TOPICS,
                    boardId = "mp_board"
                )
            )

            add(
                StudyResourceDocument(
                    id = "${id}_marking_scheme_2027",
                    title = "$name — Marking Scheme 2026-27",
                    subjectId = id,
                    subjectName = name,
                    category = StudyResourceCategory.MARKING_SCHEME,
                    boardId = "mp_board"
                )
            )
        }
    }

    val documents: List<StudyResourceDocument> =
        sourceDocuments + sourceDocuments.map { document ->
            document.copy(
                category = when (document.category) {
                    StudyResourceCategory.NOTES ->
                        StudyResourceCategory.NOTES

                    StudyResourceCategory.MODEL_PAPER,
                    StudyResourceCategory.SAMPLE_PAPER,
                    StudyResourceCategory.PREVIOUS_YEAR_PAPER ->
                        StudyResourceCategory.MOCK_TEST

                    StudyResourceCategory.PRACTICE ->
                        StudyResourceCategory.PRACTICE

                    StudyResourceCategory.MOCK_TEST ->
                        StudyResourceCategory.MOCK_TEST

                    StudyResourceCategory.MIND_MAPS ->
                        StudyResourceCategory.MIND_MAPS

                    StudyResourceCategory.IMPORTANT_TOPICS ->
                        StudyResourceCategory.IMPORTANT_TOPICS

                    StudyResourceCategory.MARKING_SCHEME ->
                        StudyResourceCategory.MARKING_SCHEME
                },
                boardId = "cbse"
            )
        }

    fun getDocuments(
        boardId: String,
        classId: String,
        subjectId: String? = null
    ): List<StudyResourceDocument> {
        return documents.filter { document ->
            document.boardId == boardId &&
                document.classId == classId &&
                (subjectId == null || document.subjectId == subjectId)
        }
    }
}
