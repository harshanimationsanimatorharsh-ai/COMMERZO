
package com.commerzo.app.data.repository.content

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import java.io.ByteArrayOutputStream

/**
 * COMMERZO Class 12 Marking Scheme PDF Generator
 * Academic Year: 2026-27
 *
 * Only officially verified marks are published as confirmed.
 * Unverified board/subject combinations are clearly labelled.
 */
object MarkingSchemePdfGenerator {

    private const val BRAND = "COMMERZO"
    private const val YEAR = "2026-27"

    data class UnitMarks(
        val title: String,
        val marks: Int
    )

    data class Scheme(
        val boardId: String,
        val subjectId: String,
        val subjectName: String,
        val theoryMarks: Int?,
        val practicalMarks: Int?,
        val units: List<UnitMarks>,
        val competencyDistribution: List<String>,
        val verificationNote: String,
        val isVerified: Boolean
    )

    private val cbseAccountancy = Scheme(
        boardId = "cbse",
        subjectId = "accountancy",
        subjectName = "Accountancy",
        theoryMarks = 80,
        practicalMarks = 20,
        units = listOf(
            UnitMarks("Accounting for Partnership Firms", 36),
            UnitMarks("Accounting for Companies", 24),
            UnitMarks("Analysis of Financial Statements", 12),
            UnitMarks("Cash Flow Statement", 8)
        ),
        competencyDistribution = listOf(
            "Remembering and Understanding: 40%",
            "Applying: 30%",
            "Analysing, Evaluating and Creating: 30%"
        ),
        verificationNote =
            "Based on CBSE Class XII Accountancy Subject Code 055, 2026-27 syllabus.",
        isVerified = true
    )

    fun getScheme(boardId: String, subjectId: String): Scheme {
        if (boardId == "cbse" && subjectId == "accountancy") {
            return cbseAccountancy
        }

        val subjectName = when (subjectId) {
            "business_studies" -> "Business Studies"
            "economics" -> "Economics"
            "mathematics" -> "Mathematics"
            "english" -> "English"
            "hindi" -> "Hindi"
            else -> "Accountancy"
        }

        return Scheme(
            boardId = boardId,
            subjectId = subjectId,
            subjectName = subjectName,
            theoryMarks = null,
            practicalMarks = null,
            units = emptyList(),
            competencyDistribution = emptyList(),
            verificationNote =
                "Official 2026-27 subject-wise marking scheme is awaiting verification. " +
                "No unverified marks have been added.",
            isVerified = false
        )
    }

    fun generatePdf(boardId: String, subjectId: String): ByteArray {
        val scheme = getScheme(boardId, subjectId)
        val document = PdfDocument()
        val output = ByteArrayOutputStream()

        val pageWidth = 595
        val pageHeight = 842
        val margin = 42f

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(25, 45, 85)
            textSize = 23f
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }

        val headingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(35, 75, 130)
            textSize = 15f
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }

        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(45, 45, 45)
            textSize = 11.5f
            typeface = Typeface.create("sans-serif", Typeface.NORMAL)
        }

        val smallPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.GRAY
            textSize = 9f
        }

        val watermarkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(22, 30, 80, 150)
            textSize = 54f
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }

        var pageNumber = 1
        var page = document.startPage(
            PdfDocument.PageInfo.Builder(
                pageWidth,
                pageHeight,
                pageNumber
            ).create()
        )

        var canvas: Canvas = page.canvas
        var y = 52f

        fun drawWatermark(target: Canvas) {
            target.save()
            target.rotate(-32f, pageWidth / 2f, pageHeight / 2f)
            target.drawText(
                BRAND,
                125f,
                pageHeight / 2f,
                watermarkPaint
            )
            target.restore()
        }

        fun drawFooter(target: Canvas, number: Int) {
            val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.LTGRAY
                strokeWidth = 1f
            }
            target.drawLine(
                margin,
                805f,
                pageWidth - margin,
                805f,
                linePaint
            )
            target.drawText(
                "$BRAND • Learn. Practice. Score.",
                margin,
                823f,
                smallPaint
            )
            target.drawText(
                "Page $number",
                pageWidth - 90f,
                823f,
                smallPaint
            )
        }

        fun nextPage() {
            drawFooter(canvas, pageNumber)
            document.finishPage(page)
            pageNumber++

            page = document.startPage(
                PdfDocument.PageInfo.Builder(
                    pageWidth,
                    pageHeight,
                    pageNumber
                ).create()
            )
            canvas = page.canvas
            drawWatermark(canvas)
            y = 58f
        }

        fun ensureSpace(required: Float = 28f) {
            if (y + required > 785f) nextPage()
        }

        fun drawLine(
            text: String,
            paint: Paint = bodyPaint,
            gap: Float = 20f
        ) {
            ensureSpace(gap)
            canvas.drawText(text, margin, y, paint)
            y += gap
        }

        fun drawWrapped(text: String, maxChars: Int = 76) {
            val words = text.split(" ")
            var current = ""

            words.forEach { word ->
                val candidate = if (current.isEmpty()) {
                    word
                } else {
                    "$current $word"
                }

                if (candidate.length > maxChars) {
                    drawLine(current)
                    current = word
                } else {
                    current = candidate
                }
            }

            if (current.isNotEmpty()) drawLine(current)
        }

        drawWatermark(canvas)

        drawLine(BRAND, titlePaint, 30f)
        drawLine("CLASS 12 MARKING SCHEME", headingPaint, 24f)
        drawLine("Academic Year: $YEAR")
        drawLine(
            "Board: ${if (boardId == "cbse") "CBSE" else "MP Board"}"
        )
        drawLine("Subject: ${scheme.subjectName}")
        y += 8f

        drawLine("VERIFICATION STATUS", headingPaint, 23f)
        drawWrapped(
            if (scheme.isVerified) {
                "VERIFIED — Official syllabus-based information."
            } else {
                "PENDING — This subject's official marking scheme has not " +
                    "yet been verified. Do not use estimated marks."
            }
        )
        y += 8f

        if (scheme.isVerified) {
            drawLine("EXAM MARKS DISTRIBUTION", headingPaint, 23f)
            drawLine("Theory Examination: ${scheme.theoryMarks} marks")
            drawLine("Project / Practical: ${scheme.practicalMarks} marks")
            y += 8f

            drawLine("UNIT-WISE WEIGHTAGE", headingPaint, 23f)
            scheme.units.forEachIndexed { index, unit ->
                drawWrapped(
                    "${index + 1}. ${unit.title} — ${unit.marks} marks"
                )
            }

            y += 8f
            drawLine("QUESTION PAPER COMPETENCY", headingPaint, 23f)
            scheme.competencyDistribution.forEach {
                drawWrapped(it)
            }

            y += 8f
            drawLine("IMPORTANT NOTE", headingPaint, 23f)
            drawWrapped(
                "Unit-wise marks indicate the published syllabus weightage. " +
                    "They should not be treated as a guaranteed question-wise " +
                    "distribution in every examination paper."
            )
        } else {
            drawLine("MARKS DISTRIBUTION", headingPaint, 23f)
            drawWrapped(
                "Official unit-wise marks and question-wise distribution " +
                    "will be added after source verification."
            )
        }

        y += 10f
        drawLine("SOURCE / VERIFICATION NOTE", headingPaint, 23f)
        drawWrapped(scheme.verificationNote)
        drawWrapped(
            "Always follow the latest official board notification if " +
                "a revised marking scheme is issued."
        )

        drawFooter(canvas, pageNumber)
        document.finishPage(page)

        document.writeTo(output)
        document.close()

        return output.toByteArray()
    }
}
