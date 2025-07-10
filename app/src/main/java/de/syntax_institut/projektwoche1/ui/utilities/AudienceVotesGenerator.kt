package de.syntax_institut.projektwoche1.ui.utilities

fun AudienceVotesGenerator(correctIndex: Int): List<Int> {
    val correct = (40..80).random()
    val remaining = 100 - correct
    val otherVotes = List(3) { 0 }.toMutableList()

    val split1 = (0..remaining).random()
    val split2 = (0..(remaining - split1)).random()
    val split3 = remaining - split1 - split2

    listOf(split1, split2, split3).shuffled().forEachIndexed { i, value ->
 //       val insertIndex = if (i >= correctIndex) i + 1 else i
        otherVotes.add(i, value)
    }

    otherVotes.add(correctIndex, correct)
    return otherVotes
}
//fun generateAudienceVotes(correctIndex: Int): List<Int> {
//    val correct = (40..80).random()
//    val remaining = 100 - correct
//    val splits = List(2) { (0..remaining).random() }.sorted()
//    val first = splits[0]
//    val second = splits[1] - splits[0]
//    val third = remaining - splits[1]
//
//    val allVotes = mutableListOf<Int>()
//    for (i in 0..3) {
//        allVotes.add(
//            when (i) {
//                correctIndex -> correct
//                else -> listOf(first, second, third).removeFirst()
//            }
//        )
//    }
//    return allVotes
//}