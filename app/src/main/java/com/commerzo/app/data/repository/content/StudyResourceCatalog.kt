package com.commerzo.app.data.repository.content

enum class StudyResourceCategory {
    NOTES,
    MODEL_PAPER,
    SAMPLE_PAPER
}

data class StudyResourceDocument(
    val id: String,
    val title: String,
    val subjectId: String,
    val subjectName: String,
    val category: StudyResourceCategory,
    val boardId: String = "mp_board",
    val classId: String = "class_12"
)

object StudyResourceCatalog {

    val documents = listOf(

        StudyResourceDocument(
            id = "accountancy_partnership_notes",
            title = "Partnership Notes",
            subjectId = "accountancy",
            subjectName = "Accountancy",
            category = StudyResourceCategory.NOTES
        ),

        StudyResourceDocument(
            id = "hindi_model_2027",
            title = "Hindi Model Paper 2027",
            subjectId = "hindi",
            subjectName = "Hindi",
            category = StudyResourceCategory.MODEL_PAPER
        ),

        StudyResourceDocument(
            id = "english_model_2027",
            title = "English Model Paper 2027",
            subjectId = "english",
            subjectName = "English",
            category = StudyResourceCategory.MODEL_PAPER
        ),

        StudyResourceDocument(
            id = "maths_model_2027",
            title = "Higher Mathematics Model Paper 2027",
            subjectId = "mathematics",
            subjectName = "Mathematics",
            category = StudyResourceCategory.MODEL_PAPER
        ),

        StudyResourceDocument(
            id = "bst_model_2027",
            title = "Business Studies Model Paper 2027",
            subjectId = "business_studies",
            subjectName = "Business Studies",
            category = StudyResourceCategory.MODEL_PAPER
        ),

        StudyResourceDocument(
            id = "accountancy_sample",
            title = "Accountancy Sample Paper",
            subjectId = "accountancy",
            subjectName = "Accountancy",
            category = StudyResourceCategory.SAMPLE_PAPER
        ),

        StudyResourceDocument(
            id = "economics_sample",
            title = "Economics Sample Paper",
            subjectId = "economics",
            subjectName = "Economics",
            category = StudyResourceCategory.SAMPLE_PAPER
        )
    )
}
