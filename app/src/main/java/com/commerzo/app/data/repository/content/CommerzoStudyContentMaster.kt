package com.commerzo.app.data.repository.content

/**
 * COMMERZO Class 12 study-content master.
 *
 * One-file content registry for MP Board and CBSE.
 * Both boards share the same academic content. Board-specific navigation
 * (e.g. CBSE routes model/sample/PYQ material into Mock Tests) is handled
 * through [categoriesForBoard].
 *
 * IMPORTANT CONTENT-QUALITY RULE:
 * Only source-verified material should be published to students. OCR-damaged
 * source pages are recorded in SOURCE_REVIEW_REQUIRED and are intentionally
 * not converted into guessed questions or notes.
 *
 * Branding, notebook-paper rendering, and semi-cursive handwriting are UI
 * responsibilities; this file supplies content and branding metadata.
 */
object CommerzoStudyContentMaster {
    const val BRAND_NAME = "COMMERZO"
    const val TAGLINE = "Learn. Practice. Score."
    const val ACADEMIC_YEAR = "2026-27"
    const val CLASS_LEVEL = "12"

    const val BOARD_MP = "mp_board"
    const val BOARD_CBSE = "cbse"

    enum class Subject(val id: String, val displayName: String) {
        ACCOUNTANCY("accountancy", "Accountancy"),
        BUSINESS_STUDIES("business_studies", "Business Studies"),
        ECONOMICS("economics", "Economics"),
        MATHEMATICS("mathematics", "Mathematics"),
        ENGLISH("english", "English"),
        HINDI("hindi", "Hindi")
    }

    enum class Category(val id: String, val displayName: String) {
        NOTES("notes", "Notes"),
        MODEL_PAPERS("model_papers", "Model Papers"),
        SAMPLE_PAPERS("sample_papers", "Sample Papers"),
        PREVIOUS_YEAR_PAPERS("previous_year_papers", "Previous Year Papers"),
        PRACTICE("practice", "Practice"),
        MOCK_TESTS("mock_tests", "Mock Tests")
    }

    enum class Verification {
        VERIFIED,
        PARTIALLY_VERIFIED,
        NEEDS_SOURCE_CHECK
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
     * MP Board keeps its dedicated paper categories.
     * CBSE groups model papers, sample papers and PYQs inside Mock Tests.
     */
    fun categoriesForBoard(boardId: String): List<Category> =
        if (boardId == BOARD_CBSE) {
            listOf(Category.NOTES, Category.PRACTICE, Category.MOCK_TESTS)
        } else {
            listOf(
                Category.NOTES,
                Category.MODEL_PAPERS,
                Category.SAMPLE_PAPERS,
                Category.PREVIOUS_YEAR_PAPERS,
                Category.PRACTICE,
                Category.MOCK_TESTS
            )
        }

    /**
     * Destination mapping for shared paper content.
     * CBSE: model/sample/PYQ -> Mock Tests.
     * MP Board: preserve the original category.
     */
    fun destinationCategory(boardId: String, sourceCategory: Category): Category =
        if (boardId == BOARD_CBSE &&
            (sourceCategory == Category.MODEL_PAPERS ||
             sourceCategory == Category.SAMPLE_PAPERS ||
             sourceCategory == Category.PREVIOUS_YEAR_PAPERS)
        ) Category.MOCK_TESTS else sourceCategory

    /**
     * All student-facing documents must display COMMERZO branding in the UI.
     * This metadata is intended for the common content header/footer.
     */
    const val CONTENT_WATERMARK = "COMMERZO"
    const val CONTENT_FOOTER = "COMMERZO • Learn. Practice. Score."

    /**
     * Supplied source pack inventory.
     *
     * These entries are deliberately marked NEEDS_SOURCE_CHECK where OCR was
     * damaged or the source pages have not yet been visually verified.
     * They are not student-ready content and must not be rendered as lessons.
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
            notes = "Handwritten OCR is damaged in several pages. Verify page images before transcription."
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
            notes = "Hindi OCR requires visual verification; do not publish OCR output directly."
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
            notes = "OCR is comparatively readable, but questions and marks still need page-by-page checking."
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
            notes = "Math symbols and equations are OCR-damaged; verify from page images."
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
            notes = "Some text is readable; confirm every question, option and mark value from source pages."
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
            notes = "OCR is damaged. Use replacement pages where applicable and visually verify before transcription."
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
            notes = "OCR is damaged; verify from original page images."
        )
    )

    /**
     * Explicit review queue for source material that must not be guessed.
     */
    val SOURCE_REVIEW_REQUIRED: List<SourceReview> = listOf(
        SourceReview(
            "01_Partnership_Notes",
            "Pages 1–2 and 11; also pages 7–10 where OCR is incomplete",
            "Handwriting/OCR is garbled. Re-transcribe from page images."
        ),
        SourceReview(
            "04_Maths_Model_Paper",
            "All 11 pages",
            "Mathematical notation and equations require visual verification."
        ),
        SourceReview(
            "06_Accountancy_Sample_Paper",
            "All 10 pages",
            "Question text and numerical values require visual verification."
        ),
        SourceReview(
            "07_Economics_Sample_Paper",
            "All 7 pages",
            "Question text and options require visual verification."
        ),
        SourceReview(
            "PDFReader_all account.pdf",
            "182-page accountancy book",
            "Transcribe only after page-level checking; use the supplied replacement pages for damaged/missing pages."
        )
    )

    /**
     * Verified general learning reminders. These are not a replacement for
     * official board syllabus or source-paper transcription.
     */
    val COMMERZO_EXTRA_KNOWLEDGE: List<Section> = listOf(
        Section(
            id = "extra_accounting_accuracy",
            heading = "Accountancy — Numerical Accuracy Checklist",
            body = "COMMERZO Extra Knowledge • Before finalising an accountancy numerical, check the accounting period, rate, time fraction, debit/credit treatment, totals and final balance. Keep working notes separate from the final account format.",
            isExtraKnowledge = true
        ),
        Section(
            id = "extra_exam_presentation",
            heading = "Exam Presentation Checklist",
            body = "COMMERZO Extra Knowledge • Read the command word, show calculations in steps, write suitable headings, use correct units, and recheck totals. This is a general study tip, not an official board rule.",
            isExtraKnowledge = true
        )
    )
}
