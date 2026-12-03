
package com.commerzo.app.data.repository.content

/**
 * COMMERZO — Class 12 Master Study Content
 * Academic Year: 2026-27
 * Boards: MP Board + CBSE
 *
 * Shared academic content, separate board navigation.
 * Only verified syllabus content should be marked VERIFIED.
 */
object CommerzoStudyContentMaster {

    const val BRAND_NAME = "COMMERZO"
    const val TAGLINE = "Learn. Practice. Score."
    const val ACADEMIC_YEAR = "2026-27"
    const val CLASS_LEVEL = "12"

    const val BOARD_MP = "mp_board"
    const val BOARD_CBSE = "cbse"

    enum class Subject(
        val id: String,
        val displayName: String
    ) {
        ACCOUNTANCY("accountancy", "Accountancy"),
        BUSINESS_STUDIES("business_studies", "Business Studies"),
        ECONOMICS("economics", "Economics"),
        MATHEMATICS("mathematics", "Mathematics"),
        ENGLISH("english", "English"),
        HINDI("hindi", "Hindi")
    }

    enum class Category(
        val id: String,
        val displayName: String
    ) {
        NOTES("notes", "Notes"),
        MODEL_PAPERS("model_papers", "Model Papers"),
        SAMPLE_PAPERS("sample_papers", "Sample Papers"),
        PREVIOUS_YEAR_PAPERS("previous_year_papers", "Previous Year Papers"),
        PRACTICE("practice", "Practice"),
        MOCK_TESTS("mock_tests", "Mock Tests"),
        MIND_MAPS("mind_maps", "Mind Maps"),
        IMPORTANT_TOPICS("important_topics", "Important Topics")
    }

    enum class Verification {
        VERIFIED,
        PARTIALLY_VERIFIED,
        NEEDS_SOURCE_CHECK,
        DRAFT
    }

    enum class OutputFormat {
        IN_APP,
        PDF,
        PPTX
    }

    data class Question(
        val id: String,
        val prompt: String,
        val options: List<String> = emptyList(),
        val answer: String? = null,
        val explanation: String? = null,
        val marks: Int? = null
    )

    data class Section(
        val id: String,
        val heading: String,
        val body: String = "",
        val questions: List<Question> = emptyList(),
        val isExtraKnowledge: Boolean = false
    )

    data class Chapter(
        val id: String,
        val subject: Subject,
        val chapterNumber: Int,
        val title: String,
        val topics: List<Topic> = emptyList(),
        val verification: Verification = Verification.NEEDS_SOURCE_CHECK,
        val sourceReference: String = ""
    )

    data class Topic(
        val id: String,
        val title: String,
        val subtopics: List<String> = emptyList(),
        val explanation: String = ""
    )

    data class MindMapNode(
        val id: String,
        val title: String,
        val description: String = "",
        val children: List<MindMapNode> = emptyList()
    )

    data class MindMap(
        val id: String,
        val title: String,
        val subject: Subject,
        val chapterId: String,
        val root: MindMapNode,
        val outputFormat: OutputFormat = OutputFormat.PDF,
        val verification: Verification = Verification.DRAFT,
        val boardIds: List<String> = listOf(BOARD_MP, BOARD_CBSE)
    )

    data class ImportantTopic(
        val id: String,
        val title: String,
        val subject: Subject,
        val chapterId: String,
        val definition: String = "",
        val concept: String = "",
        val formulas: List<String> = emptyList(),
        val examples: List<String> = emptyList(),
        val diagramDescriptions: List<String> = emptyList(),
        val examPoints: List<String> = emptyList(),
        val verification: Verification = Verification.DRAFT,
        val boardIds: List<String> = listOf(BOARD_MP, BOARD_CBSE)
    )

    data class ImportantTopicsPresentation(
        val id: String,
        val title: String,
        val subject: Subject,
        val chapterId: String,
        val topics: List<ImportantTopic>,
        val outputFormat: OutputFormat = OutputFormat.PPTX,
        val verification: Verification = Verification.DRAFT,
        val boardIds: List<String> = listOf(BOARD_MP, BOARD_CBSE)
    )

    data class Document(
        val id: String,
        val title: String,
        val subject: Subject,
        val category: Category,
        val sourceTitle: String,
        val sourcePages: String,
        val sections: List<Section>,
        val verification: Verification,
        val boardIds: List<String> = listOf(BOARD_MP, BOARD_CBSE),
        val notes: String = ""
    )

    data class SourceReview(
        val sourceTitle: String,
        val pagesOrPart: String,
        val issue: String
    )

    /**
     * Subject registry for Class 12.
     */
    val SUBJECTS = Subject.values().toList()

    /**
     * Board-specific navigation.
     * CBSE paper categories are grouped under Mock Tests.
     * Mind Maps and Important Topics remain separate.
     */
    fun categoriesForBoard(boardId: String): List<Category> {
        val common = listOf(
            Category.NOTES,
            Category.PRACTICE,
            Category.MOCK_TESTS,
            Category.MIND_MAPS,
            Category.IMPORTANT_TOPICS
        )

        return if (boardId == BOARD_CBSE) {
            common
        } else {
            listOf(
                Category.NOTES,
                Category.MODEL_PAPERS,
                Category.SAMPLE_PAPERS,
                Category.PREVIOUS_YEAR_PAPERS,
                Category.PRACTICE,
                Category.MOCK_TESTS,
                Category.MIND_MAPS,
                Category.IMPORTANT_TOPICS
            )
        }
    }

    fun destinationCategory(
        boardId: String,
        sourceCategory: Category
    ): Category {
        return if (
            boardId == BOARD_CBSE &&
            sourceCategory in listOf(
                Category.MODEL_PAPERS,
                Category.SAMPLE_PAPERS,
                Category.PREVIOUS_YEAR_PAPERS
            )
        ) {
            Category.MOCK_TESTS
        } else {
            sourceCategory
        }
    }

    /**
     * Shared content is available to both boards.
     * Board-specific syllabus verification is tracked separately.
     */
    fun isContentAvailableForBoard(
        boardId: String,
        contentBoardIds: List<String>
    ): Boolean {
        return boardId in contentBoardIds
    }

    /**
     * Chapter-wise syllabus registry.
     * Populate only after official syllabus verification.
     */
    val CHAPTERS: List<Chapter> = emptyList()

    /**
     * Mind Maps registry.
     * Each chapter will have a hierarchical topic map.
     */
    val MIND_MAPS: List<MindMap> = emptyList()

    /**
     * Important Topics registry.
     * Used to generate subject-wise PPT presentations.
     */
    val IMPORTANT_TOPICS: List<ImportantTopic> = emptyList()

    val IMPORTANT_TOPIC_PRESENTATIONS:
        List<ImportantTopicsPresentation> = emptyList()

    /**
     * Source documents currently awaiting verification.
     */
    val SOURCE_DOCUMENTS: List<Document> = listOf(
        Document(
            id = "accountancy_partnership_notes_source",
            title = "Partnership Accounts — Source Notes",
            subject = Subject.ACCOUNTANCY,
            category = Category.NOTES,
            sourceTitle = "01_Partnership_Notes",
            sourcePages = "11 pages",
            sections = emptyList(),
            verification = Verification.NEEDS_SOURCE_CHECK,
            notes = "Handwritten OCR needs page-level visual verification."
        ),
        Document(
            id = "hindi_model_paper_source",
            title = "Hindi Model Paper — Source",
            subject = Subject.HINDI,
            category = Category.MODEL_PAPERS,
            sourceTitle = "02_Hindi_Model_Paper",
            sourcePages = "5 pages",
            sections = emptyList(),
            verification = Verification.NEEDS_SOURCE_CHECK,
            notes = "Hindi OCR requires visual verification."
        ),
        Document(
            id = "english_model_paper_source",
            title = "English Model Paper — Source",
            subject = Subject.ENGLISH,
            category = Category.MODEL_PAPERS,
            sourceTitle = "03_English_Model_Paper",
            sourcePages = "7 pages",
            sections = emptyList(),
            verification = Verification.PARTIALLY_VERIFIED,
            notes = "Questions and marks require page-level checking."
        ),
        Document(
            id = "mathematics_model_paper_source",
            title = "Mathematics Model Paper — Source",
            subject = Subject.MATHEMATICS,
            category = Category.MODEL_PAPERS,
            sourceTitle = "04_Maths_Model_Paper",
            sourcePages = "11 pages",
            sections = emptyList(),
            verification = Verification.NEEDS_SOURCE_CHECK,
            notes = "Mathematical notation requires visual verification."
        ),
        Document(
            id = "business_studies_model_paper_source",
            title = "Business Studies Model Paper — Source",
            subject = Subject.BUSINESS_STUDIES,
            category = Category.MODEL_PAPERS,
            sourceTitle = "05_Business_Studies_Model_Paper",
            sourcePages = "7 pages",
            sections = emptyList(),
            verification = Verification.PARTIALLY_VERIFIED,
            notes = "Questions, options and marks need checking."
        ),
        Document(
            id = "accountancy_sample_paper_source",
            title = "Accountancy Sample Paper — Source",
            subject = Subject.ACCOUNTANCY,
            category = Category.SAMPLE_PAPERS,
            sourceTitle = "06_Accountancy_Sample_Paper",
            sourcePages = "10 pages",
            sections = emptyList(),
            verification = Verification.NEEDS_SOURCE_CHECK,
            notes = "OCR is damaged. Verify replacement pages before transcription."
        ),
        Document(
            id = "economics_sample_paper_source",
            title = "Economics Sample Paper — Source",
            subject = Subject.ECONOMICS,
            category = Category.SAMPLE_PAPERS,
            sourceTitle = "07_Economics_Sample_Paper",
            sourcePages = "7 pages",
            sections = emptyList(),
            verification = Verification.NEEDS_SOURCE_CHECK,
            notes = "Question text and options require visual verification."
        )
    )

    val SOURCE_REVIEW_REQUIRED: List<SourceReview> = listOf(
        SourceReview(
            "01_Partnership_Notes",
            "Pages 1–2, 7–11",
            "Handwriting and OCR are incomplete. Verify page images."
        ),
        SourceReview(
            "04_Maths_Model_Paper",
            "All 11 pages",
            "Mathematical notation and equations require visual checking."
        ),
        SourceReview(
            "06_Accountancy_Sample_Paper",
            "All 10 pages",
            "Question text and numerical values require verification."
        ),
        SourceReview(
            "07_Economics_Sample_Paper",
            "All 7 pages",
            "Question text and options require verification."
        ),
        SourceReview(
            "PDFReader_all account.pdf",
            "182-page accountancy book",
            "Use replacement pages for damaged or missing pages. Remove unrelated publisher and mobile branding."
        )
    )

    /**
     * Extra learning content must never be labelled as official syllabus.
     */
    val COMMERZO_EXTRA_KNOWLEDGE: List<Section> = listOf(
        Section(
            id = "extra_accounting_accuracy",
            heading = "Accountancy — Numerical Accuracy Checklist",
            body = "Check the accounting period, rate, time fraction, debit/credit treatment, totals and final balance.",
            isExtraKnowledge = true
        ),
        Section(
            id = "extra_exam_presentation",
            heading = "Exam Presentation Checklist",
            body = "Read command words carefully, show calculations step by step, use suitable headings and recheck totals.",
            isExtraKnowledge = true
        )
    )

    const val CONTENT_WATERMARK = "COMMERZO"
    const val CONTENT_FOOTER = "COMMERZO • Learn. Practice. Score."
}
