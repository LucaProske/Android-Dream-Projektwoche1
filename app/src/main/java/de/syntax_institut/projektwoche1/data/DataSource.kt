package de.syntax_institut.projektwoche1.data

object DataSource {
    val questionsList = listOf(
        // --- Schwierigkeitsstufe 1 (Sehr einfach) ---
        Question(
            id = 101,
            difficulty = 1,
            questionText = "Welche Programmiersprache wurde von Apple entwickelt?",
            answer1 = "Kotlin",
            answer2 = "Java",
            answer3 = "Swift",
            answer4 = "Python",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ist die primäre Sprache für iOS-Apps."
        ),
        Question(
            id = 102,
            difficulty = 1,
            questionText = "Welches Schlüsselwort deklariert eine unveränderliche Variable in Kotlin?",
            answer1 = "var",
            answer2 = "val",
            answer3 = "const",
            answer4 = "let",
            correctAnswer = "answer2",
            phoneJokerHint = "Denke an 'value'."
        ),
        Question(
            id = 103,
            difficulty = 1,
            questionText = "Was ist das Hauptziel von UI-Design?",
            answer1 = "Die App schnell machen",
            answer2 = "Die App sicher machen",
            answer3 = "Die App schön und benutzbar aussehen lassen",
            answer4 = "Die App logisch strukturieren",
            correctAnswer = "answer3",
            phoneJokerHint = "Es geht um das 'Look & Feel'."
        ),
        Question(
            id = 104,
            difficulty = 1,
            questionText = "In Swift, wie kommentiert man eine einzelne Zeile Code?",
            answer1 = "/* Kommentar */",
            answer2 = "// Kommentar",
            answer3 = "# Kommentar",
            answer4 = "",
            correctAnswer = "answer2",
            phoneJokerHint = "Wie in vielen C-basierten Sprachen."
        ),
        Question(
            id = 105,
            difficulty = 1,
            questionText = "Welche IDE wird hauptsächlich für die Kotlin-Entwicklung auf Android verwendet?",
            answer1 = "Xcode",
            answer2 = "Visual Studio Code",
            answer3 = "Android Studio",
            answer4 = "Eclipse",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ist die offizielle IDE für Android."
        ),
        Question(
            id = 106,
            difficulty = 1,
            questionText = "Was bedeutet UX im Kontext von Design?",
            answer1 = "User Experience",
            answer2 = "User Exchange",
            answer3 = "Ultimate Xperience",
            answer4 = "Unified XAML",
            correctAnswer = "answer1",
            phoneJokerHint = "Es geht um die gesamte Nutzererfahrung."
        ),
        Question(
            id = 107,
            difficulty = 1,
            questionText = "Wie nennt man in Swift eine Variable, die einen Wert haben kann oder auch nicht?",
            answer1 = "Konstante",
            answer2 = "Tupel",
            answer3 = "Optional",
            answer4 = "Array",
            correctAnswer = "answer3",
            phoneJokerHint = "Sie kann 'nil' sein."
        ),
        Question(
            id = 108,
            difficulty = 1,
            questionText = "Welcher Button lädt eine Webseite neu?",
            answer1 = "Speichern",
            answer2 = "Zurück",
            answer3 = "Aktualisieren/Reload",
            answer4 = "Drucken",
            correctAnswer = "answer3",
            phoneJokerHint = "Er ist oft ein Pfeil im Kreis."
        ),
        Question(
            id = 109,
            difficulty = 1,
            questionText = "Welches Konzept in Kotlin ist vergleichbar mit Java's `switch` Statement?",
            answer1 = "if/else",
            answer2 = "for-Schleife",
            answer3 = "when-Ausdruck",
            answer4 = "try/catch",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ermöglicht das Matching verschiedener Bedingungen."
        ),
        Question(
            id = 110,
            difficulty = 1,
            questionText = "Was ist ein 'Call to Action' (CTA) im Webdesign?",
            answer1 = "Ein langer Textabschnitt",
            answer2 = "Ein interaktives Element, das Benutzer zu einer Aktion auffordert",
            answer3 = "Ein Bild ohne Link",
            answer4 = "Ein Pop-up-Werbebanner",
            correctAnswer = "answer2",
            phoneJokerHint = "Es soll den Nutzer zum Klicken oder Kaufen anregen."
        ),

        // --- Schwierigkeitsstufe 2 (Einfach) ---
        Question(
            id = 201,
            difficulty = 2,
            questionText = "Was ist der Hauptvorteil von `data class` in Kotlin?",
            answer1 = "Erzwingt Singleton-Muster",
            answer2 = "Generiert automatisch `equals()`, `hashCode()`, `toString()`",
            answer3 = "Erlaubt Mehrfachvererbung",
            answer4 = "Definiert eine Schnittstelle",
            correctAnswer = "answer2",
            phoneJokerHint = "Es spart viel Boilerplate-Code für Datentypen.",
        ),
        Question(
            id = 202,
            difficulty = 2,
            questionText = "In Swift, welches Konzept dient dazu, eine Blaupause für Methoden und Eigenschaften zu definieren, die ein Typ implementieren kann?",
            answer1 = "Class",
            answer2 = "Struct",
            answer3 = "Protocol",
            answer4 = "Enum",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ist wie ein 'Vertrag', den ein Typ erfüllen muss."
        ),
        Question(
            id = 203,
            difficulty = 2,
            questionText = "Was beschreibt der Begriff 'Usability' im UX-Design?",
            answer1 = "Die visuelle Attraktivität",
            answer2 = "Die Fähigkeit des Systems, Bugs zu vermeiden",
            answer3 = "Die Leichtigkeit, mit der Benutzer ein Produkt effektiv, effizient und zufriedenstellend nutzen können",
            answer4 = "Die Geschwindigkeit der Anwendung",
            correctAnswer = "answer3",
            phoneJokerHint = "Es geht darum, wie einfach und gut ein Produkt zu 'gebrauchen' ist."
        ),
        Question(
            id = 204,
            difficulty = 2,
            questionText = "Welches Kotlin-Konzept ist am besten geeignet, um eine Sammlung von Konstanten darzustellen?",
            answer1 = "data class",
            answer2 = "sealed class",
            answer3 = "enum class",
            answer4 = "abstract class",
            correctAnswer = "answer3",
            phoneJokerHint = "Denke an eine feste Anzahl von Werten."
        ),
        Question(
            id = 205,
            difficulty = 2,
            questionText = "Was ist in Swift ein 'Implicitly Unwrapped Optional' und wie wird es deklariert?",
            answer1 = "Ein Optional, das immer `nil` ist, mit `String?`",
            answer2 = "Ein Optional, von dem angenommen wird, dass es immer einen Wert hat, mit `String!`",
            answer3 = "Ein Optional, das nicht entpackt werden kann, mit `String??`",
            answer4 = "Ein Optional, das einen Fehler wirft, wenn es `nil` ist, mit `String??`",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist ein 'gefährliches' Optional, das man vorsichtig verwenden sollte."
        ),
        Question(
            id = 206,
            difficulty = 2,
            questionText = "Was ist ein 'Wireframe' im UI/UX-Design?",
            answer1 = "Ein detailliertes Mockup mit Farben und Grafiken",
            answer2 = "Eine grobe visuelle Darstellung des Layouts und der Funktionalität einer Seite",
            answer3 = "Ein Testbericht zur Benutzerfreundlichkeit",
            answer4 = "Eine schriftliche Beschreibung der Benutzerflüsse",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist das 'Skelett' einer Benutzeroberfläche."
        )
    )
}