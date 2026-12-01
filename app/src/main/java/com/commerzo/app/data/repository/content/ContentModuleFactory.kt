
package com.commerzo.app.data.repository.content

import com.commerzo.app.data.model.content.ContentModule
import com.commerzo.app.data.model.content.ContentModuleType

object ContentModuleFactory {

    fun createModules(
        boardId: String,
        classId: String
    ): List<ContentModule> {

        val isCbse = boardId == "cbse"

        val modules = mutableListOf(

            ContentModule(
                id = "learning_content",
                type = ContentModuleType.LEARNING_CONTENT,
                title = "Learning Content",
                boardId = boardId,
                classId = classId,
                description = "Notes, MCQs and Practice"
            ),

            ContentModule(
                id = "previous_year_papers",
                type = ContentModuleType.PREVIOUS_YEAR_PAPERS,
                title = "Previous Year Papers",
                boardId = boardId,
                classId = classId,
                description = "Previous year question papers"
            ),

            ContentModule(
                id = "sample_papers",
                type = ContentModuleType.SAMPLE_PAPERS,
                title = "Sample Papers",
                boardId = boardId,
                classId = classId,
                description = "Sample and model papers"
            ),

            ContentModule(
                id = "test_series",
                type = ContentModuleType.TEST_SERIES,
                title = if (isCbse) "Mock Tests" else "Test Series",
                boardId = boardId,
                classId = classId,
                description = if (isCbse) {
                    "Model papers, sample papers, previous papers and mock tests"
                } else {
                    "Practice and test series"
                }
            )
        )

        return if (isCbse) {
            modules.filter { module ->
                module.type == ContentModuleType.LEARNING_CONTENT ||
                    module.type == ContentModuleType.TEST_SERIES
            }
        } else {
            modules
        }
    }
}
