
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
    val classId: String = "class_12",
    val assetPath: String? = null,
    val fileName: String? = null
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

    private const val ACCOUNTANCY_ASSET_DIR =
        "commerzo_content/accountancy"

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
                StudyResourceDocument(
                    id = "partnership_basics_handwritten_notes",
                    title = "Partnership Basics — Semi-Cursive Handwritten Notes",
                    subjectId = "accountancy",
                    subjectName = "Accountancy",
                    category = StudyResourceCategory.NOTES,
                    boardId = "mp_board",
                    assetPath = "$ACCOUNTANCY_ASSET_DIR/01_Partnership_Basics_Semi_Cursive_Notes.pdf",
                    fileName = "COMMERZO_Partnership_Basics_Handwritten_Notes.pdf"
                ),
                StudyResourceDocument(
                    id = "partnership_basics_mind_map",
                    title = "Partnership Basics — Mind Map",
                    subjectId = "accountancy",
                    subjectName = "Accountancy",
                    category = StudyResourceCategory.MIND_MAPS,
                    boardId = "mp_board",
                    assetPath = "$ACCOUNTANCY_ASSET_DIR/02_Partnership_Basics_Mind_Map.pdf",
                    fileName = "COMMERZO_Partnership_Basics_Mind_Map.pdf"
                ),
                StudyResourceDocument(
                    id = "partnership_basics_formula_rules",
                    title = "Partnership Basics — Formula & Rules Sheet",
                    subjectId = "accountancy",
                    subjectName = "Accountancy",
                    category = StudyResourceCategory.NOTES,
                    boardId = "mp_board",
                    assetPath = "$ACCOUNTANCY_ASSET_DIR/03_Partnership_Basics_Formula_and_Rules_Sheet.pdf",
                    fileName = "COMMERZO_Partnership_Basics_Formula_Rules.pdf"
                ),
                StudyResourceDocument(
                    id = "partnership_basics_important_questions",
                    title = "Partnership Basics — Important Questions & Practice",
                    subjectId = "accountancy",
                    subjectName = "Accountancy",
                    category = StudyResourceCategory.PRACTICE,
                    boardId = "mp_board",
                    assetPath = "$ACCOUNTANCY_ASSET_DIR/04_Partnership_Basics_Important_Questions_Practice.pdf",
                    fileName = "COMMERZO_Partnership_Basics_Important_Questions.pdf"
                ),
                StudyResourceDocument(
                    id = "partnership_basics_presentation",
                    title = "Partnership Basics — Chapter Presentation",
                    subjectId = "accountancy",
                    subjectName = "Accountancy",
                    category = StudyResourceCategory.NOTES,
                    boardId = "mp_board",
                    assetPath = "$ACCOUNTANCY_ASSET_DIR/05_Partnership_Basics_Chapter_Presentation.pptx",
                    fileName = "COMMERZO_Partnership_Basics_Presentation.pptx"
                )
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
