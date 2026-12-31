package com.discard.app.data

import com.discard.app.model.SafetyQuizQuestion

object SafetyQuizData {
    val all: List<SafetyQuizQuestion> = listOf(
        SafetyQuizQuestion(
            id = "q1",
            question = "What should you do indoors during an earthquake?",
            options = listOf("Run to the stairs", "Drop, Cover, and Hold On", "Stand near a window"),
            correctIndex = 1,
            explanation = "Drop, Cover, and Hold On protects you from falling objects and shattering glass."
        ),
        SafetyQuizQuestion(
            id = "q2",
            question = "What should you do when encountering moving floodwater?",
            options = listOf("Walk through carefully", "Drive fast across it", "Turn around and move to higher ground"),
            correctIndex = 2,
            explanation = "Even shallow moving water can sweep away people and vehicles."
        ),
        SafetyQuizQuestion(
            id = "q3",
            question = "Is the calm 'eye' of a cyclone safe to go outside?",
            options = listOf("Yes, the storm is over", "No, strong winds will return", "Only for driving"),
            correctIndex = 1,
            explanation = "Wait for official all-clear announcements before leaving shelter."
        )
    )
}
