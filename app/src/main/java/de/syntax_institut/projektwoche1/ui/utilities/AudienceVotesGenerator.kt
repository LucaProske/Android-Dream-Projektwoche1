package de.syntax_institut.projektwoche1.ui.utilities

fun AudienceVotesGenerator(correctIndex: Int): List<Int> {
    val correct = (40..80).random()
    val remaining = 100 - correct

    val split1 = (0..remaining).random()
    val split2 = (0..(remaining - split1)).random()
    val split3 = remaining - split1 - split2

    val otherVotes = mutableListOf(split1, split2, split3).shuffled()
    val finalVotes = MutableList(4) { 0 }
    var otherVoteIndex = 0

    for (i in 0 until 4) {
        if (i == correctIndex) {
            finalVotes[i] = correct
        } else {
            finalVotes[i] = otherVotes[otherVoteIndex]
            otherVoteIndex++
        }
    }
    return finalVotes
}
