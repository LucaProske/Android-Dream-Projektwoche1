package de.syntax_institut.projektwoche1.data


object DataSource {
    val game =
        GameRound(
            gameStarted = false,
            winningLevel = 0,
            joker1 = true,
            joker1view = false,
            joker2 = true,
            joker2view = false,
            joker3 = true,
            joker3view = false,
            isGameOver = false
        )

    val levels = listOf(
        Level(1, "€ 50"),
        Level(2, "€ 100"),
        Level(3, "€ 200"),
        Level(4, "€ 300"),
        Level(5, "€ 500"),
        Level(6, "€ 1.000"),
        Level(7, "€ 2.000"),
        Level(8, "€ 4.000"),
        Level(9, "€ 8.000"),
        Level(10, "€ 16.000"),
        Level(11, "€ 32.000"),
        Level(12, "€ 64.000"),
        Level(13, "€ 125.000"),
        Level(14, "€ 500.000"),
        Level(15, "€ 1 MILLION")
    ).reversed()

    val questionsList = listOf(
        // Schwierigkeitsstufe 1 (Sehr einfach)
        Question(
            id = 1,
            difficulty = 1,
            questionText = "Welches Schlüsselwort wird in Kotlin verwendet, um eine unveränderliche Variable zu deklarieren?",
            answer1 = "var",
            answer2 = "val",
            answer3 = "const",
            answer4 = "let",
            correctAnswer = "answer2",
            phoneJokerHint = "Denke an 'value' oder 'final' in anderen Sprachen."
        ),
        Question(
            id = 2,
            difficulty = 1,
            questionText = "Wie wird eine Funktion in Kotlin definiert?",
            answer1 = "function name() { ... }",
            answer2 = "func name() { ... }",
            answer3 = "fun name() { ... }",
            answer4 = "def name(): ...",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ist eine Kurzform von 'function'."
        ),
        Question(
            id = 3,
            difficulty = 1,
            questionText = "Welcher Operator wird in Kotlin für die String-Verkettung verwendet?",
            answer1 = "+",
            answer2 = ".",
            answer3 = "-",
            answer4 = "*",
            correctAnswer = "answer1",
            phoneJokerHint = "Ganz klassisch wie in vielen anderen Sprachen auch."
        ),
        Question(
            id = 4,
            difficulty = 1,
            questionText = "Welches ist der Standard-Datentyp für ganze Zahlen in Kotlin, wenn nicht anders angegeben?",
            answer1 = "Short",
            answer2 = "Byte",
            answer3 = "Int",
            answer4 = "Long",
            correctAnswer = "answer3",
            phoneJokerHint = "Der gängigste Typ für Integer-Werte."
        ),
        Question(
            id = 5,
            difficulty = 1,
            questionText = "Wie kommentiert man eine einzelne Zeile in Kotlin?",
            answer1 = "// Kommentar",
            answer2 = "/* Kommentar */",
            answer3 = "# Kommentar",
            answer4 = "-- Kommentar",
            correctAnswer = "answer1",
            phoneJokerHint = "Wie in Java oder C++."
        ),
        Question(
            id = 6,
            difficulty = 1,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Klasse in Kotlin zu definieren?",
            answer1 = "class",
            answer2 = "Class",
            answer3 = "struct",
            answer4 = "object",
            correctAnswer = "answer1",
            phoneJokerHint = "Das englische Wort für 'Klasse'."
        ),
        Question(
            id = 7,
            difficulty = 1,
            questionText = "Wie wird ein Boolean-Wert für 'wahr' in Kotlin geschrieben?",
            answer1 = "True",
            answer2 = "TRUE",
            answer3 = "true",
            answer4 = "1",
            correctAnswer = "answer3",
            phoneJokerHint = "Klein geschrieben, wie in JavaScript."
        ),
        Question(
            id = 8,
            difficulty = 1,
            questionText = "Welches ist das Ergebnis von `5 + 3 * 2` in Kotlin?",
            answer1 = "16",
            answer2 = "11",
            answer3 = "13",
            answer4 = "10",
            correctAnswer = "answer2",
            phoneJokerHint = "Punkt vor Strich beachten: 3 * 2 = 6, dann 5 + 6 = 11."
        ),
        Question(
            id = 9,
            difficulty = 1,
            questionText = "Welches Schlüsselwort wird verwendet, um eine nullable Variable in Kotlin zu deklarieren?",
            answer1 = "var?",
            answer2 = "val?",
            answer3 = "String?",
            answer4 = "Int?",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ist das Fragezeichen nach dem Typ."
        ),
        Question(
            id = 10,
            difficulty = 1,
            questionText = "Was ist die Standard-Einstiegsfunktion (main function) in Kotlin?",
            answer1 = "public static void main(String[] args)",
            answer2 = "fun main()",
            answer3 = "void main()",
            answer4 = "int main()",
            correctAnswer = "answer2",
            phoneJokerHint = "Kurz und prägnant, wie Kotlin selbst."
        ),

        // Stufe 2 (Einfach)
        Question(
            id = 11,
            difficulty = 2,
            questionText = "Welches Schlüsselwort wird verwendet, um eine veränderliche Variable in Kotlin zu deklarieren?",
            answer1 = "val",
            answer2 = "const",
            answer3 = "var",
            answer4 = "let",
            correctAnswer = "answer3",
            phoneJokerHint = "Denke an 'variable'."
        ),
        Question(
            id = 12,
            difficulty = 2,
            questionText = "Was ist der Zweck des `println()`-Befehls in Kotlin?",
            answer1 = "Eine Datei lesen",
            answer2 = "Eine Zeile auf der Konsole ausgeben",
            answer3 = "Eine Variable deklarieren",
            answer4 = "Eine Schleife starten",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist für die Ausgabe auf der Konsole."
        ),
        Question(
            id = 13,
            difficulty = 2,
            questionText = "Welches ist der korrekte Weg, um eine leere Liste von Strings in Kotlin zu erstellen?",
            answer1 = "val list = List<String>()",
            answer2 = "val list = listOf<String>()",
            answer3 = "val list = emptyList<String>()",
            answer4 = "val list = ArrayList<String>()",
            correctAnswer = "answer3",
            phoneJokerHint = "Die spezifischste Funktion für eine leere, unveränderliche Liste."
        ),
        Question(
            id = 14,
            difficulty = 2,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Bedingung zu prüfen und Code auszuführen, wenn sie wahr ist?",
            answer1 = "for",
            answer2 = "while",
            answer3 = "if",
            answer4 = "when",
            correctAnswer = "answer3",
            phoneJokerHint = "Die grundlegende Bedingungsprüfung."
        ),
        Question(
            id = 15,
            difficulty = 2,
            questionText = "Wie wird eine Schleife in Kotlin geschrieben, die über die Zahlen 1 bis 5 iteriert (inklusive 5)?",
            answer1 = "for (i in 1..5)",
            answer2 = "for (i from 1 to 5)",
            answer3 = "for (i in 1..5 step 1)",
            answer4 = "for (i in 1 until 6)",
            correctAnswer = "answer1",
            phoneJokerHint = "Der 'range' Operator ist hier wichtig."
        ),
        Question(
            id = 16,
            difficulty = 2,
            questionText = "Was ist der Zweck des Elvis-Operators (`?:`) in Kotlin?",
            answer1 = "Werte addieren",
            answer2 = "Null-Werte sicher behandeln",
            answer3 = "Zwei Werte vergleichen",
            answer4 = "Eine Schleife beenden",
            correctAnswer = "answer2",
            phoneJokerHint = "Er bietet einen Fallback-Wert für Nullables."
        ),
        Question(
            id = 17,
            difficulty = 2,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Klasse zu erben?",
            answer1 = "inherits",
            answer2 = "extends",
            answer3 = ": (Doppelpunkt)",
            answer4 = "implements",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ist ein einzelnes Zeichen, gefolgt vom Namen der Basisklasse."
        ),
        Question(
            id = 18,
            difficulty = 2,
            questionText = "Was ist der Standard-Zugriffsmodifikator in Kotlin, wenn keiner angegeben ist?",
            answer1 = "public",
            answer2 = "private",
            answer3 = "protected",
            answer4 = "internal",
            correctAnswer = "answer1",
            phoneJokerHint = "Standardmäßig ist alles öffentlich zugänglich."
        ),
        Question(
            id = 19,
            difficulty = 2,
            questionText = "Wie kann man eine Funktion schreiben, die keinen Wert zurückgibt?",
            answer1 = "fun doSomething(): Unit",
            answer2 = "fun doSomething(): Void",
            answer3 = "fun doSomething()",
            answer4 = "Alle oben genannten",
            correctAnswer = "answer4",
            phoneJokerHint = "Kotlin verwendet `Unit` implizit, wenn kein Rückgabetyp angegeben ist."
        ),
        Question(
            id = 20,
            difficulty = 2,
            questionText = "Welches ist der korrekte Weg, um ein Element aus einer veränderlichen Liste (`MutableList`) zu entfernen?",
            answer1 = "myList.delete(item)",
            answer2 = "myList.remove(item)",
            answer3 = "myList.erase(item)",
            answer4 = "myList.drop(item)",
            correctAnswer = "answer2",
            phoneJokerHint = "Die Methode heißt wie in vielen anderen Sprachen auch."
        ),

        // Stufe 3 (Immer noch einfach)
        Question(
            id = 21,
            difficulty = 3,
            questionText = "Was ist ein Data Class in Kotlin?",
            answer1 = "Eine Klasse, die nur Daten speichert und automatisch Methoden wie `equals()`, `hashCode()`, `toString()` generiert.",
            answer2 = "Eine Klasse, die nur Methoden enthält.",
            answer3 = "Eine Klasse, die nur für Datenbankoperationen verwendet wird.",
            answer4 = "Eine Klasse, die keine Instanzen erstellen kann.",
            correctAnswer = "answer1",
            phoneJokerHint = "Sie sind ideal für POJOs (Plain Old Java Objects) in Kotlin."
        ),
        Question(
            id = 22,
            difficulty = 3,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Eigenschaft (Property) zu deklarieren, die nur gelesen werden kann (read-only)?",
            answer1 = "var",
            answer2 = "val",
            answer3 = "const",
            answer4 = "lateinit",
            correctAnswer = "answer2",
            phoneJokerHint = "Kurz für 'value'."
        ),
        Question(
            id = 23,
            difficulty = 3,
            questionText = "Was ist der Zweck des `when`-Ausdrucks in Kotlin?",
            answer1 = "Eine Schleife zu erstellen",
            answer2 = "Eine Bedingung zu prüfen (ähnlich wie `if/else if/else`)",
            answer3 = "Eine Funktion zu definieren",
            answer4 = "Eine Klasse zu erweitern",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist eine verbesserte Version des Switch-Statements."
        ),
        Question(
            id = 24,
            difficulty = 3,
            questionText = "Wie greift man sicher auf eine nullable Variable `myString: String?` zu, um ihre Länge zu erhalten, ohne eine `NullPointerException` zu riskieren?",
            answer1 = "myString.length",
            answer2 = "myString!!.length",
            answer3 = "myString?.length",
            answer4 = "myString.length()",
            correctAnswer = "answer3",
            phoneJokerHint = "Der Safe Call Operator schützt vor Null-Referenzen."
        ),
        Question(
            id = 25,
            difficulty = 3,
            questionText = "Welches ist der korrekte Weg, um eine Erweiterungsfunktion für die Klasse `String` zu definieren, die den String umkehrt?",
            answer1 = "fun String.reverse(): String { ... }",
            answer2 = "extension String.reverse(): String { ... }",
            answer3 = "fun reverse(String): String { ... }",
            answer4 = "String.fun reverse(): String { ... }",
            correctAnswer = "answer1",
            phoneJokerHint = "Der Typ, der erweitert wird, steht vor dem Funktionsnamen."
        ),
        Question(
            id = 26,
            difficulty = 3,
            questionText = "Was ist der Unterschied zwischen `==` und `===` in Kotlin?",
            answer1 = "== vergleicht Referenzen, === vergleicht Werte.",
            answer2 = "== vergleicht Werte, === vergleicht Referenzen.",
            answer3 = "Beide vergleichen Werte.",
            answer4 = "Beide vergleichen Referenzen.",
            correctAnswer = "answer2",
            phoneJokerHint = "Der dreifache Gleichheitsoperator ist für Referenzgleichheit."
        ),
        Question(
            id = 27,
            difficulty = 3,
            questionText = "Welches Schlüsselwort wird verwendet, um eine abstrakte Klasse zu deklarieren?",
            answer1 = "abstract class",
            answer2 = "interface class",
            answer3 = "open class",
            answer4 = "sealed class",
            correctAnswer = "answer1",
            phoneJokerHint = "Wie in Java, aber mit 'class' danach."
        ),
        Question(
            id = 28,
            difficulty = 3,
            questionText = "Was ist der Zweck des `lateinit`-Modifikators?",
            answer1 = "Eine Variable später zu initialisieren, ohne sie nullable zu machen.",
            answer2 = "Eine Variable zu deklarieren, die niemals initialisiert wird.",
            answer3 = "Eine Konstante zu definieren.",
            answer4 = "Eine statische Variable zu erstellen.",
            correctAnswer = "answer1",
            phoneJokerHint = "Nützlich für Dependency Injection oder Android-Lifecycle."
        ),
        Question(
            id = 29,
            difficulty = 3,
            questionText = "Wie wird eine `for`-Schleife geschrieben, die über eine Liste von Elementen iteriert?",
            answer1 = "for (item in myList)",
            answer2 = "for (item of myList)",
            answer3 = "foreach (item in myList)",
            answer4 = "for (myList.each item)",
            correctAnswer = "answer1",
            phoneJokerHint = "Der 'in'-Operator ist hier entscheidend."
        ),
        Question(
            id = 30,
            difficulty = 3,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Funktion als `inline` zu markieren?",
            answer1 = "inline fun",
            answer2 = "inlined fun",
            answer3 = "fast fun",
            answer4 = "optimized fun",
            correctAnswer = "answer1",
            phoneJokerHint = "Es hilft, den Overhead von Lambdas zu reduzieren."
        ),

        // Stufe 4 (Mittelleicht)
        Question(
            id = 31,
            difficulty = 4,
            questionText = "Was ist der Zweck des `object`-Schlüsselworts in Kotlin?",
            answer1 = "Eine neue Instanz einer Klasse zu erstellen.",
            answer2 = "Eine Singleton-Klasse oder ein anonymes Objekt zu definieren.",
            answer3 = "Eine Schnittstelle zu implementieren.",
            answer4 = "Eine abstrakte Klasse zu erstellen.",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist die Kotlin-Art, Singletons zu erstellen."
        ),
        Question(
            id = 32,
            difficulty = 4,
            questionText = "Welches ist der korrekte Weg, um eine `companion object` in einer Kotlin-Klasse zu deklarieren?",
            answer1 = "companion object MyCompanion { ... }",
            answer2 = "static object MyCompanion { ... }",
            answer3 = "object companion MyCompanion { ... }",
            answer4 = "class companion MyCompanion { ... }",
            correctAnswer = "answer1",
            phoneJokerHint = "Es ist wie statische Mitglieder in Java, aber besser."
        ),
        Question(
            id = 33,
            difficulty = 4,
            questionText = "Was ist der Hauptvorteil von Kotlin Coroutines?",
            answer1 = "Sie machen den Code synchron.",
            answer2 = "Sie ermöglichen nicht-blockierende, asynchrone Programmierung auf eine einfachere Weise.",
            answer3 = "Sie ersetzen Threads vollständig.",
            answer4 = "Sie sind nur für UI-Operationen gedacht.",
            correctAnswer = "answer2",
            phoneJokerHint = "Sie vereinfachen das Schreiben von asynchronem Code."
        ),
        Question(
            id = 34,
            difficulty = 4,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Funktion als `suspend` zu markieren?",
            answer1 = "async",
            answer2 = "await",
            answer3 = "suspend",
            answer4 = "coroutine",
            correctAnswer = "answer3",
            phoneJokerHint = "Es zeigt an, dass die Funktion pausiert werden kann."
        ),
        Question(
            id = 35,
            difficulty = 4,
            questionText = "Was ist eine `sealed class` in Kotlin?",
            answer1 = "Eine Klasse, die nicht vererbt werden kann.",
            answer2 = "Eine Klasse, deren Unterklassen in derselben Datei definiert werden müssen und eine eingeschränkte Hierarchie bilden.",
            answer3 = "Eine Klasse, die nur eine Instanz haben kann.",
            answer4 = "Eine Klasse, die nur abstrakte Methoden enthält.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für State-Management und `when`-Ausdrücke."
        ),
        Question(
            id = 36,
            difficulty = 4,
            questionText = "Welches ist der korrekte Weg, um eine Liste von Elementen zu filtern, die eine bestimmte Bedingung erfüllen?",
            answer1 = "myList.map { ... }",
            answer2 = "myList.forEach { ... }",
            answer3 = "myList.filter { ... }",
            answer4 = "myList.reduce { ... }",
            correctAnswer = "answer3",
            phoneJokerHint = "Der Name der Funktion ist selbsterklärend."
        ),
        Question(
            id = 37,
            difficulty = 4,
            questionText = "Was ist der Zweck des `by`-Delegationsmusters in Kotlin?",
            answer1 = "Eine Klasse an eine andere zu vererben.",
            answer2 = "Die Implementierung einer Schnittstelle an ein anderes Objekt zu delegieren.",
            answer3 = "Eine Funktion in eine andere Funktion zu delegieren.",
            answer4 = "Eine Variable zu initialisieren.",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist eine Alternative zur Vererbung für Schnittstellen."
        ),
        Question(
            id = 38,
            difficulty = 4,
            questionText = "Welches ist der korrekte Weg, um eine `Nullable` Variable `myVar` zu überprüfen und nur dann Code auszuführen, wenn sie nicht null ist?",
            answer1 = "if (myVar != null) { ... }",
            answer2 = "myVar?.let { ... }",
            answer3 = "myVar?.run { ... }",
            answer4 = "Alle oben genannten",
            correctAnswer = "answer4",
            phoneJokerHint = "Kotlin bietet mehrere elegante Wege dafür."
        ),
        Question(
            id = 39,
            difficulty = 4,
            questionText = "Was ist ein `Extension Function` in Kotlin?",
            answer1 = "Eine Funktion, die einer Klasse neue Funktionalität hinzufügt, ohne die Klasse selbst zu ändern oder zu erben.",
            answer2 = "Eine Funktion, die nur in einer anderen Funktion verwendet werden kann.",
            answer3 = "Eine Funktion, die eine Klasse erweitert, indem sie neue Eigenschaften hinzufügt.",
            answer4 = "Eine Funktion, die nur für abstrakte Klassen verwendet wird.",
            correctAnswer = "answer1",
            phoneJokerHint = "Sehr nützlich für sauberen und erweiterbaren Code."
        ),
        Question(
            id = 40,
            difficulty = 4,
            questionText = "Welches ist der korrekte Weg, um eine `List` in Kotlin zu sortieren?",
            answer1 = "myList.sort()",
            answer2 = "myList.sorted()",
            answer3 = "myList.order()",
            answer4 = "myList.arranged()",
            correctAnswer = "answer2",
            phoneJokerHint = "`sorted()` gibt eine neue Liste zurück, `sort()` sortiert in-place."
        ),

        // Stufe 5 (Mittel)
        Question(
            id = 41,
            difficulty = 5,
            questionText = "Was ist der Unterschied zwischen `val` und `const val` in Kotlin?",
            answer1 = "`val` ist zur Laufzeit initialisiert, `const val` zur Kompilierzeit.",
            answer2 = "`val` ist veränderlich, `const val` ist unveränderlich.",
            answer3 = "`val` ist für primitive Typen, `const val` für Objekte.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`const val` kann nur auf Top-Level oder in `object` / `companion object` deklariert werden."
        ),
        Question(
            id = 42,
            difficulty = 5,
            questionText = "Welches ist der Zweck des `apply` Scope Functions in Kotlin?",
            answer1 = "Führt einen Block von Code auf einem Objekt aus und gibt das Ergebnis des Blocks zurück.",
            answer2 = "Führt einen Block von Code auf einem Objekt aus und gibt das Objekt selbst zurück.",
            answer3 = "Führt einen Block von Code auf einem Objekt aus und gibt `Unit` zurück.",
            answer4 = "Führt einen Block von Code aus, wenn das Objekt nicht null ist.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für die Konfiguration von Objekten."
        ),
        Question(
            id = 43,
            difficulty = 5,
            questionText = "Was ist eine `infix` Funktion in Kotlin?",
            answer1 = "Eine Funktion, die nur zwischen zwei Operanden aufgerufen werden kann, ohne Punktnotation.",
            answer2 = "Eine Funktion, die nur in einer anderen Funktion verwendet werden kann.",
            answer3 = "Eine Funktion, die einen Lambda-Ausdruck als Argument nimmt.",
            answer4 = "Eine Funktion, die nur für numerische Operationen verwendet wird.",
            correctAnswer = "answer1",
            phoneJokerHint = "Sie verbessern die Lesbarkeit bei bestimmten Operationen."
        ),
        Question(
            id = 44,
            difficulty = 5,
            questionText = "Welches ist der Zweck des `with` Scope Functions in Kotlin?",
            answer1 = "Führt einen Block von Code auf einem Objekt aus und gibt das Objekt selbst zurück.",
            answer2 = "Führt einen Block von Code auf einem Objekt aus und gibt das Ergebnis des Blocks zurück.",
            answer3 = "Führt einen Block von Code auf einem Objekt aus, wenn es nicht null ist.",
            answer4 = "Führt einen Block von Code aus und gibt `Unit` zurück.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ähnlich wie `apply`, aber gibt das Ergebnis des Blocks zurück."
        ),
        Question(
            id = 45,
            difficulty = 5,
            questionText = "Was ist der Unterschied zwischen `List` und `MutableList` in Kotlin?",
            answer1 = "`List` kann Elemente hinzufügen/entfernen, `MutableList` nicht.",
            answer2 = "`List` ist unveränderlich, `MutableList` ist veränderlich.",
            answer3 = "`List` ist für primitive Typen, `MutableList` für Objekte.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer2",
            phoneJokerHint = "Der Name 'Mutable' gibt den Hinweis."
        ),
        Question(
            id = 46,
            difficulty = 5,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Funktion als `tailrec` zu markieren?",
            answer1 = "recursive",
            answer2 = "tailrec",
            answer3 = "optimized",
            answer4 = "loop",
            correctAnswer = "answer2",
            phoneJokerHint = "Es hilft, StackOverflowErrors bei Rekursion zu vermeiden."
        ),
        Question(
            id = 47,
            difficulty = 5,
            questionText = "Was ist ein `Delegated Property` in Kotlin?",
            answer1 = "Eine Eigenschaft, deren Getter und Setter von einer anderen Klasse implementiert werden.",
            answer2 = "Eine Eigenschaft, die nur gelesen werden kann.",
            answer3 = "Eine Eigenschaft, die zur Kompilierzeit initialisiert wird.",
            answer4 = "Eine Eigenschaft, die nur für Data Classes verwendet wird.",
            correctAnswer = "answer1",
            phoneJokerHint = "Bekannte Beispiele sind `lazy` und `observable`."
        ),
        Question(
            id = 48,
            difficulty = 5,
            questionText = "Welches ist der korrekte Weg, um eine `lazy` initialisierte Eigenschaft zu deklarieren?",
            answer1 = "`val myVar: String by lazy { \"Hello\" }`",
            answer2 = "`lazy val myVar: String = \"Hello\"`",
            answer3 = "`val myVar: String = lazy { \"Hello\" }`",
            answer4 = "`lazy { val myVar: String = \"Hello\" }`",
            correctAnswer = "answer1",
            phoneJokerHint = "Das `by`-Schlüsselwort ist hier entscheidend."
        ),
        Question(
            id = 49,
            difficulty = 5,
            questionText = "Was ist ein `Sealed Interface` in Kotlin?",
            answer1 = "Ein Interface, das nicht implementiert werden kann.",
            answer2 = "Ein Interface, dessen Implementierungen in derselben Kompilationseinheit definiert sein müssen.",
            answer3 = "Ein Interface, das nur eine Methode haben kann.",
            answer4 = "Ein Interface, das nur für Data Classes verwendet wird.",
            correctAnswer = "answer2",
            phoneJokerHint = "Es bietet eine eingeschränkte Hierarchie für Interfaces."
        ),
        Question(
            id = 50,
            difficulty = 5,
            questionText = "Welches ist der Zweck des `also` Scope Functions in Kotlin?",
            answer1 = "Führt einen Block von Code auf einem Objekt aus und gibt das Ergebnis des Blocks zurück.",
            answer2 = "Führt einen Block von Code auf einem Objekt aus und gibt das Objekt selbst zurück, wobei `it` als Referenz auf das Objekt dient.",
            answer3 = "Führt einen Block von Code auf einem Objekt aus und gibt `Unit` zurück.",
            answer4 = "Führt einen Block von Code aus, wenn das Objekt nicht null ist.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Side-Effects oder Logging innerhalb einer Chain."
        ),

        // Stufe 6 (Mittel)
        Question(
            id = 51,
            difficulty = 6,
            questionText = "Was ist der Hauptunterschied zwischen `launch` und `async` in Kotlin Coroutines?",
            answer1 = "`launch` gibt einen Wert zurück, `async` nicht.",
            answer2 = "`launch` ist blockierend, `async` ist nicht-blockierend.",
            answer3 = "`launch` gibt einen `Job` zurück, `async` gibt einen `Deferred` (mit einem Ergebnis) zurück.",
            answer4 = "`launch` ist für UI-Updates, `async` für Netzwerkoperationen.",
            correctAnswer = "answer3",
            phoneJokerHint = "`Deferred` ist eine Art `Job`, die ein Ergebnis liefert."
        ),
        Question(
            id = 52,
            difficulty = 6,
            questionText = "Wie wird ein `Flow` in Kotlin Coroutines gesammelt (consumed)?",
            answer1 = "Mit `flow.collect()`",
            answer2 = "Mit `flow.subscribe()`",
            answer3 = "Mit `flow.listen()`",
            answer4 = "Mit `flow.observe()`",
            correctAnswer = "answer1",
            phoneJokerHint = "Der Operator, der die Emissionen des Flows empfängt."
        ),
        Question(
            id = 53,
            difficulty = 6,
            questionText = "Was ist der Zweck von `infix` Funktionen in Kotlin?",
            answer1 = "Sie ermöglichen es, Funktionen ohne Punktnotation oder Klammern zwischen zwei Operanden aufzurufen.",
            answer2 = "Sie sind nur für mathematische Operationen gedacht.",
            answer3 = "Sie ersetzen Erweiterungsfunktionen.",
            answer4 = "Sie sind nur für private Funktionen verfügbar.",
            correctAnswer = "answer1",
            phoneJokerHint = "Denke an `to` bei Maps: `1 to \"one\"`."
        ),
        Question(
            id = 54,
            difficulty = 6,
            questionText = "Welches ist der korrekte Weg, um eine `MutableMap` in Kotlin zu erstellen?",
            answer1 = "`val map = Map<String, Int>()`",
            answer2 = "`val map = mutableMapOf<String, Int>()`",
            answer3 = "`val map = HashMap<String, Int>()`",
            answer4 = "B und C sind korrekt",
            correctAnswer = "answer4",
            phoneJokerHint = "`mutableMapOf` ist die Kotlin-spezifische Funktion, `HashMap` die Java-Klasse."
        ),
        Question(
            id = 55,
            difficulty = 6,
            questionText = "Was ist der Zweck des `run` Scope Functions in Kotlin?",
            answer1 = "Führt einen Block von Code auf einem Objekt aus und gibt das Objekt selbst zurück.",
            answer2 = "Führt einen Block von Code auf einem Objekt aus und gibt das Ergebnis des Blocks zurück, wobei `this` als Referenz auf das Objekt dient.",
            answer3 = "Führt einen Block von Code aus, wenn das Objekt nicht null ist.",
            answer4 = "Gibt immer `Unit` zurück.",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist flexibler als `apply` und `also`."
        ),
        Question(
            id = 56,
            difficulty = 6,
            questionText = "Welches ist der korrekte Weg, um eine `data class` zu kopieren und dabei bestimmte Eigenschaften zu ändern?",
            answer1 = "`myObject.copy(property = newValue)`",
            answer2 = "`myObject.clone(property = newValue)`",
            answer3 = "`myObject.duplicate(property = newValue)`",
            answer4 = "`myObject.rebuild(property = newValue)`",
            correctAnswer = "answer1",
            phoneJokerHint = "Data Classes generieren diese Methode automatisch."
        ),
        Question(
            id = 57,
            difficulty = 6,
            questionText = "Was ist der Zweck von `inline classes` (Value Classes) in Kotlin?",
            answer1 = "Sie ermöglichen das Hinzufügen von Methoden zu primitiven Typen.",
            answer2 = "Sie kapseln einen Wert, ohne einen Overhead für ein neues Objekt zu erzeugen.",
            answer3 = "Sie sind eine Alternative zu Enums.",
            answer4 = "Sie sind nur für Performance-Optimierungen gedacht und sollten immer verwendet werden.",
            correctAnswer = "answer2",
            phoneJokerHint = "Sie sind gut für Typsicherheit ohne Performance-Einbußen."
        ),
        Question(
            id = 58,
            difficulty = 6,
            questionText = "Welches Schlüsselwort wird verwendet, um eine Eigenschaft zu deklarieren, die null sein kann, aber später initialisiert wird und dann nicht mehr null ist?",
            answer1 = "nullable",
            answer2 = "lateinit",
            answer3 = "optional",
            answer4 = "var?",
            correctAnswer = "answer2",
            phoneJokerHint = "Verwende es sparsam und nur, wenn du sicher bist, dass die Initialisierung erfolgt."
        ),
        Question(
            id = 59,
            difficulty = 6,
            questionText = "Was ist der Zweck des `takeIf` und `takeUnless` Scope Functions?",
            answer1 = "Sie führen einen Block aus und geben das Ergebnis zurück.",
            answer2 = "Sie geben das Objekt zurück, wenn eine Bedingung erfüllt ist (`takeIf`) oder nicht erfüllt ist (`takeUnless`), sonst `null`.",
            answer3 = "Sie sind nur für Fehlerbehandlung gedacht.",
            answer4 = "Sie sind veraltet und sollten nicht mehr verwendet werden.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für bedingte Operationen auf Objekten."
        ),
        Question(
            id = 60,
            difficulty = 6,
            questionText = "Welches ist der korrekte Weg, um eine Funktion zu definieren, die einen Lambda-Ausdruck als Parameter akzeptiert?",
            answer1 = "`fun doSomething(action: () -> Unit)`",
            answer2 = "`fun doSomething(action: Lambda)`",
            answer3 = "`fun doSomething(action: Function)`",
            answer4 = "`fun doSomething(action: { -> Unit })`",
            correctAnswer = "answer1",
            phoneJokerHint = "Die Klammern `()` stehen für Parameter, `Unit` für den Rückgabetyp."
        ),

        // Stufe 7 (Mittelschwer)
        Question(
            id = 61,
            difficulty = 7,
            questionText = "Was ist der Unterschied zwischen `by lazy` und `lateinit`?",
            answer1 = "`by lazy` ist für `val` und `var`, `lateinit` nur für `var`.",
            answer2 = "`by lazy` initialisiert beim ersten Zugriff, `lateinit` muss manuell initialisiert werden.",
            answer3 = "`by lazy` ist für nullable Typen, `lateinit` für nicht-nullable.",
            answer4 = "Alle oben genannten",
            correctAnswer = "answer4",
            phoneJokerHint = "Beide dienen der verzögerten Initialisierung, aber mit wichtigen Unterschieden."
        ),
        Question(
            id = 62,
            difficulty = 7,
            questionText = "Welches ist der Zweck des `Flow` in Kotlin Coroutines im Vergleich zu `LiveData`?",
            answer1 = "`Flow` ist synchron, `LiveData` ist asynchron.",
            answer2 = "`Flow` ist ein Kalt-Stream, `LiveData` ist ein Heiß-Stream.",
            answer3 = "`Flow` ist nur für UI-Updates, `LiveData` für Datenverarbeitung.",
            answer4 = "`Flow` ist nur für Android, `LiveData` ist plattformübergreifend.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ein Kalt-Stream startet nur, wenn er gesammelt wird; ein Heiß-Stream läuft immer."
        ),
        Question(
            id = 63,
            difficulty = 7,
            questionText = "Was ist der Zweck der `reified` Typ-Parameter in Kotlin?",
            answer1 = "Sie erlauben es, Typinformationen zur Laufzeit zu erhalten, die sonst wegen Type Erasure verloren gingen.",
            answer2 = "Sie sind nur für Generics in Java-Kompatibilität gedacht.",
            answer3 = "Sie ermöglichen das Erstellen von Instanzen generischer Typen.",
            answer4 = "Sie sind nur für `inline` Funktionen verfügbar.",
            correctAnswer = "answer1",
            phoneJokerHint = "Nützlich für Funktionen wie `isA<T>()` oder das Erstellen von Arrays generischer Typen."
        ),
        Question(
            id = 64,
            difficulty = 7,
            questionText = "Welches ist der korrekte Weg, um eine `data class` als `Serializable` zu markieren, um sie zwischen Activities zu übergeben?",
            answer1 = "`data class MyData(...) : Serializable`",
            answer2 = "`data class MyData(...) : Parcelable`",
            answer3 = "`data class MyData(...) : Bundle`",
            answer4 = "`data class MyData(...) : Intent`",
            correctAnswer = "answer2",
            phoneJokerHint = "`Parcelable` ist die performantere und Android-spezifische Schnittstelle."
        ),
        Question(
            id = 65,
            difficulty = 7,
            questionText = "Was ist der Unterschied zwischen `map` und `flatMap` bei Collections in Kotlin?",
            answer1 = "`map` transformiert jedes Element, `flatMap` transformiert und \"flacht\" Listen von Listen ab.",
            answer2 = "`map` ist für Listen, `flatMap` für Maps.",
            answer3 = "`map` gibt eine neue Liste zurück, `flatMap` ändert die ursprüngliche Liste.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`flatMap` ist nützlich, wenn die Transformation selbst eine Sammlung zurückgibt."
        ),
        Question(
            id = 66,
            difficulty = 7,
            questionText = "Welches ist der Zweck des `runBlocking` Coroutine Builders?",
            answer1 = "Er startet eine nicht-blockierende Coroutine.",
            answer2 = "Er blockiert den aktuellen Thread, bis die Coroutine abgeschlossen ist.",
            answer3 = "Er ist nur für UI-Threads gedacht.",
            answer4 = "Er ist eine Alternative zu `launch`.",
            correctAnswer = "answer2",
            phoneJokerHint = "Hauptsächlich für Tests oder die `main`-Funktion gedacht."
        ),
        Question(
            id = 67,
            difficulty = 7,
            questionText = "Was ist der Zweck von `object expressions` in Kotlin?",
            answer1 = "Eine anonyme Klasse zu erstellen, die eine Schnittstelle implementiert oder eine Klasse erweitert.",
            answer2 = "Eine Singleton-Klasse zu definieren.",
            answer3 = "Eine statische Methode zu erstellen.",
            answer4 = "Eine Konstante zu deklarieren.",
            correctAnswer = "answer1",
            phoneJokerHint = "Ähnlich wie anonyme innere Klassen in Java."
        ),
        Question(
            id = 68,
            difficulty = 7,
            questionText = "Welches ist der korrekte Weg, um eine `when`-Anweisung als Ausdruck zu verwenden, der einen Wert zurückgibt?",
            answer1 = "`val result = when (value) { ... }`",
            answer2 = "`when (value) { ... }` (immer ein Ausdruck)",
            answer3 = "`val result = when (value) -> { ... }`",
            answer4 = "`when (value) returns { ... }`",
            correctAnswer = "answer1",
            phoneJokerHint = "Der `when`-Ausdruck muss alle Fälle abdecken oder einen `else`-Zweig haben."
        ),
        Question(
            id = 69,
            difficulty = 7,
            questionText = "Was ist der Zweck des `by viewModels()` Delegaten in Android mit Kotlin?",
            answer1 = "Er erstellt eine neue Instanz eines ViewModels bei jeder Aktivität.",
            answer2 = "Er stellt ein ViewModel bereit, das an den Lebenszyklus einer Activity/Fragment gebunden ist und bei Konfigurationsänderungen erhalten bleibt.",
            answer3 = "Er ist eine Alternative zu `findViewById()`.",
            answer4 = "Er wird verwendet, um eine Datenbank zu initialisieren.",
            correctAnswer = "answer2",
            phoneJokerHint = "Er ist Teil der Android Architecture Components."
        ),
        Question(
            id = 70,
            difficulty = 7,
            questionText = "Welches ist der Zweck von `typealias` in Kotlin?",
            answer1 = "Einen neuen Typ zu erstellen.",
            answer2 = "Einem bestehenden Typ einen alternativen Namen zu geben.",
            answer3 = "Eine Klasse umzubenennen.",
            answer4 = "Eine Schnittstelle zu definieren.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für die Verbesserung der Lesbarkeit von komplexen Typen."
        ),

        // Stufe 8 (Schwer)
        Question(
            id = 71,
            difficulty = 8,
            questionText = "Was ist der Unterschied zwischen `StateFlow` und `SharedFlow` in Kotlin Coroutines?",
            answer1 = "`StateFlow` hat einen initialen Wert und ist heiß, `SharedFlow` hat keinen initialen Wert und kann heiß oder kalt sein.",
            answer2 = "`StateFlow` ist kalt, `SharedFlow` ist heiß.",
            answer3 = "`StateFlow` ist nur für UI-Zustände, `SharedFlow` für Ereignisse.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`StateFlow` ist eine spezialisierte `SharedFlow`-Variante für Zustände."
        ),
        Question(
            id = 72,
            difficulty = 8,
            questionText = "Welches ist der Zweck des `Flow.onEach` Operators?",
            answer1 = "Er transformiert jedes Element im Flow.",
            answer2 = "Er führt eine Aktion für jedes Element aus, ohne das Element selbst zu ändern.",
            answer3 = "Er filtert Elemente aus dem Flow.",
            answer4 = "Er sammelt alle Elemente in einer Liste.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Side-Effects wie Logging oder Debugging."
        ),
        Question(
            id = 73,
            difficulty = 8,
            questionText = "Was ist der Zweck des `expect`/`actual` Mechanismus in Kotlin Multiplatform (KMP)?",
            answer1 = "Er ermöglicht es, plattformspezifischen Code in einer gemeinsamen Codebasis zu schreiben.",
            answer2 = "Er ist ein Test-Framework für KMP.",
            answer3 = "Er wird verwendet, um Abhängigkeiten zu verwalten.",
            answer4 = "Er ist eine Alternative zu Coroutines in KMP.",
            correctAnswer = "answer1",
            phoneJokerHint = "Er löst das Problem der plattformspezifischen Implementierungen."
        ),
        Question(
            id = 74,
            difficulty = 8,
            questionText = "Welches ist der korrekte Weg, um eine `suspend` Funktion in einem nicht-Coroutine-Kontext aufzurufen?",
            answer1 = "Direkt aufrufen.",
            answer2 = "Innerhalb eines `runBlocking` oder eines anderen Coroutine-Builders.",
            answer3 = "Innerhalb einer `main` Funktion.",
            answer4 = "Gar nicht möglich.",
            correctAnswer = "answer2",
            phoneJokerHint = "`suspend`-Funktionen können nur von anderen `suspend`-Funktionen oder Coroutine-Buildern aufgerufen werden."
        ),
        Question(
            id = 75,
            difficulty = 8,
            questionText = "Was ist ein `Contract` in Kotlin und wofür wird es verwendet?",
            answer1 = "Eine Schnittstelle zur Definition von API-Verträgen.",
            answer2 = "Ein Mechanismus zur Beschreibung des Verhaltens von Funktionen für den Compiler, z.B. für Smart Casts.",
            answer3 = "Eine Möglichkeit, Datenbanktransaktionen zu verwalten.",
            answer4 = "Ein Test-Framework für Unit-Tests.",
            correctAnswer = "answer2",
            phoneJokerHint = "Es hilft dem Compiler, den Code besser zu verstehen und zu optimieren."
        ),
        Question(
            id = 76,
            difficulty = 8,
            questionText = "Welches ist der Zweck des `crossinline` Modifikators für Lambda-Parameter?",
            answer1 = "Es erlaubt nicht-lokale Returns aus dem Lambda.",
            answer2 = "Es verbietet nicht-lokale Returns aus dem Lambda.",
            answer3 = "Es macht das Lambda zu einer Coroutine.",
            answer4 = "Es zwingt das Lambda, inline zu sein.",
            correctAnswer = "answer2",
            phoneJokerHint = "Verhindert unerwartetes Verhalten bei `inline` Funktionen."
        ),
        Question(
            id = 77,
            difficulty = 8,
            questionText = "Was ist der Unterschied zwischen `inline` und `noinline` für Lambda-Parameter?",
            answer1 = "`inline` macht das Lambda zu einer Coroutine, `noinline` nicht.",
            answer2 = "`inline` inlined das Lambda, `noinline` verhindert das Inlining.",
            answer3 = "`inline` erlaubt nicht-lokale Returns, `noinline` nicht.",
            answer4 = "Alle oben genannten",
            correctAnswer = "answer2",
            phoneJokerHint = "Steuert das Kompilierverhalten von Lambdas in Inline-Funktionen."
        ),
        Question(
            id = 78,
            difficulty = 8,
            questionText = "Was ist der Zweck von `type-safe builders` in Kotlin?",
            answer1 = "Sie ermöglichen das Erstellen von DSLs (Domain Specific Languages) mit einer Kotlin-ähnlichen Syntax.",
            answer2 = "Sie sind nur für die Erstellung von UI-Komponenten gedacht.",
            answer3 = "Sie ersetzen XML-Layouts in Android.",
            answer4 = "Sie sind ein Werkzeug zur Code-Generierung.",
            correctAnswer = "answer1",
            phoneJokerHint = "Jetpack Compose verwendet dieses Konzept."
        ),
        Question(
            id = 79,
            difficulty = 8,
            questionText = "Welches ist der korrekte Weg, um eine `Flow` zu erstellen, die Werte in einem bestimmten Intervall emittiert?",
            answer1 = "`flow { while(true) { emit(Unit); delay(1000) } }`",
            answer2 = "`flowOf(interval = 1000)`",
            answer3 = "`tickerFlow(1000)`",
            answer4 = "`intervalFlow(1000)`",
            correctAnswer = "answer1",
            phoneJokerHint = "Man kann eine Schleife mit `delay` innerhalb eines `flow` Builders verwenden."
        ),
        Question(
            id = 80,
            difficulty = 8,
            questionText = "Was ist der Zweck des `operator` Modifikators in Kotlin?",
            answer1 = "Er erlaubt es, eine Funktion als Operator zu überladen (z.B. `+`, `-`, `*`).",
            answer2 = "Er macht eine Funktion statisch.",
            answer3 = "Er erlaubt es, eine Funktion als Erweiterungsfunktion zu verwenden.",
            answer4 = "Er ist nur für mathematische Operationen gedacht.",
            correctAnswer = "answer1",
            phoneJokerHint = "Ermöglicht das Schreiben von Code im mathematischen Stil."
        ),

        // Stufe 9 (Sehr schwer)
        Question(
            id = 81,
            difficulty = 9,
            questionText = "Was ist der Unterschied zwischen `CoroutineScope` und `CoroutineContext`?",
            answer1 = "`CoroutineScope` definiert den Lebenszyklus einer Coroutine, `CoroutineContext` ist eine Menge von Elementen, die das Verhalten einer Coroutine definieren.",
            answer2 = "`CoroutineScope` ist für UI-Coroutines, `CoroutineContext` für Hintergrund-Coroutines.",
            answer3 = "`CoroutineScope` ist eine Schnittstelle, `CoroutineContext` eine Klasse.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`CoroutineContext` ist eine Art 'Karte' für Coroutine-Elemente."
        ),
        Question(
            id = 82,
            difficulty = 9,
            questionText = "Welches ist der Zweck des `withContext` Coroutine-Funktion?",
            answer1 = "Eine neue Coroutine in einem neuen Scope zu starten.",
            answer2 = "Den Dispatcher einer Coroutine zu wechseln und nach Abschluss des Blocks zum ursprünglichen Dispatcher zurückzukehren.",
            answer3 = "Eine blockierende Operation auszuführen.",
            answer4 = "Eine Coroutine abzubrechen.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ideal für I/O-Operationen, die auf einem anderen Thread laufen sollen."
        ),
        Question(
            id = 83,
            difficulty = 9,
            questionText = "Wie kann man in Kotlin Multiplatform (KMP) eine gemeinsame Schnittstelle definieren, die plattformspezifische Implementierungen hat?",
            answer1 = "Mit `expect interface` in Common-Modul und `actual class` in Plattform-Modulen.",
            answer2 = "Mit `interface` in Common-Modul und `class` in Plattform-Modulen.",
            answer3 = "Mit `abstract interface` in Common-Modul.",
            answer4 = "KMP unterstützt keine plattformspezifischen Schnittstellen.",
            correctAnswer = "answer1",
            phoneJokerHint = "Das `expect`/`actual`-Konzept ist der Kern von KMP."
        ),
        Question(
            id = 84,
            difficulty = 9,
            questionText = "Was ist der Zweck des `Flow.buffer` Operators?",
            answer1 = "Er speichert alle emittierten Elemente, bevor sie gesammelt werden.",
            answer2 = "Er puffert emittierte Elemente, wenn der Collector langsamer ist als der Emitter, um Backpressure zu handhaben.",
            answer3 = "Er verzögert die Emission von Elementen.",
            answer4 = "Er wandelt einen Flow in einen StateFlow um.",
            correctAnswer = "answer2",
            phoneJokerHint = "Er hilft, die Leistung von Flows zu optimieren, wenn Emitter und Collector unterschiedliche Geschwindigkeiten haben."
        ),
        Question(
            id = 85,
            difficulty = 9,
            questionText = "Welches ist der Zweck des `@JvmStatic` Annotations in Kotlin?",
            answer1 = "Eine Funktion oder Eigenschaft statisch zu machen, sodass sie von Java aus direkt aufgerufen werden kann.",
            answer2 = "Eine Funktion für die JVM zu optimieren.",
            answer3 = "Eine Klasse als Singleton zu markieren.",
            answer4 = "Eine Coroutine zu starten.",
            correctAnswer = "answer1",
            phoneJokerHint = "Wichtig für die Interoperabilität mit Java-Code."
        ),
        Question(
            id = 86,
            difficulty = 9,
            questionText = "Was ist der Unterschied zwischen `Channel` und `Flow` in Kotlin Coroutines?",
            answer1 = "`Channel` ist ein Heiß-Stream und ein Kommunikationskanal, `Flow` ist ein Kalt-Stream für die Datenfluss-Verarbeitung.",
            answer2 = "`Channel` ist synchron, `Flow` ist asynchron.",
            answer3 = "`Channel` ist nur für UI-Updates, `Flow` für Hintergrundaufgaben.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`Channel` kann von mehreren Sendern und Empfängern verwendet werden."
        ),
        Question(
            id = 87,
            difficulty = 9,
            questionText = "Welches ist der Zweck von `suspendCancellableCoroutine`?",
            answer1 = "Eine Coroutine ohne Unterbrechung auszuführen.",
            answer2 = "Eine suspend-Funktion in eine normale Funktion umzuwandeln.",
            answer3 = "Eine suspend-Funktion zu erstellen, die eine Fortsetzung manuell fortsetzt oder abbricht.",
            answer4 = "Eine Coroutine zu starten, die niemals abbricht.",
            correctAnswer = "answer3",
            phoneJokerHint = "Nützlich für die Integration von Callback-basierten APIs in Coroutines."
        ),
        Question(
            id = 88,
            difficulty = 9,
            questionText = "Was ist der Zweck des `Flow.conflate` Operators?",
            answer1 = "Er kombiniert mehrere Flows zu einem.",
            answer2 = "Er puffert die neuesten Werte und verwirft ältere, wenn der Collector nicht schnell genug ist.",
            answer3 = "Er verzögert die Emission von Elementen.",
            answer4 = "Er führt eine Transformation auf den Elementen durch.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich, wenn nur der aktuellste Zustand relevant ist (z.B. UI-Updates)."
        ),
        Question(
            id = 89,
            difficulty = 9,
            questionText = "Welches ist der Zweck des `Flow.debounce` Operators?",
            answer1 = "Er emittiert nur den letzten Wert innerhalb eines bestimmten Zeitfensters.",
            answer2 = "Er verzögert die Emission jedes Elements um eine feste Zeit.",
            answer3 = "Er filtert doppelte Elemente aus dem Flow.",
            answer4 = "Er kombiniert mehrere Flows.",
            correctAnswer = "answer1",
            phoneJokerHint = "Nützlich für Suchfelder, um nicht bei jedem Tastendruck eine Suche auszulösen."
        ),
        Question(
            id = 90,
            difficulty = 9,
            questionText = "Welches ist der Zweck des `Flow.flatMapConcat` Operators?",
            answer1 = "Er transformiert jedes Element in einen neuen Flow und konkateniert diese Flows sequenziell.",
            answer2 = "Er transformiert jedes Element in einen neuen Flow und führt diese Flows parallel aus.",
            answer3 = "Er flacht eine Liste von Listen ab.",
            answer4 = "Er filtert Elemente aus dem Flow.",
            correctAnswer = "answer1",
            phoneJokerHint = "Die Operationen werden nacheinander ausgeführt, ohne sich zu überlappen."
        ),

        // Stufe 10 (Expertenwissen)
        Question(
            id = 91,
            difficulty = 10,
            questionText = "Was ist der Unterschied zwischen `Flow.flatMapConcat`, `Flow.flatMapMerge` und `Flow.flatMapLatest`?",
            answer1 = "`Concat` führt sequenziell aus, `Merge` parallel, `Latest` bricht vorherige ab.",
            answer2 = "`Concat` ist für Listen, `Merge` für Maps, `Latest` für Sets.",
            answer3 = "`Concat` ist synchron, `Merge` asynchron, `Latest` blockierend.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "Diese Operatoren steuern die Konkurrenz und Reihenfolge von Flows."
        ),
        Question(
            id = 92,
            difficulty = 10,
            questionText = "Welches ist der Zweck des `CoroutineExceptionHandler` in Kotlin Coroutines?",
            answer1 = "Er fängt alle Exceptions in einer Coroutine ab.",
            answer2 = "Er fängt Exceptions ab, die nicht von einem `Job` abgefangen werden.",
            answer3 = "Er ist ein Ersatz für `try-catch`-Blöcke.",
            answer4 = "Er wird nur für UI-Fehler verwendet.",
            correctAnswer = "answer2",
            phoneJokerHint = "Er ist der letzte Rettungsanker für ungefangene Exceptions in Coroutinen."
        ),
        Question(
            id = 93,
            difficulty = 10,
            questionText = "Wie kann man in Kotlin Multiplatform (KMP) eine gemeinsame Datenbanklösung implementieren, die auf allen Plattformen funktioniert?",
            answer1 = "Mit Room-Datenbanken.",
            answer2 = "Mit Realm-Datenbanken.",
            answer3 = "Mit SQLDelight oder Ktor-Client für Remote-Datenbanken.",
            answer4 = "Nur mit plattformspezifischen Datenbanken.",
            correctAnswer = "answer3",
            phoneJokerHint = "SQLDelight generiert Kotlin-Code für SQLite-Datenbanken."
        ),
        Question(
            id = 94,
            difficulty = 10,
            questionText = "Was ist der Zweck des `Flow.onCompletion` Operators?",
            answer1 = "Er wird aufgerufen, wenn der Flow erfolgreich abgeschlossen wird.",
            answer2 = "Er wird aufgerufen, wenn der Flow abgeschlossen wird, unabhängig davon, ob er erfolgreich war oder abgebrochen wurde.",
            answer3 = "Er wird aufgerufen, wenn eine Exception im Flow auftritt.",
            answer4 = "Er wird aufgerufen, bevor der Flow startet.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Aufräumarbeiten oder das Schließen von Ressourcen."
        ),
        Question(
            id = 95,
            difficulty = 10,
            questionText = "Welches ist der Zweck des `Flow.retryWhen` Operators?",
            answer1 = "Er versucht, den Flow immer wieder neu zu starten, wenn ein Fehler auftritt.",
            answer2 = "Er versucht, den Flow basierend auf einer Bedingung und einer Verzögerungsstrategie neu zu abonnieren, wenn ein Fehler auftritt.",
            answer3 = "Er fängt Exceptions ab und ignoriert sie.",
            answer4 = "Er ist nur für Netzwerkfehler gedacht.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ermöglicht flexible Fehlerbehandlungs- und Wiederholungsstrategien."
        ),
        Question(
            id = 96,
            difficulty = 10,
            questionText = "Was ist der Zweck von `Type-Safe Builders` mit dem `@DslMarker` Annotation?",
            answer1 = "Sie verhindern, dass DSL-Elemente außerhalb des korrekten Kontexts verwendet werden.",
            answer2 = "Sie markieren eine DSL als sicher für die Verwendung mit anderen Sprachen.",
            answer3 = "Sie erzeugen automatisch Code für die DSL.",
            answer4 = "Sie sind nur für die Erstellung von Android-Layouts gedacht.",
            correctAnswer = "answer1",
            phoneJokerHint = "Sie verbessern die Typsicherheit und verhindern Fehler in DSLs."
        ),
        Question(
            id = 97,
            difficulty = 10,
            questionText = "Welches ist der Zweck des `Flow.cancellable` Operators?",
            answer1 = "Er macht einen Flow nicht-abbrechbar.",
            answer2 = "Er stellt sicher, dass die Upstream-Coroutine abgebrochen wird, wenn der Collector abbricht.",
            answer3 = "Er wird verwendet, um einen Flow zu beenden.",
            answer4 = "Er ist nur für Cold Flows relevant.",
            correctAnswer = "answer2",
            phoneJokerHint = "Wichtig für die Ressourcenfreigabe in Cold Flows."
        ),
        Question(
            id = 98,
            difficulty = 10,
            questionText = "Was ist der Unterschied zwischen `runCatching` und einem normalen `try-catch` Block in Kotlin?",
            answer1 = "`runCatching` gibt ein `Result` Objekt zurück, `try-catch` wirft eine Exception.",
            answer2 = "`runCatching` ist nur für Coroutines, `try-catch` für normalen Code.",
            answer3 = "`runCatching` fängt nur bestimmte Exceptions ab.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`Result` ist ein Typ, der Erfolg oder Misserfolg kapselt."
        ),
        Question(
            id = 99,
            difficulty = 10,
            questionText = "Welches ist der Zweck des `Flow.onStart` Operators?",
            answer1 = "Er führt eine Aktion aus, wenn der Flow erfolgreich abgeschlossen wird.",
            answer2 = "Er führt eine Aktion aus, bevor der Flow zu emittieren beginnt.",
            answer3 = "Er fängt Exceptions ab, die im Flow auftreten.",
            answer4 = "Er transformiert das erste Element des Flows.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Initialisierungen oder das Anzeigen eines Ladezustands."
        ),
        Question(
            id = 100,
            difficulty = 10,
            questionText = "Was ist der Zweck von `Kotlin Symbol Processing (KSP)`?",
            answer1 = "Es ist ein Build-System für Kotlin-Projekte.",
            answer2 = "Es ist ein Tool zur Code-Generierung, das auf der Kotlin-Compiler-API basiert.",
            answer3 = "Es ist ein Test-Framework für Kotlin.",
            answer4 = "Es ist eine Alternative zu Reflection in Kotlin.",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist der Nachfolger von `kapt` für Kotlin-spezifische Annotation Processing."
        ),

        // Stufe 11 (Sehr schwer)
        Question(
            id = 101,
            difficulty = 11,
            questionText = "Was ist der Unterschied zwischen `CoroutineContext.plus()` und `CoroutineContext.minusKey()`?",
            answer1 = "`plus()` fügt Elemente hinzu, `minusKey()` entfernt Elemente basierend auf ihrem Schlüssel.",
            answer2 = "`plus()` ist für Addition, `minusKey()` für Subtraktion.",
            answer3 = "`plus()` ist nur für `Job`, `minusKey()` für `Dispatcher`.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "Diese Operatoren manipulieren den Kontext einer Coroutine."
        ),
        Question(
            id = 102,
            difficulty = 11,
            questionText = "Welches ist der Zweck des `Flow.flowOn` Operators?",
            answer1 = "Er ändert den Dispatcher für die nachgeschalteten Operationen im Flow.",
            answer2 = "Er ändert den Dispatcher für die vorgelagerten (upstream) Operationen im Flow.",
            answer3 = "Er führt den Flow auf dem UI-Thread aus.",
            answer4 = "Er ist nur für Cold Flows relevant.",
            correctAnswer = "answer2",
            phoneJokerHint = "Er ist wichtig für die Ausführung von datenintensiven Operationen auf einem Hintergrund-Dispatcher."
        ),
        Question(
            id = 103,
            difficulty = 11,
            questionText = "Was ist der Zweck von `Kotlin/Native` und wie unterscheidet es sich von `Kotlin/JVM`?",
            answer1 = "`Kotlin/Native` kompiliert zu nativem Code, `Kotlin/JVM` zu JVM-Bytecode.",
            answer2 = "`Kotlin/Native` ist nur für iOS, `Kotlin/JVM` für Android.",
            answer3 = "`Kotlin/Native` ist synchron, `Kotlin/JVM` asynchron.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`Kotlin/Native` zielt auf Plattformen ab, die keine JVM haben."
        ),
        Question(
            id = 104,
            difficulty = 11,
            questionText = "Welches ist der Zweck des `Flow.zip` Operators?",
            answer1 = "Er kombiniert Elemente aus mehreren Flows, indem er sie zu einem einzigen Flow zusammenführt.",
            answer2 = "Er kombiniert Elemente aus zwei Flows paarweise zu einem neuen Flow.",
            answer3 = "Er komprimiert einen Flow.",
            answer4 = "Er filtert Elemente aus zwei Flows.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich, wenn Sie Elemente von zwei Flows synchron verarbeiten müssen."
        ),
        Question(
            id = 105,
            difficulty = 11,
            questionText = "Was ist der Zweck des `Flow.transform` Operators?",
            answer1 = "Er transformiert jedes Element im Flow.",
            answer2 = "Er ermöglicht es, beliebige Transformationen durchzuführen, einschließlich der Emission von 0, 1 oder mehreren Werten für jedes Eingabeelement.",
            answer3 = "Er filtert Elemente aus dem Flow.",
            answer4 = "Er reduziert den Flow auf einen einzigen Wert.",
            correctAnswer = "answer2",
            phoneJokerHint = "Bietet mehr Flexibilität als `map` oder `filter`."
        ),
        Question(
            id = 106,
            difficulty = 11,
            questionText = "Welches ist der Zweck von `CoroutineDispatcher.Main.immediate`?",
            answer1 = "Er führt Coroutines sofort auf dem Haupt-Thread aus, ohne sie in die Event-Queue zu stellen.",
            answer2 = "Er führt Coroutines asynchron auf dem Haupt-Thread aus.",
            answer3 = "Er ist eine Alternative zu `Dispatchers.Default`.",
            answer4 = "Er ist nur für Tests gedacht.",
            correctAnswer = "answer1",
            phoneJokerHint = "Vorsicht bei der Verwendung, da er den UI-Thread blockieren kann."
        ),
        Question(
            id = 107,
            difficulty = 11,
            questionText = "Was ist der Unterschied zwischen `suspend` und `blocking` Operationen in Coroutines?",
            answer1 = "`suspend` blockiert den Thread, `blocking` nicht.",
            answer2 = "`suspend` pausiert die Coroutine ohne den Thread zu blockieren, `blocking` blockiert den Thread.",
            answer3 = "`suspend` ist synchron, `blocking` asynchron.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer2",
            phoneJokerHint = "Der Hauptvorteil von Coroutines ist die nicht-blockierende Natur von `suspend`."
        ),
        Question(
            id = 108,
            difficulty = 11,
            questionText = "Welches ist der Zweck des `Flow.onEach` Operators?",
            answer1 = "Er transformiert jedes Element im Flow.",
            answer2 = "Er führt eine Aktion für jedes Element aus, ohne das Element selbst zu ändern.",
            answer3 = "Er filtert Elemente aus dem Flow.",
            answer4 = "Er sammelt alle Elemente in einer Liste.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Side-Effects, die den Flow nicht beeinflussen sollen."
        ),
        Question(
            id = 109,
            difficulty = 11,
            questionText = "Was ist der Zweck des `Flow.catch` Operators?",
            answer1 = "Er fängt alle Exceptions im Flow ab.",
            answer2 = "Er fängt Exceptions ab, die von Upstream-Operatoren emittiert werden, und kann sie verarbeiten oder weiterleiten.",
            answer3 = "Er wird verwendet, um einen Flow zu beenden.",
            answer4 = "Er ist nur für Netzwerkfehler gedacht.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ermöglicht die Fehlerbehandlung innerhalb des Flow-Pipelines."
        ),
        Question(
            id = 110,
            difficulty = 11,
            questionText = "Welches ist der Zweck von `kotlinx.serialization`?",
            answer1 = "Eine Bibliothek zur JSON-Verarbeitung.",
            answer2 = "Eine Bibliothek zur plattformübergreifenden Serialisierung/Deserialisierung von Objekten.",
            answer3 = "Eine Bibliothek für Datenbankoperationen.",
            answer4 = "Eine Bibliothek für Netzwerkkommunikation.",
            correctAnswer = "answer2",
            phoneJokerHint = "Unterstützt verschiedene Formate wie JSON, Protobuf, CBOR."
        ),

        // Stufe 12 (Expertenwissen)
        Question(
            id = 111,
            difficulty = 12,
            questionText = "Was ist der Zweck des `CoroutineExceptionHandler` in Kotlin Coroutines?",
            answer1 = "Er fängt alle Exceptions in einer Coroutine ab.",
            answer2 = "Er fängt Exceptions ab, die nicht von einem `Job` abgefangen werden.",
            answer3 = "Er ist ein Ersatz für `try-catch`-Blöcke.",
            answer4 = "Er wird nur für UI-Fehler verwendet.",
            correctAnswer = "answer2",
            phoneJokerHint = "Wird für 'unbehandelte' Ausnahmen in der Coroutine-Hierarchie verwendet."
        ),
        Question(
            id = 112,
            difficulty = 12,
            questionText = "Welches ist der Zweck des `Flow.onCompletion` Operators?",
            answer1 = "Er wird aufgerufen, wenn der Flow erfolgreich abgeschlossen wird.",
            answer2 = "Er wird aufgerufen, wenn der Flow abgeschlossen wird, unabhängig davon, ob er erfolgreich war oder abgebrochen wurde.",
            answer3 = "Er wird aufgerufen, wenn eine Exception im Flow auftritt.",
            answer4 = "Er wird aufgerufen, bevor der Flow startet.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Aufräumarbeiten, die immer ausgeführt werden sollen."
        ),
        Question(
            id = 113,
            difficulty = 12,
            questionText = "Was ist der Unterschied zwischen `StateFlow` und `SharedFlow` in Kotlin Coroutines?",
            answer1 = "`StateFlow` hat einen initialen Wert und ist heiß, `SharedFlow` hat keinen initialen Wert und kann heiß oder kalt sein.",
            answer2 = "`StateFlow` ist kalt, `SharedFlow` ist heiß.",
            answer3 = "`StateFlow` ist nur für UI-Zustände, `SharedFlow` für Ereignisse.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`StateFlow` ist eine spezialisierte Form von `SharedFlow`."
        ),
        Question(
            id = 114,
            difficulty = 12,
            questionText = "Welches ist der Zweck des `Flow.buffer` Operators?",
            answer1 = "Er speichert alle emittierten Elemente, bevor sie gesammelt werden.",
            answer2 = "Er puffert emittierte Elemente, wenn der Collector langsamer ist als der Emitter, um Backpressure zu handhaben.",
            answer3 = "Er verzögert die Emission von Elementen.",
            answer4 = "Er wandelt einen Flow in einen StateFlow um.",
            correctAnswer = "answer2",
            phoneJokerHint = "Beeinflusst das Backpressure-Verhalten eines Flows."
        ),
        Question(
            id = 115,
            difficulty = 12,
            questionText = "Was ist der Zweck des `Flow.conflate` Operators?",
            answer1 = "Er kombiniert mehrere Flows zu einem.",
            answer2 = "Er puffert die neuesten Werte und verwirft ältere, wenn der Collector nicht schnell genug ist.",
            answer3 = "Er verzögert die Emission von Elementen.",
            answer4 = "Er führt eine Transformation auf den Elementen durch.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich, wenn nur der aktuellste Wert relevant ist und alte Werte übersprungen werden können."
        ),
        Question(
            id = 116,
            difficulty = 12,
            questionText = "Welches ist der Zweck des `Flow.debounce` Operators?",
            answer1 = "Er emittiert nur den letzten Wert innerhalb eines bestimmten Zeitfensters.",
            answer2 = "Er verzögert die Emission jedes Elements um eine feste Zeit.",
            answer3 = "Er filtert doppelte Elemente aus dem Flow.",
            answer4 = "Er kombiniert mehrere Flows.",
            correctAnswer = "answer1",
            phoneJokerHint = "Verhindert die Verarbeitung von zu vielen schnellen Ereignissen."
        ),
        Question(
            id = 117,
            difficulty = 12,
            questionText = "Was ist der Unterschied zwischen `Channel` und `Flow` in Kotlin Coroutines?",
            answer1 = "`Channel` ist ein Heiß-Stream und ein Kommunikationskanal, `Flow` ist ein Kalt-Stream für die Datenfluss-Verarbeitung.",
            answer2 = "`Channel` ist synchron, `Flow` ist asynchron.",
            answer3 = "`Channel` ist nur für UI-Updates, `Flow` für Hintergrundaufgaben.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`Channel` ist bidirektional, `Flow` unidirektional."
        ),
        Question(
            id = 118,
            difficulty = 12,
            questionText = "Welches ist der Zweck des `Flow.flatMapConcat` Operators?",
            answer1 = "Er transformiert jedes Element in einen neuen Flow und konkateniert diese Flows sequenziell.",
            answer2 = "Er transformiert jedes Element in einen neuen Flow und führt diese Flows parallel aus.",
            answer3 = "Er flacht eine Liste von Listen ab.",
            answer4 = "Er filtert Elemente aus dem Flow.",
            correctAnswer = "answer1",
            phoneJokerHint = "Stellt sicher, dass die Reihenfolge der Emissionen erhalten bleibt."
        ),
        Question(
            id = 119,
            difficulty = 12,
            questionText = "Was ist der Unterschied zwischen `Flow.flatMapConcat`, `Flow.flatMapMerge` und `Flow.flatMapLatest`?",
            answer1 = "`Concat` führt sequenziell aus, `Merge` parallel, `Latest` bricht vorherige ab.",
            answer2 = "`Concat` ist für Listen, `Merge` für Maps, `Latest` für Sets.",
            answer3 = "`Concat` ist synchron, `Merge` asynchron, `Latest` blockierend.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "Diese Operatoren bieten verschiedene Strategien für die Verarbeitung von verschachtelten Flows."
        ),
        Question(
            id = 120,
            difficulty = 12,
            questionText = "Welches ist der Zweck des `Flow.retryWhen` Operators?",
            answer1 = "Er versucht, den Flow immer wieder neu zu starten, wenn ein Fehler auftritt.",
            answer2 = "Er versucht, den Flow basierend auf einer Bedingung und einer Verzögerungsstrategie neu zu abonnieren, wenn ein Fehler auftritt.",
            answer3 = "Er fängt Exceptions ab und ignoriert sie.",
            answer4 = "Er ist nur für Netzwerkfehler gedacht.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ermöglicht das Implementieren von Wiederholungslogik mit Backoff-Strategien."
        ),

        // Stufe 13 (Sehr schwer)
        Question(
            id = 121,
            difficulty = 13,
            questionText = "Was ist der Zweck von `suspendCancellableCoroutine`?",
            answer1 = "Eine Coroutine ohne Unterbrechung auszuführen.",
            answer2 = "Eine suspend-Funktion in eine normale Funktion umzuwandeln.",
            answer3 = "Eine suspend-Funktion zu erstellen, die eine Fortsetzung manuell fortsetzt oder abbricht.",
            answer4 = "Eine Coroutine zu starten, die niemals abbricht.",
            correctAnswer = "answer3",
            phoneJokerHint = "Wird verwendet, um Callback-basierte APIs in Coroutines zu 'wrappern'."
        ),
        Question(
            id = 122,
            difficulty = 13,
            questionText = "Was ist der Zweck des `Flow.flowOn` Operators?",
            answer1 = "Er ändert den Dispatcher für die nachgeschalteten Operationen im Flow.",
            answer2 = "Er ändert den Dispatcher für die vorgelagerten (upstream) Operationen im Flow.",
            answer3 = "Er führt den Flow auf dem UI-Thread aus.",
            answer4 = "Er ist nur für Cold Flows relevant.",
            correctAnswer = "answer2",
            phoneJokerHint = "Beeinflusst, auf welchem Dispatcher die Upstream-Operatoren ausgeführt werden."
        ),
        Question(
            id = 123,
            difficulty = 13,
            questionText = "Was ist der Unterschied zwischen `CoroutineScope` und `CoroutineContext`?",
            answer1 = "`CoroutineScope` definiert den Lebenszyklus einer Coroutine, `CoroutineContext` ist eine Menge von Elementen, die das Verhalten einer Coroutine definieren.",
            answer2 = "`CoroutineScope` ist für UI-Coroutines, `CoroutineContext` für Hintergrund-Coroutines.",
            answer3 = "`CoroutineScope` ist eine Schnittstelle, `CoroutineContext` eine Klasse.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "Ein `CoroutineScope` ist eine `CoroutineContext` plus die Fähigkeit, Coroutinen zu starten und ihren Lebenszyklus zu verwalten."
        ),
        Question(
            id = 124,
            difficulty = 13,
            questionText = "Welches ist der Zweck des `Flow.zip` Operators?",
            answer1 = "Er kombiniert Elemente aus mehreren Flows, indem er sie zu einem einzigen Flow zusammenführt.",
            answer2 = "Er kombiniert Elemente aus zwei Flows paarweise zu einem neuen Flow.",
            answer3 = "Er komprimiert einen Flow.",
            answer4 = "Er filtert Elemente aus zwei Flows.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ähnlich wie ein Reißverschluss, der zwei Seiten zusammenführt."
        ),
        Question(
            id = 125,
            difficulty = 13,
            questionText = "Was ist der Zweck des `Flow.transform` Operators?",
            answer1 = "Er transformiert jedes Element im Flow.",
            answer2 = "Er ermöglicht es, beliebige Transformationen durchzuführen, einschließlich der Emission von 0, 1 oder mehreren Werten für jedes Eingabeelement.",
            answer3 = "Er filtert Elemente aus dem Flow.",
            answer4 = "Er reduziert den Flow auf einen einzigen Wert.",
            correctAnswer = "answer2",
            phoneJokerHint = "Sehr mächtig für komplexe Flow-Transformationen."
        ),
        Question(
            id = 126,
            difficulty = 13,
            questionText = "Welches ist der Zweck von `CoroutineDispatcher.Main.immediate`?",
            answer1 = "Er führt Coroutines sofort auf dem Haupt-Thread aus, ohne sie in die Event-Queue zu stellen.",
            answer2 = "Er führt Coroutines asynchron auf dem Haupt-Thread aus.",
            answer3 = "Er ist eine Alternative zu `Dispatchers.Default`.",
            answer4 = "Er ist nur für Tests gedacht.",
            correctAnswer = "answer1",
            phoneJokerHint = "Kann zu Problemen führen, wenn der Haupt-Thread bereits beschäftigt ist."
        ),
        Question(
            id = 127,
            difficulty = 13,
            questionText = "Was ist der Unterschied zwischen `suspend` und `blocking` Operationen in Coroutines?",
            answer1 = "`suspend` blockiert den Thread, `blocking` nicht.",
            answer2 = "`suspend` pausiert die Coroutine ohne den Thread zu blockieren, `blocking` blockiert den Thread.",
            answer3 = "`suspend` ist synchron, `blocking` asynchron.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer2",
            phoneJokerHint = "Der Hauptvorteil von Coroutines ist die Effizienz durch `suspend`."
        ),
        Question(
            id = 128,
            difficulty = 13,
            questionText = "Welches ist der Zweck von `kotlinx.serialization`?",
            answer1 = "Eine Bibliothek zur JSON-Verarbeitung.",
            answer2 = "Eine Bibliothek zur plattformübergreifenden Serialisierung/Deserialisierung von Objekten.",
            answer3 = "Eine Bibliothek für Datenbankoperationen.",
            answer4 = "Eine Bibliothek für Netzwerkkommunikation.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ersetzt oft GSON oder Jackson in Kotlin-Projekten."
        ),
        Question(
            id = 129,
            difficulty = 13,
            questionText = "Was ist der Zweck des `Flow.catch` Operators?",
            answer1 = "Er fängt alle Exceptions im Flow ab.",
            answer2 = "Er fängt Exceptions ab, die von Upstream-Operatoren emittiert werden, und kann sie verarbeiten oder weiterleiten.",
            answer3 = "Er wird verwendet, um einen Flow zu beenden.",
            answer4 = "Er ist nur für Netzwerkfehler gedacht.",
            correctAnswer = "answer2",
            phoneJokerHint = "Wichtig für die robuste Fehlerbehandlung in Flow-Pipelines."
        ),
        Question(
            id = 130,
            difficulty = 13,
            questionText = "Was ist der Zweck des `Flow.onStart` Operators?",
            answer1 = "Er führt eine Aktion aus, wenn der Flow erfolgreich abgeschlossen wird.",
            answer2 = "Er führt eine Aktion aus, bevor der Flow zu emittieren beginnt.",
            answer3 = "Er fängt Exceptions ab, die im Flow auftreten.",
            answer4 = "Er transformiert das erste Element des Flows.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich, um einen Ladeindikator anzuzeigen, bevor Daten geladen werden."
        ),

        // Stufe 14 (Expertenwissen)
        Question(
            id = 131,
            difficulty = 14,
            questionText = "Was ist der Zweck des `CoroutineExceptionHandler` in Kotlin Coroutines?",
            answer1 = "Er fängt alle Exceptions in einer Coroutine ab.",
            answer2 = "Er fängt Exceptions ab, die nicht von einem `Job` abgefangen werden.",
            answer3 = "Er ist ein Ersatz für `try-catch`-Blöcke.",
            answer4 = "Er wird nur für UI-Fehler verwendet.",
            correctAnswer = "answer2",
            phoneJokerHint = "Wird für Ausnahmen verwendet, die nicht von einem `Job` behandelt werden."
        ),
        Question(
            id = 132,
            difficulty = 14,
            questionText = "Welches ist der Zweck des `Flow.onCompletion` Operators?",
            answer1 = "Er wird aufgerufen, wenn der Flow erfolgreich abgeschlossen wird.",
            answer2 = "Er wird aufgerufen, wenn der Flow abgeschlossen wird, unabhängig davon, ob er erfolgreich war oder abgebrochen wurde.",
            answer3 = "Er wird aufgerufen, wenn eine Exception im Flow auftritt.",
            answer4 = "Er wird aufgerufen, bevor der Flow startet.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ermöglicht das Ausführen von Code am Ende eines Flows, z.B. zum Aufräumen."
        ),
        Question(
            id = 133,
            difficulty = 14,
            questionText = "Was ist der Unterschied zwischen `StateFlow` und `SharedFlow` in Kotlin Coroutines?",
            answer1 = "`StateFlow` hat einen initialen Wert und ist heiß, `SharedFlow` hat keinen initialen Wert und kann heiß oder kalt sein.",
            answer2 = "`StateFlow` ist kalt, `SharedFlow` ist heiß.",
            answer3 = "`StateFlow` ist nur für UI-Zustände, `SharedFlow` für Ereignisse.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`StateFlow` ist eine spezialisierte `SharedFlow`-Variante, die immer einen Wert hat."
        ),
        Question(
            id = 134,
            difficulty = 14,
            questionText = "Welches ist der Zweck des `Flow.buffer` Operators?",
            answer1 = "Er speichert alle emittierten Elemente, bevor sie gesammelt werden.",
            answer2 = "Er puffert emittierte Elemente, wenn der Collector langsamer ist als der Emitter, um Backpressure zu handhaben.",
            answer3 = "Er verzögert die Emission von Elementen.",
            answer4 = "Er wandelt einen Flow in einen StateFlow um.",
            correctAnswer = "answer2",
            phoneJokerHint = "Wird verwendet, um die Geschwindigkeit zwischen Emitter und Collector auszugleichen."
        ),
        Question(
            id = 135,
            difficulty = 14,
            questionText = "Was ist der Zweck des `Flow.conflate` Operators?",
            answer1 = "Er kombiniert mehrere Flows zu einem.",
            answer2 = "Er puffert die neuesten Werte und verwirft ältere, wenn der Collector nicht schnell genug ist.",
            answer3 = "Er verzögert die Emission von Elementen.",
            answer4 = "Er führt eine Transformation auf den Elementen durch.",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich, wenn nur der aktuellste Zustand wichtig ist und Zwischenzustände übersprungen werden können."
        ),
        Question(
            id = 136,
            difficulty = 14,
            questionText = "Welches ist der Zweck des `Flow.debounce` Operators?",
            answer1 = "Er emittiert nur den letzten Wert innerhalb eines bestimmten Zeitfensters.",
            answer2 = "Er verzögert die Emission jedes Elements um eine feste Zeit.",
            answer3 = "Er filtert doppelte Elemente aus dem Flow.",
            answer4 = "Er kombiniert mehrere Flows.",
            correctAnswer = "answer1",
            phoneJokerHint = "Verhindert die Ausführung von Aktionen bei schnellen, aufeinanderfolgenden Eingaben."
        ),
        Question(
            id = 137,
            difficulty = 14,
            questionText = "Was ist der Unterschied zwischen `Channel` und `Flow` in Kotlin Coroutines?",
            answer1 = "`Channel` ist ein Heiß-Stream und ein Kommunikationskanal, `Flow` ist ein Kalt-Stream für die Datenfluss-Verarbeitung.",
            answer2 = "`Channel` ist synchron, `Flow` ist asynchron.",
            answer3 = "`Channel` ist nur für UI-Updates, `Flow` für Hintergrundaufgaben.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`Channel` ist eher für die Kommunikation zwischen Coroutinen gedacht, `Flow` für die Datenemission."
        ),
        Question(
            id = 138,
            difficulty = 14,
            questionText = "Welches ist der Zweck des `Flow.flatMapConcat` Operators?",
            answer1 = "Er transformiert jedes Element in einen neuen Flow und konkateniert diese Flows sequenziell.",
            answer2 = "Er transformiert jedes Element in einen neuen Flow und führt diese Flows parallel aus.",
            answer3 = "Er flacht eine Liste von Listen ab.",
            answer4 = "Er filtert Elemente aus dem Flow.",
            correctAnswer = "answer1",
            phoneJokerHint = "Stellt sicher, dass die Reihenfolge der inneren Flows erhalten bleibt."
        ),
        Question(
            id = 139,
            difficulty = 14,
            questionText = "Was ist der Unterschied zwischen `Flow.flatMapConcat`, `Flow.flatMapMerge` und `Flow.flatMapLatest`?",
            answer1 = "`Concat` führt sequenziell aus, `Merge` parallel, `Latest` bricht vorherige ab.",
            answer2 = "`Concat` ist für Listen, `Merge` für Maps, `Latest` für Sets.",
            answer3 = "`Concat` ist synchron, `Merge` asynchron, `Latest` blockierend.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "Diese Operatoren bieten verschiedene Strategien für die Verarbeitung von verschachtelten Flows."
        ),
        Question(
            id = 140,
            difficulty = 14,
            questionText = "Welches ist der Zweck des `Flow.retryWhen` Operators?",
            answer1 = "Er versucht, den Flow immer wieder neu zu starten, wenn ein Fehler auftritt.",
            answer2 = "Er versucht, den Flow basierend auf einer Bedingung und einer Verzögerungsstrategie neu zu abonnieren, wenn ein Fehler auftritt.",
            answer3 = "Er fängt Exceptions ab und ignoriert sie.",
            answer4 = "Er ist nur für Netzwerkfehler gedacht.",
            correctAnswer = "answer2",
            phoneJokerHint = "Ermöglicht das Implementieren von Wiederholungslogik mit Backoff-Strategien."
        ),

        // Stufe 15 (Millionenfrage)
        Question(
            id = 141,
            difficulty = 15,
            questionText = "Was ist der Zweck von `Kotlin Symbol Processing (KSP)` und wie unterscheidet es sich von `kapt`?",
            answer1 = "`KSP` ist ein neuerer, schnellerer Prozessor für Kotlin-Code, der direkt auf der Kotlin-Compiler-API basiert, während `kapt` den Java Annotation Processor verwendet.",
            answer2 = "`KSP` ist für Android, `kapt` für JVM-Desktop-Anwendungen.",
            answer3 = "`KSP` ist ein Test-Framework, `kapt` ein Build-Tool.",
            answer4 = "Es gibt keinen Unterschied, sie sind austauschbar.",
            correctAnswer = "answer1",
            phoneJokerHint = "`KSP` ist die empfohlene Lösung für Kotlin-Annotation-Processing."
        ),
        Question(
            id = 142,
            difficulty = 15,
            questionText = "Welches ist der Zweck des `Flow.combine` Operators im Vergleich zu `Flow.zip`?",
            answer1 = "`combine` emittiert einen neuen Wert, sobald einer der Upstream-Flows einen neuen Wert emittiert, während `zip` auf ein Paar von Werten von allen Upstream-Flows wartet.",
            answer2 = "`combine` ist für zwei Flows, `zip` für mehr als zwei Flows.",
            answer3 = "`combine` ist synchron, `zip` asynchron.",
            answer4 = "Es gibt keinen Unterschied.",
            correctAnswer = "answer1",
            phoneJokerHint = "`combine` reagiert auf jede Änderung in einem der kombinierten Flows."
        ),
        Question(
            id = 143,
            difficulty = 15,
            questionText = "Was ist der Zweck des `CoroutineDispatcher.Unconfined`?",
            answer1 = "Er führt Coroutines sofort auf dem Haupt-Thread aus, ohne sie in die Event-Queue zu stellen.",
            answer2 = "Er führt Coroutines sofort im aktuellen Thread aus, bis zum ersten Suspend-Punkt, und setzt sie dann im Thread fort, der die Suspend-Funktion wieder aufnimmt.",
            answer3 = "Er ist ein Pool von Threads für Hintergrundaufgaben.",
            answer4 = "Er ist nur für Tests gedacht.",
            correctAnswer = "answer2",
            phoneJokerHint = "Vorsicht bei der Verwendung, da er schwer vorhersagbares Threading-Verhalten haben kann."
        ),
        Question(
            id = 144,
            difficulty = 15,
            questionText = "Was ist der Unterschied zwischen `Flow.stateIn` und `Flow.shareIn`?",
            answer1 = "`stateIn` erzeugt einen `StateFlow` mit einem initialen Wert, `shareIn` erzeugt einen `SharedFlow` ohne initialen Wert.",
            answer2 = "`stateIn` ist für UI-Zustände, `shareIn` für Ereignisse.",
            answer3 = "`stateIn` ist kalt, `shareIn` ist heiß.",
            answer4 = "Beide sind gleich, nur andere Namen.",
            correctAnswer = "answer1",
            phoneJokerHint = "`stateIn` ist eine spezialisierte `shareIn`-Variante für Zustände."
        ),
        Question(
            id = 145,
            difficulty = 15,
            questionText = "Welches ist der Zweck von `Kotlin Multiplatform Mobile (KMM)`?",
            answer1 = "Es ermöglicht die gemeinsame Nutzung von UI-Code zwischen Android und iOS.",
            answer2 = "Es ermöglicht die gemeinsame Nutzung von Geschäftslogik und Daten zwischen Android und iOS.",
            answer3 = "Es ist ein Framework zum Erstellen von Web-Anwendungen mit Kotlin.",
            answer4 = "Es ist eine Alternative zu React Native.",
            correctAnswer = "answer2",
            phoneJokerHint = "KMM konzentriert sich auf die gemeinsame Nutzung der Logik, nicht der UI."
        ),
        Question(
            id = 146,
            difficulty = 15,
            questionText = "Was ist der Zweck des `Flow.transformLatest` Operators?",
            answer1 = "Er transformiert die neuesten Werte, bricht aber vorherige Transformationen ab, wenn ein neuer Wert emittiert wird.",
            answer2 = "Er transformiert alle Werte sequenziell.",
            answer3 = "Er transformiert die Werte parallel.",
            answer4 = "Er filtert die neuesten Werte.",
            correctAnswer = "answer1",
            phoneJokerHint = "Nützlich, wenn nur das Ergebnis der letzten Anfrage relevant ist (z.B. bei Suchanfragen)."
        ),
        Question(
            id = 147,
            difficulty = 15,
            questionText = "Wie kann man eine `Flow` in Kotlin Coroutines testen, die `delay` oder andere zeitbasierte Operationen enthält?",
            answer1 = "Mit `runBlockingTest` (veraltet) oder `runTest` und `TestCoroutineScheduler`.",
            answer2 = "Mit normalen Unit-Tests.",
            answer3 = "Nur mit Instrumentierungstests.",
            answer4 = "Man kann zeitbasierte Flows nicht testen.",
            correctAnswer = "answer1",
            phoneJokerHint = "Das `kotlinx-coroutines-test`-Modul bietet hierfür die Tools."
        ),
        Question(
            id = 148,
            difficulty = 15,
            questionText = "Was ist der Zweck von `Kotlinx.datetime`?",
            answer1 = "Eine Bibliothek für Netzwerkkommunikation.",
            answer2 = "Eine plattformübergreifende Bibliothek für Datums- und Zeitoperationen.",
            answer3 = "Eine Bibliothek zur Dateiverwaltung.",
            answer4 = "Eine Bibliothek für mathematische Berechnungen.",
            correctAnswer = "answer2",
            phoneJokerHint = "Bietet eine moderne API für Datum und Zeit, die JVM-unabhängig ist."
        ),
        Question(
            id = 149,
            difficulty = 15,
            questionText = "Welches ist der Zweck des `Flow.onEach { ... }.launchIn(scope)` Musters?",
            answer1 = "Es startet eine Coroutine, die den Flow sammelt und die Aktionen für jedes Element ausführt, ohne den Haupt-Thread zu blockieren.",
            answer2 = "Es startet einen neuen Flow für jedes Element.",
            answer3 = "Es ist eine Alternative zu `flow.collect()`.",
            answer4 = "Es wird verwendet, um einen Flow zu beenden.",
            correctAnswer = "answer1",
            phoneJokerHint = "Eine gängige Methode, um Side-Effects in Flows zu handhaben und den Collector an einen Scope zu binden."
        ),
        Question(
            id = 150,
            difficulty = 15,
            questionText = "Was ist der Zweck des `ExperimentalCoroutinesApi` Annotations?",
            answer1 = "Es markiert APIs, die noch in der Entwicklung sind und sich ändern können.",
            answer2 = "Es markiert APIs, die nur für experimentelle Projekte verwendet werden sollten.",
            answer3 = "Es markiert APIs, die besonders performant sind.",
            answer4 = "Es markiert APIs, die nur für Android-Entwicklung gedacht sind.",
            correctAnswer = "answer1",
            phoneJokerHint = "Es signalisiert, dass die API möglicherweise nicht stabil ist und sich ändern kann."
        )
    )
}