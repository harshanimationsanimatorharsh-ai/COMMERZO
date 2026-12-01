
package com.commerzo.app.data.repository.content

enum class StudyResourceCategory {
    NOTES,
    MODEL_PAPER,
    SAMPLE_PAPER,
    PREVIOUS_YEAR_PAPER,
    PRACTICE,
    MOCK_TEST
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

    private val sourceDocuments = listOf(

        StudyResourceDocument(
            id = "accountancy_partnership_notes",
            title = "Partnership Notes",
            subjectId = "accountancy",
            subjectName = "Accountancy",
            category = StudyResourceCategory.NOTES,
            boardId = "mp_board"
        ),

        StudyResourceDocument(
            id = "hindi_model_2027",
            title = "Hindi Model Paper 2027",
            subjectId = "hindi",
            subjectName = "Hindi",
            category = StudyResourceCategory.MODEL_PAPER,
            boardId = "mp_board"
        ),

        StudyResourceDocument(
            id = "english_model_2027",
            title = "English Model Paper 2027",
            subjectId = "english",
            subjectName = "English",
            category = StudyResourceCategory.MODEL_PAPER,
            boardId = "mp_board"
        ),

        StudyResourceDocument(
            id = "maths_model_2027",
            title = "Higher Mathematics Model Paper 2027",
            subjectId = "mathematics",
            subjectName = "Mathematics",
            category = StudyResourceCategory.MODEL_PAPER,
            boardId = "mp_board"
        ),

        StudyResourceDocument(
            id = "bst_model_2027",
            title = "Business Studies Model Paper 2027",
            subjectId = "business_studies",
            subjectName = "Business Studies",
            category = StudyResourceCategory.MODEL_PAPER,
            boardId = "mp_board"
        ),

        StudyResourceDocument(
            id = "accountancy_sample",
            title = "Accountancy Sample Paper",
            subjectId = "accountancy",
            subjectName = "Accountancy",
            category = StudyResourceCategory.SAMPLE_PAPER,
            boardId = "mp_board"
        ),

        StudyResourceDocument(
            id = "economics_sample",
            title = "Economics Sample Paper",
            subjectId = "economics",
            subjectName = "Economics",
            category = StudyResourceCategory.SAMPLE_PAPER,
            boardId = "mp_board"
        )
    )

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
