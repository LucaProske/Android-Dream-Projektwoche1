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
            isGameOver = false,
            gameTyp = ""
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
        // Stufe 1 (Sehr einfach)
        Question(
            id = 1,
            difficulty = 1,
            questionText = "Welches Schlüsselwort deklariert eine unveränderliche Variable?",
            answer1 = "var",
            answer2 = "val",
            answer3 = "const",
            answer4 = "let",
            correctAnswer = "answer2",
            phoneJokerHint = "Denke an 'value' oder 'final'."
        ),
        Question(
            id = 2,
            difficulty = 1,
            questionText = "Wie wird eine Funktion definiert?",
            answer1 = "function",
            answer2 = "func",
            answer3 = "fun",
            answer4 = "def",
            correctAnswer = "answer3",
            phoneJokerHint = "Es ist eine Kurzform von 'function'."
        ),
        Question(
            id = 3,
            difficulty = 1,
            questionText = "Welcher Operator wird für String-Verkettung verwendet?",
            answer1 = "+",
            answer2 = ".",
            answer3 = "-",
            answer4 = "*",
            correctAnswer = "answer1",
            phoneJokerHint = "Ganz klassisch wie in vielen Sprachen."
        ),
        Question(
            id = 4,
            difficulty = 1,
            questionText = "Standard-Datentyp für ganze Zahlen?",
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
            questionText = "Wie kommentiert man eine einzelne Zeile?",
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
            questionText = "Schlüsselwort zum Definieren einer Klasse?",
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
            questionText = "Boolean-Wert für 'wahr'?",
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
            questionText = "Ergebnis von `5 + 3 * 2`?",
            answer1 = "16",
            answer2 = "11",
            answer3 = "13",
            answer4 = "10",
            correctAnswer = "answer2",
            phoneJokerHint = "Punkt vor Strich: 3*2=6, dann 5+6=11."
        ),
        Question(
            id = 9,
            difficulty = 1,
            questionText = "Schlüsselwort für nullable Variable?",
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
            questionText = "Standard-Einstiegsfunktion?",
            answer1 = "public static void main",
            answer2 = "fun main()",
            answer3 = "void main()",
            answer4 = "int main()",
            correctAnswer = "answer2",
            phoneJokerHint = "Kurz und prägnant."
        ),

        // Stufe 2 (Einfach)
        Question(
            id = 11,
            difficulty = 2,
            questionText = "Welches Schlüsselwort deklariert eine veränderliche Variable?",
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
            questionText = "Zweck von `println()`?",
            answer1 = "Datei lesen",
            answer2 = "Zeile ausgeben",
            answer3 = "Variable deklarieren",
            answer4 = "Schleife starten",
            correctAnswer = "answer2",
            phoneJokerHint = "Es ist für die Konsolenausgabe."
        ),
        Question(
            id = 13,
            difficulty = 2,
            questionText = "Korrekter Weg, leere String-Liste zu erstellen?",
            answer1 = "List<String>()",
            answer2 = "listOf<String>()",
            answer3 = "emptyList<String>()",
            answer4 = "ArrayList<String>()",
            correctAnswer = "answer3",
            phoneJokerHint = "Spezifisch für leere, unveränderliche Liste."
        ),
        Question(
            id = 14,
            difficulty = 2,
            questionText = "Schlüsselwort für bedingte Codeausführung?",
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
            questionText = "Schleife über Zahlen 1 bis 5?",
            answer1 = "for (i in 1..5)",
            answer2 = "for (i from 1 to 5)",
            answer3 = "for (i in 1..5 step 1)",
            answer4 = "for (i in 1 until 6)",
            correctAnswer = "answer1",
            phoneJokerHint = "Der 'range' Operator ist wichtig."
        ),
        Question(
            id = 16,
            difficulty = 2,
            questionText = "Zweck des Elvis-Operators (`?:`)?",
            answer1 = "Werte addieren",
            answer2 = "Null-Werte behandeln",
            answer3 = "Werte vergleichen",
            answer4 = "Schleife beenden",
            correctAnswer = "answer2",
            phoneJokerHint = "Er bietet einen Fallback-Wert."
        ),
        Question(
            id = 17,
            difficulty = 2,
            questionText = "Schlüsselwort zum Erben einer Klasse?",
            answer1 = "inherits",
            answer2 = "extends",
            answer3 = ":",
            answer4 = "implements",
            correctAnswer = "answer3",
            phoneJokerHint = "Ein einzelnes Zeichen."
        ),
        Question(
            id = 18,
            difficulty = 2,
            questionText = "Standard-Zugriffsmodifikator?",
            answer1 = "public",
            answer2 = "private",
            answer3 = "protected",
            answer4 = "internal",
            correctAnswer = "answer1",
            phoneJokerHint = "Standardmäßig ist alles öffentlich."
        ),
        Question(
            id = 19,
            difficulty = 2,
            questionText = "Funktion ohne Rückgabewert schreiben?",
            answer1 = "fun ...(): Unit",
            answer2 = "fun ...(): Void",
            answer3 = "fun ...()",
            answer4 = "Alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Kotlin verwendet `Unit` implizit."
        ),
        Question(
            id = 20,
            difficulty = 2,
            questionText = "Element aus `MutableList` entfernen?",
            answer1 = "delete",
            answer2 = "remove",
            answer3 = "erase",
            answer4 = "drop",
            correctAnswer = "answer2",
            phoneJokerHint = "Methode wie in vielen Sprachen."
        ),

        // Stufe 3 (Immer noch einfach)
        Question(
            id = 21,
            difficulty = 3,
            questionText = "Was ist eine Data Class?",
            answer1 = "Daten, generierte Methoden",
            answer2 = "Nur Methoden",
            answer3 = "Nur Datenbank",
            answer4 = "Keine Instanzen",
            correctAnswer = "answer1",
            phoneJokerHint = "Ideal für POJOs."
        ),
        Question(
            id = 22,
            difficulty = 3,
            questionText = "Schlüsselwort für read-only Eigenschaft?",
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
            questionText = "Zweck des `when`-Ausdrucks?",
            answer1 = "Schleife",
            answer2 = "Bedingung prüfen",
            answer3 = "Funktion definieren",
            answer4 = "Klasse erweitern",
            correctAnswer = "answer2",
            phoneJokerHint = "Verbesserter Switch."
        ),
        Question(
            id = 24,
            difficulty = 3,
            questionText = "Sicher auf `nullable` String-Länge zugreifen?",
            answer1 = "myString.length",
            answer2 = "myString!!.length",
            answer3 = "myString?.length",
            answer4 = "myString.length()",
            correctAnswer = "answer3",
            phoneJokerHint = "Safe Call Operator schützt."
        ),
        Question(
            id = 25,
            difficulty = 3,
            questionText = "Korrekte Erweiterungsfunktion für `String` zum Umkehren?",
            answer1 = "fun String.reverse()",
            answer2 = "extension String.reverse()",
            answer3 = "fun reverse(String)",
            answer4 = "String.fun reverse()",
            correctAnswer = "answer1",
            phoneJokerHint = "Typ vor Funktionsnamen."
        ),
        Question(
            id = 26,
            difficulty = 3,
            questionText = "Unterschied zwischen `==` und `===`?",
            answer1 = "== Ref, === Werte",
            answer2 = "== Werte, === Ref",
            answer3 = "Beide Werte",
            answer4 = "Beide Referenzen",
            correctAnswer = "answer2",
            phoneJokerHint = "Dreifacher Gleichheitsoperator für Referenzgleichheit."
        ),
        Question(
            id = 27,
            difficulty = 3,
            questionText = "Schlüsselwort für abstrakte Klasse?",
            answer1 = "abstract class",
            answer2 = "interface class",
            answer3 = "open class",
            answer4 = "sealed class",
            correctAnswer = "answer1",
            phoneJokerHint = "Wie in Java."
        ),
        Question(
            id = 28,
            difficulty = 3,
            questionText = "Zweck des `lateinit`-Modifikators?",
            answer1 = "Variable später initialisieren",
            answer2 = "Nie initialisiert",
            answer3 = "Konstante definieren",
            answer4 = "Statische Variable",
            correctAnswer = "answer1",
            phoneJokerHint = "Nützlich für DI oder Android-Lifecycle."
        ),
        Question(
            id = 29,
            difficulty = 3,
            questionText = "Wie wird eine `for`-Schleife über eine Liste iteriert?",
            answer1 = "for (item in myList)",
            answer2 = "for (item of myList)",
            answer3 = "foreach (item in myList)",
            answer4 = "for (myList.each item)",
            correctAnswer = "answer1",
            phoneJokerHint = "Der 'in'-Operator ist entscheidend."
        ),
        Question(
            id = 30,
            difficulty = 3,
            questionText = "Schlüsselwort zum Markieren einer Funktion als `inline`?",
            answer1 = "inline fun",
            answer2 = "inlined fun",
            answer3 = "fast fun",
            answer4 = "optimized fun",
            correctAnswer = "answer1",
            phoneJokerHint = "Reduziert Lambda-Overhead."
        ),

        // Stufe 4 (Mittelleicht)
        Question(
            id = 31,
            difficulty = 4,
            questionText = "Zweck des `object`-Schlüsselworts?",
            answer1 = "Neue Instanz",
            answer2 = "Singleton / Anonymes Objekt",
            answer3 = "Schnittstelle implementieren",
            answer4 = "Abstrakte Klasse",
            correctAnswer = "answer2",
            phoneJokerHint = "Kotlin-Art, Singletons zu erstellen."
        ),
        Question(
            id = 32,
            difficulty = 4,
            questionText = "Korrekte Deklaration einer `companion object`?",
            answer1 = "companion object",
            answer2 = "static object",
            answer3 = "object companion",
            answer4 = "class companion",
            correctAnswer = "answer1",
            phoneJokerHint = "Wie statische Mitglieder in Java."
        ),
        Question(
            id = 33,
            difficulty = 4,
            questionText = "Hauptvorteil von Kotlin Coroutines?",
            answer1 = "Code synchron",
            answer2 = "Nicht-blockierend, asynchron",
            answer3 = "Ersetzen Threads",
            answer4 = "Nur UI",
            correctAnswer = "answer2",
            phoneJokerHint = "Vereinfachen asynchronen Code."
        ),
        Question(
            id = 34,
            difficulty = 4,
            questionText = "Schlüsselwort für `suspend` Funktion?",
            answer1 = "async",
            answer2 = "await",
            answer3 = "suspend",
            answer4 = "coroutine",
            correctAnswer = "answer3",
            phoneJokerHint = "Zeigt an, dass die Funktion pausiert werden kann."
        ),
        Question(
            id = 35,
            difficulty = 4,
            questionText = "Was ist eine `sealed class`?",
            answer1 = "Nicht vererbbar",
            answer2 = "Unterklassen in Datei, Hierarchie",
            answer3 = "Nur eine Instanz",
            answer4 = "Nur abstrakte Methoden",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für State-Management."
        ),
        Question(
            id = 36,
            difficulty = 4,
            questionText = "Korrekter Weg, Liste nach Bedingung zu filtern?",
            answer1 = "map",
            answer2 = "forEach",
            answer3 = "filter",
            answer4 = "reduce",
            correctAnswer = "answer3",
            phoneJokerHint = "Funktionsname ist selbsterklärend."
        ),
        Question(
            id = 37,
            difficulty = 4,
            questionText = "Zweck des `by`-Delegationsmusters?",
            answer1 = "Klasse vererben",
            answer2 = "Schnittstelle delegieren",
            answer3 = "Funktion delegieren",
            answer4 = "Variable initialisieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Alternative zur Vererbung für Schnittstellen."
        ),
        Question(
            id = 38,
            difficulty = 4,
            questionText = "Sicher auf `Nullable` Variable zugreifen?",
            answer1 = "if (myVar != null)",
            answer2 = "myVar?.let",
            answer3 = "myVar?.run",
            answer4 = "Alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Kotlin bietet mehrere Wege."
        ),
        Question(
            id = 39,
            difficulty = 4,
            questionText = "Was ist eine `Extension Function`?",
            answer1 = "Neue Funktionalität hinzufügen",
            answer2 = "Nur in Funktion",
            answer3 = "Eigenschaften erweitern",
            answer4 = "Nur abstrakte Klassen",
            correctAnswer = "answer1",
            phoneJokerHint = "Sehr nützlich für sauberen Code."
        ),
        Question(
            id = 40,
            difficulty = 4,
            questionText = "Korrekter Weg, eine `List` zu sortieren?",
            answer1 = "sort()",
            answer2 = "sorted()",
            answer3 = "order()",
            answer4 = "arranged()",
            correctAnswer = "answer2",
            phoneJokerHint = "`sorted()` gibt neue Liste zurück."
        ),

        // Stufe 5 (Mittel)
        Question(
            id = 41,
            difficulty = 5,
            questionText = "Unterschied zwischen `val` und `const val`?",
            answer1 = "Laufzeit vs. Kompilierzeit",
            answer2 = "Veränderlich vs. unveränderlich",
            answer3 = "Primitive vs. Objekte",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`const val` nur Top-Level/Object/Companion."
        ),
        Question(
            id = 42,
            difficulty = 5,
            questionText = "Zweck des `apply` Scope Functions?",
            answer1 = "Block, Ergebnis",
            answer2 = "Block, Objekt zurück",
            answer3 = "Block, Unit zurück",
            answer4 = "Block, wenn nicht null",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Objektkonfiguration."
        ),
        Question(
            id = 43,
            difficulty = 5,
            questionText = "Was ist eine `infix` Funktion?",
            answer1 = "Zwischen Operanden",
            answer2 = "Nur in Funktion",
            answer3 = "Lambda-Argument",
            answer4 = "Nur numerische Ops",
            correctAnswer = "answer1",
            phoneJokerHint = "Verbessert Lesbarkeit."
        ),
        Question(
            id = 44,
            difficulty = 5,
            questionText = "Zweck des `with` Scope Functions?",
            answer1 = "Block, Objekt zurück",
            answer2 = "Block, Ergebnis zurück",
            answer3 = "Block, wenn nicht null",
            answer4 = "Block, Unit zurück",
            correctAnswer = "answer2",
            phoneJokerHint = "Gibt Ergebnis des Blocks zurück."
        ),
        Question(
            id = 45,
            difficulty = 5,
            questionText = "Unterschied zwischen `List` und `MutableList`?",
            answer1 = "Hinzufügen/Entfernen",
            answer2 = "Unveränderlich vs. veränderlich",
            answer3 = "Primitive vs. Objekte",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer2",
            phoneJokerHint = "Der Name 'Mutable' gibt den Hinweis."
        ),
        Question(
            id = 46,
            difficulty = 5,
            questionText = "Schlüsselwort für `tailrec` Funktion?",
            answer1 = "recursive",
            answer2 = "tailrec",
            answer3 = "optimized",
            answer4 = "loop",
            correctAnswer = "answer2",
            phoneJokerHint = "Vermeidet StackOverflowErrors."
        ),
        Question(
            id = 47,
            difficulty = 5,
            questionText = "Was ist ein `Delegated Property`?",
            answer1 = "Getter/Setter delegiert",
            answer2 = "Nur gelesen",
            answer3 = "Kompilierzeit initialisiert",
            answer4 = "Nur Data Classes",
            correctAnswer = "answer1",
            phoneJokerHint = "Bekannte Beispiele: `lazy`, `observable`."
        ),
        Question(
            id = 48,
            difficulty = 5,
            questionText = "Korrekte Deklaration einer `lazy` initialisierten Eigenschaft?",
            answer1 = "`val ... by lazy`",
            answer2 = "`lazy val ...`",
            answer3 = "`val ... = lazy`",
            answer4 = "`lazy { val ... }`",
            correctAnswer = "answer1",
            phoneJokerHint = "Das `by`-Schlüsselwort ist entscheidend."
        ),
        Question(
            id = 49,
            difficulty = 5,
            questionText = "Was ist ein `Sealed Interface`?",
            answer1 = "Nicht implementierbar",
            answer2 = "Implementierungen in Einheit",
            answer3 = "Nur eine Methode",
            answer4 = "Nur Data Classes",
            correctAnswer = "answer2",
            phoneJokerHint = "Eingeschränkte Hierarchie für Interfaces."
        ),
        Question(
            id = 50,
            difficulty = 5,
            questionText = "Zweck des `also` Scope Functions?",
            answer1 = "Block, Ergebnis",
            answer2 = "Block, Objekt zurück (`it`)",
            answer3 = "Block, Unit zurück",
            answer4 = "Block, wenn nicht null",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Side-Effects."
        ),

        // Stufe 6 (Mittel)
        Question(
            id = 51,
            difficulty = 6,
            questionText = "Hauptunterschied zwischen `launch` und `async`?",
            answer1 = "`launch` Wert, `async` nicht",
            answer2 = "`launch` blockierend, `async` nicht",
            answer3 = "`launch` Job, `async` Deferred",
            answer4 = "UI vs. Netzwerk",
            correctAnswer = "answer3",
            phoneJokerHint = "`Deferred` liefert ein Ergebnis."
        ),
        Question(
            id = 52,
            difficulty = 6,
            questionText = "Wie wird ein `Flow` gesammelt (consumed)?",
            answer1 = "`flow.collect()`",
            answer2 = "`flow.subscribe()`",
            answer3 = "`flow.listen()`",
            answer4 = "`flow.observe()`",
            correctAnswer = "answer1",
            phoneJokerHint = "Operator, der Emissionen empfängt."
        ),
        Question(
            id = 53,
            difficulty = 6,
            questionText = "Zweck von `infix` Funktionen?",
            answer1 = "Ohne Punktnotation",
            answer2 = "Nur Mathematik",
            answer3 = "Ersetzen Erweiterungen",
            answer4 = "Nur private Funktionen",
            correctAnswer = "answer1",
            phoneJokerHint = "Denke an `to` bei Maps."
        ),
        Question(
            id = 54,
            difficulty = 6,
            questionText = "Korrekter Weg, `MutableMap` zu erstellen?",
            answer1 = "`Map<String, Int>()`",
            answer2 = "`mutableMapOf<String, Int>()`",
            answer3 = "`HashMap<String, Int>()`",
            answer4 = "B und C",
            correctAnswer = "answer4",
            phoneJokerHint = "`mutableMapOf` ist Kotlin-spezifisch."
        ),
        Question(
            id = 55,
            difficulty = 6,
            questionText = "Zweck des `run` Scope Functions?",
            answer1 = "Block, Objekt zurück",
            answer2 = "Block, Ergebnis zurück (`this`)",
            answer3 = "Block, wenn nicht null",
            answer4 = "Immer Unit zurück",
            correctAnswer = "answer2",
            phoneJokerHint = "Flexibler als `apply`/`also`."
        ),
        Question(
            id = 56,
            difficulty = 6,
            questionText = "Korrekter Weg, `data class` kopieren und Eigenschaften ändern?",
            answer1 = "`copy(...)`",
            answer2 = "`clone(...)`",
            answer3 = "`duplicate(...)`",
            answer4 = "`rebuild(...)`",
            correctAnswer = "answer1",
            phoneJokerHint = "Data Classes generieren dies automatisch."
        ),
        Question(
            id = 57,
            difficulty = 6,
            questionText = "Zweck von `inline classes` (Value Classes)?",
            answer1 = "Methoden zu Primitiven",
            answer2 = "Wert kapseln, kein Overhead",
            answer3 = "Alternative zu Enums",
            answer4 = "Nur Performance",
            correctAnswer = "answer2",
            phoneJokerHint = "Typsicherheit ohne Performance-Einbußen."
        ),
        Question(
            id = 58,
            difficulty = 6,
            questionText = "Schlüsselwort für nullable, später initialisierte Eigenschaft?",
            answer1 = "nullable",
            answer2 = "lateinit",
            answer3 = "optional",
            answer4 = "var?",
            correctAnswer = "answer2",
            phoneJokerHint = "Sparsamer Gebrauch empfohlen."
        ),
        Question(
            id = 59,
            difficulty = 6,
            questionText = "Zweck des `takeIf` und `takeUnless` Scope Functions?",
            answer1 = "Block, Ergebnis",
            answer2 = "Objekt zurück, wenn Bedingung",
            answer3 = "Nur Fehlerbehandlung",
            answer4 = "Veraltet",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für bedingte Operationen."
        ),
        Question(
            id = 60,
            difficulty = 6,
            questionText = "Korrekte Funktion mit Lambda-Parameter?",
            answer1 = "`fun ...(() -> Unit)`",
            answer2 = "`fun ...(Lambda)`",
            answer3 = "`fun ...(Function)`",
            answer4 = "`fun ...({ -> Unit })`",
            correctAnswer = "answer1",
            phoneJokerHint = "Klammern für Parameter, `Unit` für Rückgabetyp."
        ),

        // Stufe 7 (Mittelschwer)
        Question(
            id = 61,
            difficulty = 7,
            questionText = "Unterschied zwischen `by lazy` und `lateinit`?",
            answer1 = "`lazy` für `val`/`var`, `lateinit` nur `var`",
            answer2 = "`lazy` erster Zugriff, `lateinit` manuell",
            answer3 = "`lazy` nullable, `lateinit` nicht-nullable",
            answer4 = "Alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Beide verzögerte Initialisierung, aber Unterschiede."
        ),
        Question(
            id = 62,
            difficulty = 7,
            questionText = "Zweck des `Flow` vs. `LiveData`?",
            answer1 = "`Flow` synchron, `LiveData` asynchron",
            answer2 = "`Flow` kalt, `LiveData` heiß",
            answer3 = "UI vs. Daten",
            answer4 = "Android vs. plattformübergreifend",
            correctAnswer = "answer2",
            phoneJokerHint = "Kalt-Stream startet nur bei Sammlung."
        ),
        Question(
            id = 63,
            difficulty = 7,
            questionText = "Zweck der `reified` Typ-Parameter?",
            answer1 = "Typinfos zur Laufzeit",
            answer2 = "Nur Java-Generics",
            answer3 = "Instanzen generischer Typen",
            answer4 = "Nur `inline` Funktionen",
            correctAnswer = "answer1",
            phoneJokerHint = "Nützlich für `isA<T>()`."
        ),
        Question(
            id = 64,
            difficulty = 7,
            questionText = "Korrekte Markierung einer `data class` als `Serializable` für Activities?",
            answer1 = "`Serializable`",
            answer2 = "`Parcelable`",
            answer3 = "`Bundle`",
            answer4 = "`Intent`",
            correctAnswer = "answer2",
            phoneJokerHint = "`Parcelable` ist performanter."
        ),
        Question(
            id = 65,
            difficulty = 7,
            questionText = "Unterschied zwischen `map` und `flatMap` bei Collections?",
            answer1 = "`map` transformiert, `flatMap` transformiert/flacht",
            answer2 = "Listen vs. Maps",
            answer3 = "Neue Liste vs. Original",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`flatMap` bei Transformation, die Sammlung zurückgibt."
        ),
        Question(
            id = 66,
            difficulty = 7,
            questionText = "Zweck des `runBlocking` Coroutine Builders?",
            answer1 = "Nicht-blockierend",
            answer2 = "Blockiert Thread bis Abschluss",
            answer3 = "Nur UI-Threads",
            answer4 = "Alternative zu `launch`",
            correctAnswer = "answer2",
            phoneJokerHint = "Hauptsächlich für Tests."
        ),
        Question(
            id = 67,
            difficulty = 7,
            questionText = "Zweck von `object expressions`?",
            answer1 = "Anonyme Klasse erstellen",
            answer2 = "Singleton definieren",
            answer3 = "Statische Methode",
            answer4 = "Konstante deklarieren",
            correctAnswer = "answer1",
            phoneJokerHint = "Ähnlich anonyme innere Klassen in Java."
        ),
        Question(
            id = 68,
            difficulty = 7,
            questionText = "Korrekter Weg, `when`-Anweisung als Ausdruck zu verwenden?",
            answer1 = "`val result = when (...)`",
            answer2 = "`when (...)` (immer Ausdruck)",
            answer3 = "`val result = when (...) ->`",
            answer4 = "`when (...) returns`",
            correctAnswer = "answer1",
            phoneJokerHint = "Muss alle Fälle abdecken."
        ),
        Question(
            id = 69,
            difficulty = 7,
            questionText = "Zweck des `by viewModels()` Delegaten in Android?",
            answer1 = "Neue ViewModel-Instanz",
            answer2 = "ViewModel lifecycle-gebunden",
            answer3 = "Alternative zu `findViewById()`",
            answer4 = "Datenbank initialisieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Teil der Android Architecture Components."
        ),
        Question(
            id = 70,
            difficulty = 7,
            questionText = "Zweck von `typealias`?",
            answer1 = "Neuen Typ erstellen",
            answer2 = "Alternativen Namen geben",
            answer3 = "Klasse umbenennen",
            answer4 = "Schnittstelle definieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Verbessert Lesbarkeit komplexer Typen."
        ),

        // Stufe 8 (Schwer)
        Question(
            id = 71,
            difficulty = 8,
            questionText = "Unterschied zwischen `StateFlow` und `SharedFlow`?",
            answer1 = "`StateFlow` initial/heiß, `SharedFlow` kein initial/heiß/kalt",
            answer2 = "`StateFlow` kalt, `SharedFlow` heiß",
            answer3 = "UI-Zustände vs. Ereignisse",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`StateFlow` ist spezialisierte `SharedFlow`."
        ),
        Question(
            id = 72,
            difficulty = 8,
            questionText = "Zweck des `Flow.onEach` Operators?",
            answer1 = "Elemente transformieren",
            answer2 = "Aktion pro Element",
            answer3 = "Elemente filtern",
            answer4 = "Elemente sammeln",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Side-Effects."
        ),
        Question(
            id = 73,
            difficulty = 8,
            questionText = "Zweck des `expect`/`actual` Mechanismus in KMP?",
            answer1 = "Plattformspezifischen Code teilen",
            answer2 = "Test-Framework",
            answer3 = "Abhängigkeiten verwalten",
            answer4 = "Alternative zu Coroutines",
            correctAnswer = "answer1",
            phoneJokerHint = "Löst plattformspezifische Implementierungen."
        ),
        Question(
            id = 74,
            difficulty = 8,
            questionText = "Korrekter Weg, `suspend` Funktion in nicht-Coroutine-Kontext aufzurufen?",
            answer1 = "Direkt aufrufen",
            answer2 = "Innerhalb `runBlocking` / Builder",
            answer3 = "Innerhalb `main`",
            answer4 = "Nicht möglich",
            correctAnswer = "answer2",
            phoneJokerHint = "Nur von anderen `suspend`-Funktionen oder Buildern."
        ),
        Question(
            id = 75,
            difficulty = 8,
            questionText = "Was ist ein `Contract` und wofür?",
            answer1 = "API-Verträge",
            answer2 = "Funktionsverhalten für Compiler",
            answer3 = "Datenbanktransaktionen",
            answer4 = "Unit-Test-Framework",
            correctAnswer = "answer2",
            phoneJokerHint = "Hilft Compiler, Code zu verstehen."
        ),
        Question(
            id = 76,
            difficulty = 8,
            questionText = "Zweck des `crossinline` Modifikators für Lambda-Parameter?",
            answer1 = "Erlaubt nicht-lokale Returns",
            answer2 = "Verbietet nicht-lokale Returns",
            answer3 = "Lambda zu Coroutine",
            answer4 = "Zwingt Lambda inline",
            correctAnswer = "answer2",
            phoneJokerHint = "Verhindert unerwartetes Verhalten."
        ),
        Question(
            id = 77,
            difficulty = 8,
            questionText = "Unterschied zwischen `inline` und `noinline` für Lambda-Parameter?",
            answer1 = "`inline` Coroutine, `noinline` nicht",
            answer2 = "`inline` inlined, `noinline` verhindert",
            answer3 = "`inline` erlaubt Returns, `noinline` nicht",
            answer4 = "Alle",
            correctAnswer = "answer2",
            phoneJokerHint = "Steuert Kompilierverhalten von Lambdas."
        ),
        Question(
            id = 78,
            difficulty = 8,
            questionText = "Zweck von `type-safe builders`?",
            answer1 = "DSLs erstellen",
            answer2 = "Nur UI-Komponenten",
            answer3 = "Ersetzen XML-Layouts",
            answer4 = "Code-Generierung",
            correctAnswer = "answer1",
            phoneJokerHint = "Jetpack Compose verwendet dies."
        ),
        Question(
            id = 79,
            difficulty = 8,
            questionText = "Korrekter Weg, `Flow` in Intervall zu erstellen?",
            answer1 = "`flow { ... delay }`",
            answer2 = "`flowOf(interval)`",
            answer3 = "`tickerFlow()`",
            answer4 = "`intervalFlow()`",
            correctAnswer = "answer1",
            phoneJokerHint = "Schleife mit `delay` innerhalb `flow`."
        ),
        Question(
            id = 80,
            difficulty = 8,
            questionText = "Zweck des `operator` Modifikators?",
            answer1 = "Funktion als Operator überladen",
            answer2 = "Funktion statisch",
            answer3 = "Funktion als Erweiterung",
            answer4 = "Nur Mathematik",
            correctAnswer = "answer1",
            phoneJokerHint = "Ermöglicht mathematischen Stil."
        ),

        // Stufe 9 (Sehr schwer)
        Question(
            id = 81,
            difficulty = 9,
            questionText = "Unterschied zwischen `CoroutineScope` und `CoroutineContext`?",
            answer1 = "`Scope` Lebenszyklus, `Context` Elemente",
            answer2 = "UI vs. Hintergrund",
            answer3 = "Interface vs. Klasse",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`CoroutineContext` ist eine 'Karte'."
        ),
        Question(
            id = 82,
            difficulty = 9,
            questionText = "Zweck des `withContext` Coroutine-Funktion?",
            answer1 = "Neue Coroutine starten",
            answer2 = "Dispatcher wechseln, zurückkehren",
            answer3 = "Blockierende Operation",
            answer4 = "Coroutine abbrechen",
            correctAnswer = "answer2",
            phoneJokerHint = "Ideal für I/O-Operationen."
        ),
        Question(
            id = 83,
            difficulty = 9,
            questionText = "Gemeinsame Schnittstelle in KMP mit plattformspezifischen Implementierungen?",
            answer1 = "`expect`/`actual`",
            answer2 = "Normales `interface`/`class`",
            answer3 = "`abstract interface`",
            answer4 = "Nicht unterstützt",
            correctAnswer = "answer1",
            phoneJokerHint = "Kern von KMP."
        ),
        Question(
            id = 84,
            difficulty = 9,
            questionText = "Zweck des `Flow.buffer` Operators?",
            answer1 = "Alle Elemente speichern",
            answer2 = "Puffert bei Backpressure",
            answer3 = "Emission verzögern",
            answer4 = "Flow zu StateFlow",
            correctAnswer = "answer2",
            phoneJokerHint = "Optimiert Leistung bei unterschiedlichen Geschwindigkeiten."
        ),
        Question(
            id = 85,
            difficulty = 9,
            questionText = "Zweck des `@JvmStatic` Annotations?",
            answer1 = "Statisch für Java",
            answer2 = "JVM optimieren",
            answer3 = "Klasse als Singleton",
            answer4 = "Coroutine starten",
            correctAnswer = "answer1",
            phoneJokerHint = "Wichtig für Java-Interoperabilität."
        ),
        Question(
            id = 86,
            difficulty = 9,
            questionText = "Unterschied zwischen `Channel` und `Flow`?",
            answer1 = "`Channel` heiß/Kommunikation, `Flow` kalt/Datenfluss",
            answer2 = "`Channel` synchron, `Flow` asynchron",
            answer3 = "UI vs. Hintergrund",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`Channel` für mehrere Sender/Empfänger."
        ),
        Question(
            id = 87,
            difficulty = 9,
            questionText = "Zweck von `suspendCancellableCoroutine`?",
            answer1 = "Coroutine ohne Unterbrechung",
            answer2 = "Suspend zu normal",
            answer3 = "Suspend mit manueller Fortsetzung/Abbruch",
            answer4 = "Coroutine nicht abbrechen",
            correctAnswer = "answer3",
            phoneJokerHint = "Integriert Callback-APIs in Coroutines."
        ),
        Question(
            id = 88,
            difficulty = 9,
            questionText = "Zweck des `Flow.conflate` Operators?",
            answer1 = "Flows kombinieren",
            answer2 = "Neueste Werte puffern",
            answer3 = "Emission verzögern",
            answer4 = "Elemente transformieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Nur aktuellster Zustand relevant."
        ),
        Question(
            id = 89,
            difficulty = 9,
            questionText = "Zweck des `Flow.debounce` Operators?",
            answer1 = "Letzten Wert emittieren",
            answer2 = "Emission verzögern",
            answer3 = "Doppelte filtern",
            answer4 = "Flows kombinieren",
            correctAnswer = "answer1",
            phoneJokerHint = "Nützlich für Suchfelder."
        ),
        Question(
            id = 90,
            difficulty = 9,
            questionText = "Zweck des `Flow.flatMapConcat` Operators?",
            answer1 = "Element zu Flow, sequenziell verketten",
            answer2 = "Element zu Flow, parallel",
            answer3 = "Listen abflachen",
            answer4 = "Elemente filtern",
            correctAnswer = "answer1",
            phoneJokerHint = "Operationen nacheinander."
        ),

        // Stufe 10 (Expertenwissen)
        Question(
            id = 91,
            difficulty = 10,
            questionText = "Unterschied `flatMapConcat`, `flatMapMerge`, `flatMapLatest`?",
            answer1 = "`Concat` sequenziell, `Merge` parallel, `Latest` abbruch",
            answer2 = "Listen, Maps, Sets",
            answer3 = "Synchron, asynchron, blockierend",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "Steuern Konkurrenz und Reihenfolge von Flows."
        ),
        Question(
            id = 92,
            difficulty = 10,
            questionText = "Zweck des `CoroutineExceptionHandler`?",
            answer1 = "Alle Exceptions abfangen",
            answer2 = "Ungefangene Job-Exceptions",
            answer3 = "Ersatz für `try-catch`",
            answer4 = "Nur UI-Fehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Letzter Rettungsanker für ungefangene Exceptions."
        ),
        Question(
            id = 93,
            difficulty = 10,
            questionText = "Gemeinsame Datenbanklösung in KMP?",
            answer1 = "Room-Datenbanken",
            answer2 = "Realm-Datenbanken",
            answer3 = "SQLDelight / Ktor-Client",
            answer4 = "Nur plattformspezifisch",
            correctAnswer = "answer3",
            phoneJokerHint = "SQLDelight generiert Kotlin-Code."
        ),
        Question(
            id = 94,
            difficulty = 10,
            questionText = "Zweck des `Flow.onCompletion` Operators?",
            answer1 = "Bei Erfolg abgeschlossen",
            answer2 = "Immer bei Abschluss",
            answer3 = "Bei Exception",
            answer4 = "Vor Flow-Start",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Aufräumarbeiten."
        ),
        Question(
            id = 95,
            difficulty = 10,
            questionText = "Zweck des `Flow.retryWhen` Operators?",
            answer1 = "Immer neu starten bei Fehler",
            answer2 = "Neu abonnieren bei Fehler (bedingt)",
            answer3 = "Exceptions ignorieren",
            answer4 = "Nur Netzwerkfehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Flexible Fehlerbehandlung und Wiederholung."
        ),
        Question(
            id = 96,
            difficulty = 10,
            questionText = "Zweck von `Type-Safe Builders` mit `@DslMarker`?",
            answer1 = "DSL-Kontext-Sicherheit",
            answer2 = "DSL sicher für andere Sprachen",
            answer3 = "Code-Generierung für DSL",
            answer4 = "Nur Android-Layouts",
            correctAnswer = "answer1",
            phoneJokerHint = "Verbessert Typsicherheit in DSLs."
        ),
        Question(
            id = 97,
            difficulty = 10,
            questionText = "Zweck des `Flow.cancellable` Operators?",
            answer1 = "Flow nicht-abbrechbar",
            answer2 = "Upstream-Coroutine abbrechen",
            answer3 = "Flow beenden",
            answer4 = "Nur Cold Flows",
            correctAnswer = "answer2",
            phoneJokerHint = "Wichtig für Ressourcenfreigabe."
        ),
        Question(
            id = 98,
            difficulty = 10,
            questionText = "Unterschied zwischen `runCatching` und `try-catch`?",
            answer1 = "`runCatching` Result, `try-catch` Exception",
            answer2 = "Coroutines vs. normaler Code",
            answer3 = "Fängt bestimmte Exceptions",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`Result` kapselt Erfolg/Misserfolg."
        ),
        Question(
            id = 99,
            difficulty = 10,
            questionText = "Zweck des `Flow.onStart` Operators?",
            answer1 = "Bei Erfolg abgeschlossen",
            answer2 = "Vor Flow-Start",
            answer3 = "Bei Exception",
            answer4 = "Erstes Element transformieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Initialisierungen."
        ),
        Question(
            id = 100,
            difficulty = 10,
            questionText = "Zweck von `Kotlin Symbol Processing (KSP)`?",
            answer1 = "Build-System",
            answer2 = "Code-Generierung (Compiler-API)",
            answer3 = "Test-Framework",
            answer4 = "Alternative zu Reflection",
            correctAnswer = "answer2",
            phoneJokerHint = "Nachfolger von `kapt`."
        ),

        // Stufe 11 (Sehr schwer)
        Question(
            id = 101,
            difficulty = 11,
            questionText = "Unterschied `CoroutineContext.plus()` und `minusKey()`?",
            answer1 = "`plus()` hinzufügt, `minusKey()` entfernt",
            answer2 = "Addition vs. Subtraktion",
            answer3 = "Nur `Job` vs. `Dispatcher`",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "Manipulieren Coroutine-Kontext."
        ),
        Question(
            id = 102,
            difficulty = 11,
            questionText = "Zweck des `Flow.flowOn` Operators?",
            answer1 = "Dispatcher nachgeschaltet",
            answer2 = "Dispatcher vorgelagert",
            answer3 = "Flow auf UI-Thread",
            answer4 = "Nur Cold Flows",
            correctAnswer = "answer2",
            phoneJokerHint = "Wichtig für datenintensive Operationen."
        ),
        Question(
            id = 103,
            difficulty = 11,
            questionText = "Zweck von `Kotlin/Native` vs. `Kotlin/JVM`?",
            answer1 = "Native Code vs. JVM-Bytecode",
            answer2 = "Nur iOS vs. Android",
            answer3 = "Synchron vs. Asynchron",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`Kotlin/Native` zielt auf Nicht-JVM-Plattformen."
        ),
        Question(
            id = 104,
            difficulty = 11,
            questionText = "Zweck des `Flow.zip` Operators?",
            answer1 = "Mehrere Flows zusammenführen",
            answer2 = "Zwei Flows paarweise",
            answer3 = "Flow komprimieren",
            answer4 = "Zwei Flows filtern",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für synchrone Verarbeitung."
        ),
        Question(
            id = 105,
            difficulty = 11,
            questionText = "Zweck des `Flow.transform` Operators?",
            answer1 = "Jedes Element transformieren",
            answer2 = "Beliebige Transformationen",
            answer3 = "Elemente filtern",
            answer4 = "Flow reduzieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Mehr Flexibilität als `map`/`filter`."
        ),
        Question(
            id = 106,
            difficulty = 11,
            questionText = "Zweck von `CoroutineDispatcher.Main.immediate`?",
            answer1 = "Coroutines sofort auf Main",
            answer2 = "Coroutines asynchron auf Main",
            answer3 = "Alternative zu `Default`",
            answer4 = "Nur für Tests",
            correctAnswer = "answer1",
            phoneJokerHint = "Kann UI-Thread blockieren."
        ),
        Question(
            id = 107,
            difficulty = 11,
            questionText = "Unterschied `suspend` und `blocking` Operationen?",
            answer1 = "`suspend` blockiert, `blocking` nicht",
            answer2 = "`suspend` pausiert, `blocking` blockiert",
            answer3 = "Synchron vs. Asynchron",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer2",
            phoneJokerHint = "Hauptvorteil von Coroutines ist Effizienz."
        ),
        Question(
            id = 108,
            difficulty = 11,
            questionText = "Zweck des `Flow.onEach` Operators?",
            answer1 = "Jedes Element transformieren",
            answer2 = "Aktion pro Element",
            answer3 = "Elemente filtern",
            answer4 = "Elemente sammeln",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Side-Effects."
        ),
        Question(
            id = 109,
            difficulty = 11,
            questionText = "Zweck des `Flow.catch` Operators?",
            answer1 = "Alle Exceptions abfangen",
            answer2 = "Upstream-Exceptions abfangen",
            answer3 = "Flow beenden",
            answer4 = "Nur Netzwerkfehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Fehlerbehandlung in Flow-Pipelines."
        ),
        Question(
            id = 110,
            difficulty = 11,
            questionText = "Zweck von `kotlinx.serialization`?",
            answer1 = "JSON-Verarbeitung",
            answer2 = "Plattformübergreifende Serialisierung",
            answer3 = "Datenbankoperationen",
            answer4 = "Netzwerkkommunikation",
            correctAnswer = "answer2",
            phoneJokerHint = "Unterstützt JSON, Protobuf, CBOR."
        ),

        // Stufe 12 (Expertenwissen)
        Question(
            id = 111,
            difficulty = 12,
            questionText = "Zweck des `CoroutineExceptionHandler`?",
            answer1 = "Alle Exceptions abfangen",
            answer2 = "Ungefangene Job-Exceptions",
            answer3 = "Ersatz für `try-catch`",
            answer4 = "Nur UI-Fehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Für unbehandelte Ausnahmen."
        ),
        Question(
            id = 112,
            difficulty = 12,
            questionText = "Zweck des `Flow.onCompletion` Operators?",
            answer1 = "Bei Erfolg abgeschlossen",
            answer2 = "Immer bei Abschluss",
            answer3 = "Bei Exception",
            answer4 = "Vor Flow-Start",
            correctAnswer = "answer2",
            phoneJokerHint = "Nützlich für Aufräumarbeiten."
        ),
        Question(
            id = 113,
            difficulty = 12,
            questionText = "Unterschied zwischen `StateFlow` und `SharedFlow`?",
            answer1 = "`StateFlow` initial/heiß, `SharedFlow` kein initial/heiß/kalt",
            answer2 = "`StateFlow` kalt, `SharedFlow` heiß",
            answer3 = "UI-Zustände vs. Ereignisse",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`StateFlow` ist spezialisierte `SharedFlow`."
        ),
        Question(
            id = 114,
            difficulty = 12,
            questionText = "Zweck des `Flow.buffer` Operators?",
            answer1 = "Alle Elemente speichern",
            answer2 = "Puffert bei Backpressure",
            answer3 = "Emission verzögern",
            answer4 = "Flow zu StateFlow",
            correctAnswer = "answer2",
            phoneJokerHint = "Gleicht Geschwindigkeiten aus."
        ),
        Question(
            id = 115,
            difficulty = 12,
            questionText = "Zweck des `Flow.conflate` Operators?",
            answer1 = "Flows kombinieren",
            answer2 = "Neueste Werte puffern",
            answer3 = "Emission verzögern",
            answer4 = "Elemente transformieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Nur aktuellster Wert relevant."
        ),
        Question(
            id = 116,
            difficulty = 12,
            questionText = "Zweck des `Flow.debounce` Operators?",
            answer1 = "Letzten Wert emittieren",
            answer2 = "Emission verzögern",
            answer3 = "Doppelte filtern",
            answer4 = "Flows kombinieren",
            correctAnswer = "answer1",
            phoneJokerHint = "Verhindert zu schnelle Ereignisverarbeitung."
        ),
        Question(
            id = 117,
            difficulty = 12,
            questionText = "Unterschied zwischen `Channel` und `Flow`?",
            answer1 = "`Channel` heiß/Kommunikation, `Flow` kalt/Datenfluss",
            answer2 = "`Channel` synchron, `Flow` asynchron",
            answer3 = "UI vs. Hintergrund",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`Channel` ist bidirektional."
        ),
        Question(
            id = 118,
            difficulty = 12,
            questionText = "Zweck des `Flow.flatMapConcat` Operators?",
            answer1 = "Element zu Flow, sequenziell verketten",
            answer2 = "Element zu Flow, parallel",
            answer3 = "Listen abflachen",
            answer4 = "Elemente filtern",
            correctAnswer = "answer1",
            phoneJokerHint = "Reihenfolge der Emissionen bleibt erhalten."
        ),
        Question(
            id = 119,
            difficulty = 12,
            questionText = "Unterschied `Flow.flatMapConcat`, `flatMapMerge`, `flatMapLatest`?",
            answer1 = "`Concat` sequenziell, `Merge` parallel, `Latest` abbruch",
            answer2 = "Listen, Maps, Sets",
            answer3 = "Synchron, asynchron, blockierend",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "Verschiedene Strategien für verschachtelte Flows."
        ),
        Question(
            id = 120,
            difficulty = 12,
            questionText = "Zweck des `Flow.retryWhen` Operators?",
            answer1 = "Immer neu starten bei Fehler",
            answer2 = "Neu abonnieren bei Fehler (bedingt)",
            answer3 = "Exceptions ignorieren",
            answer4 = "Nur Netzwerkfehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Wiederholungslogik mit Backoff."
        ),

        // Stufe 13 (Sehr schwer)
        Question(
            id = 121,
            difficulty = 13,
            questionText = "Zweck von `suspendCancellableCoroutine`?",
            answer1 = "Coroutine ohne Unterbrechung",
            answer2 = "Suspend zu normal",
            answer3 = "Suspend mit manueller Fortsetzung/Abbruch",
            answer4 = "Coroutine nicht abbrechen",
            correctAnswer = "answer3",
            phoneJokerHint = "Wrapper für Callback-APIs."
        ),
        Question(
            id = 122,
            difficulty = 13,
            questionText = "Zweck des `Flow.flowOn` Operators?",
            answer1 = "Dispatcher nachgeschaltet",
            answer2 = "Dispatcher vorgelagert",
            answer3 = "Flow auf UI-Thread",
            answer4 = "Nur Cold Flows",
            correctAnswer = "answer2",
            phoneJokerHint = "Beeinflusst Upstream-Operatoren."
        ),
        Question(
            id = 123,
            difficulty = 13,
            questionText = "Unterschied zwischen `CoroutineScope` und `CoroutineContext`?",
            answer1 = "`Scope` Lebenszyklus, `Context` Elemente",
            answer2 = "UI vs. Hintergrund",
            answer3 = "Interface vs. Klasse",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`Scope` verwaltet Lebenszyklus."
        ),
        Question(
            id = 124,
            difficulty = 13,
            questionText = "Zweck des `Flow.zip` Operators?",
            answer1 = "Mehrere Flows zusammenführen",
            answer2 = "Zwei Flows paarweise",
            answer3 = "Flow komprimieren",
            answer4 = "Zwei Flows filtern",
            correctAnswer = "answer2",
            phoneJokerHint = "Wie ein Reißverschluss."
        ),
        Question(
            id = 125,
            difficulty = 13,
            questionText = "Zweck des `Flow.transform` Operators?",
            answer1 = "Jedes Element transformieren",
            answer2 = "Beliebige Transformationen",
            answer3 = "Elemente filtern",
            answer4 = "Flow reduzieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Mehr Flexibilität als `map`/`filter`."
        ),
        Question(
            id = 126,
            difficulty = 13,
            questionText = "Zweck von `CoroutineDispatcher.Main.immediate`?",
            answer1 = "Coroutines sofort auf Main",
            answer2 = "Coroutines asynchron auf Main",
            answer3 = "Alternative zu `Default`",
            answer4 = "Nur für Tests",
            correctAnswer = "answer1",
            phoneJokerHint = "Kann Haupt-Thread blockieren."
        ),
        Question(
            id = 127,
            difficulty = 13,
            questionText = "Unterschied `suspend` und `blocking` Operationen?",
            answer1 = "`suspend` blockiert, `blocking` nicht",
            answer2 = "`suspend` pausiert, `blocking` blockiert",
            answer3 = "Synchron vs. Asynchron",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer2",
            phoneJokerHint = "Coroutines Effizienz durch `suspend`."
        ),
        Question(
            id = 128,
            difficulty = 13,
            questionText = "Zweck von `kotlinx.serialization`?",
            answer1 = "JSON-Verarbeitung",
            answer2 = "Plattformübergreifende Serialisierung",
            answer3 = "Datenbankoperationen",
            answer4 = "Netzwerkkommunikation",
            correctAnswer = "answer2",
            phoneJokerHint = "Ersetzt GSON/Jackson."
        ),
        Question(
            id = 129,
            difficulty = 13,
            questionText = "Zweck des `Flow.catch` Operators?",
            answer1 = "Alle Exceptions abfangen",
            answer2 = "Upstream-Exceptions abfangen",
            answer3 = "Flow beenden",
            answer4 = "Nur Netzwerkfehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Robuste Fehlerbehandlung."
        ),
        Question(
            id = 130,
            difficulty = 13,
            questionText = "Zweck des `Flow.onStart` Operators?",
            answer1 = "Bei Erfolg abgeschlossen",
            answer2 = "Vor Flow-Start",
            answer3 = "Bei Exception",
            answer4 = "Erstes Element transformieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Ladeindikator anzeigen."
        ),

        // Stufe 14 (Expertenwissen)
        Question(
            id = 131,
            difficulty = 14,
            questionText = "Zweck des `CoroutineExceptionHandler`?",
            answer1 = "Alle Exceptions abfangen",
            answer2 = "Ungefangene Job-Exceptions",
            answer3 = "Ersatz für `try-catch`",
            answer4 = "Nur UI-Fehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Für unbehandelte Ausnahmen."
        ),
        Question(
            id = 132,
            difficulty = 14,
            questionText = "Zweck des `Flow.onCompletion` Operators?",
            answer1 = "Bei Erfolg abgeschlossen",
            answer2 = "Immer bei Abschluss",
            answer3 = "Bei Exception",
            answer4 = "Vor Flow-Start",
            correctAnswer = "answer2",
            phoneJokerHint = "Aufräumen am Ende."
        ),
        Question(
            id = 133,
            difficulty = 14,
            questionText = "Unterschied zwischen `StateFlow` und `SharedFlow`?",
            answer1 = "`StateFlow` initial/heiß, `SharedFlow` kein initial/heiß/kalt",
            answer2 = "`StateFlow` kalt, `SharedFlow` heiß",
            answer3 = "UI-Zustände vs. Ereignisse",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`StateFlow` ist spezialisierte `SharedFlow`."
        ),
        Question(
            id = 134,
            difficulty = 14,
            questionText = "Zweck des `Flow.buffer` Operators?",
            answer1 = "Alle Elemente speichern",
            answer2 = "Puffert bei Backpressure",
            answer3 = "Emission verzögern",
            answer4 = "Flow zu StateFlow",
            correctAnswer = "answer2",
            phoneJokerHint = "Gleicht Geschwindigkeiten aus."
        ),
        Question(
            id = 135,
            difficulty = 14,
            questionText = "Zweck des `Flow.conflate` Operators?",
            answer1 = "Flows kombinieren",
            answer2 = "Neueste Werte puffern",
            answer3 = "Emission verzögern",
            answer4 = "Elemente transformieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Nur aktuellster Wert wichtig."
        ),
        Question(
            id = 136,
            difficulty = 14,
            questionText = "Zweck des `Flow.debounce` Operators?",
            answer1 = "Letzten Wert emittieren",
            answer2 = "Emission verzögern",
            answer3 = "Doppelte filtern",
            answer4 = "Flows kombinieren",
            correctAnswer = "answer1",
            phoneJokerHint = "Verhindert zu schnelle Aktionen."
        ),
        Question(
            id = 137,
            difficulty = 14,
            questionText = "Unterschied zwischen `Channel` und `Flow`?",
            answer1 = "`Channel` heiß/Kommunikation, `Flow` kalt/Datenfluss",
            answer2 = "`Channel` synchron, `Flow` asynchron",
            answer3 = "UI vs. Hintergrund",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`Channel` für Kommunikation, `Flow` für Datenemission."
        ),
        Question(
            id = 138,
            difficulty = 14,
            questionText = "Zweck des `Flow.flatMapConcat` Operators?",
            answer1 = "Element zu Flow, sequenziell verketten",
            answer2 = "Element zu Flow, parallel",
            answer3 = "Listen abflachen",
            answer4 = "Elemente filtern",
            correctAnswer = "answer1",
            phoneJokerHint = "Reihenfolge der inneren Flows erhalten."
        ),
        Question(
            id = 139,
            difficulty = 14,
            questionText = "Unterschied `Flow.flatMapConcat`, `flatMapMerge`, `flatMapLatest`?",
            answer1 = "`Concat` sequenziell, `Merge` parallel, `Latest` abbruch",
            answer2 = "Listen, Maps, Sets",
            answer3 = "Synchron, asynchron, blockierend",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "Verschiedene Strategien für verschachtelte Flows."
        ),
        Question(
            id = 140,
            difficulty = 14,
            questionText = "Zweck des `Flow.retryWhen` Operators?",
            answer1 = "Immer neu starten bei Fehler",
            answer2 = "Neu abonnieren bei Fehler (bedingt)",
            answer3 = "Exceptions ignorieren",
            answer4 = "Nur Netzwerkfehler",
            correctAnswer = "answer2",
            phoneJokerHint = "Wiederholungslogik mit Backoff."
        ),

        // Stufe 15 (Millionenfrage)
        Question(
            id = 141,
            difficulty = 15,
            questionText = "Zweck von `Kotlin Symbol Processing (KSP)` vs. `kapt`?",
            answer1 = "`KSP` schneller Kotlin-Prozessor, `kapt` Java AP",
            answer2 = "Android vs. JVM-Desktop",
            answer3 = "Test-Framework vs. Build-Tool",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`KSP` ist empfohlene Lösung."
        ),
        Question(
            id = 142,
            difficulty = 15,
            questionText = "Zweck des `Flow.combine` Operators vs. `Flow.zip`?",
            answer1 = "`combine` bei jeder Änderung, `zip` bei Paaren",
            answer2 = "Zwei Flows vs. mehr",
            answer3 = "Synchron vs. Asynchron",
            answer4 = "Kein Unterschied",
            correctAnswer = "answer1",
            phoneJokerHint = "`combine` reagiert auf jede Änderung."
        ),
        Question(
            id = 143,
            difficulty = 15,
            questionText = "Zweck des `CoroutineDispatcher.Unconfined`?",
            answer1 = "Coroutines sofort auf Main",
            answer2 = "Coroutines sofort, dann fortsetzen",
            answer3 = "Thread-Pool",
            answer4 = "Nur für Tests",
            correctAnswer = "answer2",
            phoneJokerHint = "Vorsicht bei Verwendung."
        ),
        Question(
            id = 144,
            difficulty = 15,
            questionText = "Unterschied zwischen `Flow.stateIn` und `Flow.shareIn`?",
            answer1 = "`stateIn` StateFlow (initial), `shareIn` SharedFlow (kein initial)",
            answer2 = "UI-Zustände vs. Ereignisse",
            answer3 = "Kalt vs. Heiß",
            answer4 = "Gleich, andere Namen",
            correctAnswer = "answer1",
            phoneJokerHint = "`stateIn` ist spezialisierte `shareIn`."
        ),
        Question(
            id = 145,
            difficulty = 15,
            questionText = "Zweck von `Kotlin Multiplatform Mobile (KMM)`?",
            answer1 = "UI-Code teilen",
            answer2 = "Logik/Daten teilen",
            answer3 = "Web-Anwendungen",
            answer4 = "Alternative zu React Native",
            correctAnswer = "answer2",
            phoneJokerHint = "KMM konzentriert sich auf Logik, nicht UI."
        ),
        Question(
            id = 146,
            difficulty = 15,
            questionText = "Zweck des `Flow.transformLatest` Operators?",
            answer1 = "Neueste Werte transformieren, alte abbrechen",
            answer2 = "Alle Werte sequenziell",
            answer3 = "Werte parallel",
            answer4 = "Neueste Werte filtern",
            correctAnswer = "answer1",
            phoneJokerHint = "Nur Ergebnis der letzten Anfrage relevant."
        ),
        Question(
            id = 147,
            difficulty = 15,
            questionText = "Wie kann man `Flow` mit `delay` oder zeitbasierten Operationen testen?",
            answer1 = "`runTest` / `TestCoroutineScheduler`",
            answer2 = "Normale Unit-Tests",
            answer3 = "Nur Instrumentierungstests",
            answer4 = "Nicht testbar",
            correctAnswer = "answer1",
            phoneJokerHint = "`kotlinx-coroutines-test` bietet Tools."
        ),
        Question(
            id = 148,
            difficulty = 15,
            questionText = "Zweck von `Kotlinx.datetime`?",
            answer1 = "Netzwerkkommunikation",
            answer2 = "Plattformübergreifende Datum/Zeit",
            answer3 = "Dateiverwaltung",
            answer4 = "Mathematische Berechnungen",
            correctAnswer = "answer2",
            phoneJokerHint = "Moderne JVM-unabhängige API."
        ),
        Question(
            id = 149,
            difficulty = 15,
            questionText = "Zweck des `Flow.onEach { ... }.launchIn(scope)` Musters?",
            answer1 = "Coroutine startet Flow, Aktionen pro Element",
            answer2 = "Neuen Flow pro Element",
            answer3 = "Alternative zu `flow.collect()`",
            answer4 = "Flow beenden",
            correctAnswer = "answer1",
            phoneJokerHint = "Side-Effects in Flows handhaben."
        ),
        Question(
            id = 150,
            difficulty = 15,
            questionText = "Zweck des `ExperimentalCoroutinesApi` Annotations?",
            answer1 = "Markiert experimentelle APIs",
            answer2 = "Nur für experimentelle Projekte",
            answer3 = "Besonders performante APIs",
            answer4 = "Nur Android-Entwicklung",
            correctAnswer = "answer1",
            phoneJokerHint = "API möglicherweise nicht stabil."
        )
    )

    val questionsListIos = listOf(
        // Stufe 1 (Sehr einfach)
        Question(
            id = 301,
            difficulty = 1,
            questionText = "Die IDE für Apple-Plattformen heißt ...",
            answer1 = "Android Studio",
            answer2 = "Visual Studio Code",
            answer3 = "Xcode",
            answer4 = "IntelliJ",
            correctAnswer = "answer3",
            phoneJokerHint = "Apples IDE."
        ),
        Question(
            id = 302,
            difficulty = 1,
            questionText = "Aufgabe von Identifiable in SwiftUI?",
            answer1 = "Daten asynchron laden",
            answer2 = "Eindeutige Identifizierung",
            answer3 = "View-Zustand speichern",
            answer4 = "Objekte animieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Für eindeutige IDs."
        ),

        // Stufe 2 (Einfach)
        Question(
            id = 303,
            difficulty = 2,
            questionText = "Welcher Begriff gehört nicht zu SwiftUI?",
            answer1 = "NavigationStack",
            answer2 = "ZStack",
            answer3 = "FlexGrid",
            answer4 = "VStack",
            correctAnswer = "answer3",
            phoneJokerHint = "Kein SwiftUI-Layout."
        ),
        Question(
            id = 304,
            difficulty = 2,
            questionText = "Wofür gibt es async/await in Swift?",
            answer1 = "Mehrere Apps ausführen",
            answer2 = "Fehler verstecken",
            answer3 = "Code langsamer",
            answer4 = "Asynchron warten",
            correctAnswer = "answer4",
            phoneJokerHint = "Für nicht-blockierenden Code."
        ),

        // Stufe 3 (Immer noch einfach)
        Question(
            id = 305,
            difficulty = 3,
            questionText = "Welche Techniken sind relevant für parallele Abläufe?",
            answer1 = "DispatchQueue",
            answer2 = "Task",
            answer3 = "Async/Await",
            answer4 = "Alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Alle sind für Parallelität."
        ),
        Question(
            id = 306,
            difficulty = 3,
            questionText = "Was passiert in einem do/try/catch-Block?",
            answer1 = "Views neu aufbauen",
            answer2 = "Fehler behandeln",
            answer3 = "Schriftarten laden",
            answer4 = "Events animieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Zur Fehlerbehandlung."
        ),

        // Stufe 4 (Mittelleicht)
        Question(
            id = 307,
            difficulty = 4,
            questionText = "Welche der folgenden Antworten ist ein String?",
            answer1 = "28",
            answer2 = "false",
            answer3 = "true",
            answer4 = "“Ich bin ein String”",
            correctAnswer = "answer4",
            phoneJokerHint = "Erkennbar an Anführungszeichen."
        ),
        Question(
            id = 308,
            difficulty = 4,
            questionText = "Was ist SwiftUI?",
            answer1 = "Deklaratives UI-Framework",
            answer2 = "Vorgänger von UI-Kit",
            answer3 = "Programmiersprache",
            answer4 = "Android Framework",
            correctAnswer = "answer1",
            phoneJokerHint = "Modernes UI von Apple."
        ),

        // Stufe 5 (Mittel)
        Question(
            id = 309,
            difficulty = 5,
            questionText = "Wie kann man in Swift eine Konstante definieren?",
            answer1 = "mit let",
            answer2 = "mit var",
            answer3 = "mit const",
            answer4 = "mit def",
            correctAnswer = "answer1",
            phoneJokerHint = "Kurz für 'let it be'."
        ),
        Question(
            id = 310,
            difficulty = 5,
            questionText = "Wofür steht MVVM in SwiftUI?",
            answer1 = "Model View ViewModel",
            answer2 = "Main View ViewManager",
            answer3 = "Move View Value Modifier",
            answer4 = "Most Valuable ViewModel",
            correctAnswer = "answer1",
            phoneJokerHint = "Ein Architekturmuster."
        ),

        // Stufe 6 (Mittel)
        Question(
            id = 311,
            difficulty = 6,
            questionText = "Was bedeutet Optional in Swift?",
            answer1 = "Alternative zu String",
            answer2 = "Wert, der nil sein kann",
            answer3 = "Pflichtfeld",
            answer4 = "Methode",
            correctAnswer = "answer2",
            phoneJokerHint = "Kann 'nichts' enthalten."
        ),
        Question(
            id = 312,
            difficulty = 6,
            questionText = "Was bedeutet guard in Swift?",
            answer1 = "Schützt vor Viren",
            answer2 = "Beendet die App",
            answer3 = "Bricht aus Schleife aus",
            answer4 = "Abbruch bei falscher Bedingung",
            correctAnswer = "answer4",
            phoneJokerHint = "Sicherer Exit."
        ),

        // Stufe 7 (Mittelschwer)
        Question(
            id = 313,
            difficulty = 7,
            questionText = "Wie wird ein Array in Swift erstellt?",
            answer1 = "new array = new []",
            answer2 = "let list = create new Array()",
            answer3 = "let a = [1,2,3]",
            answer4 = "var x = Array.new.[].init",
            correctAnswer = "answer3",
            phoneJokerHint = "Klammern für Arrays."
        ),
        Question(
            id = 314,
            difficulty = 7,
            questionText = "Wofür steht let in Swift?",
            answer1 = "Für veränderbare Variablen",
            answer2 = "Für Konstanten",
            answer3 = "Für Schleifen",
            answer4 = "Für Methoden",
            correctAnswer = "answer2",
            phoneJokerHint = "Für unveränderliche Werte."
        ),

        // Stufe 8 (Schwer)
        Question(
            id = 315,
            difficulty = 8,
            questionText = "Wofür steht das Fragezeichen bei Variablen in Swift?",
            answer1 = "Zwangsweise Zuweisung",
            answer2 = "Optionaler Wert",
            answer3 = "Konstante",
            answer4 = "Integer-Wert",
            correctAnswer = "answer2",
            phoneJokerHint = "Kann 'nil' sein."
        ),
        Question(
            id = 316,
            difficulty = 8,
            questionText = "Wofür wird EnvironmentObject in SwiftUI genutzt?",
            answer1 = "Daten appweit weitergeben",
            answer2 = "Design automatisch ändern",
            answer3 = "Musik abspielen",
            answer4 = "Akkuverbrauch messen",
            correctAnswer = "answer1",
            phoneJokerHint = "App-weite Daten."
        ),

        // Stufe 9 (Sehr schwer)
        Question(
            id = 317,
            difficulty = 9,
            questionText = "Was ist richtig beim Vergleich von ObservedObject und StateObject?",
            answer1 = "Beide haben dieselbe Funktion",
            answer2 = "StateObject erstellt, ObservedObject bekommt",
            answer3 = "StateObject nur Texte, ObservedObject Zahlen",
            answer4 = "ObservedObject lädt Internetdaten",
            correctAnswer = "answer2",
            phoneJokerHint = "Erstellung vs. Empfang."
        ),
        Question(
            id = 318,
            difficulty = 9,
            questionText = "Was bewirkt ForEach in SwiftUI?",
            answer1 = "Zeigt viele Views aus Liste",
            answer2 = "Speichert Daten in Cloud",
            answer3 = "Macht Liste unsichtbar",
            answer4 = "Löscht doppelte Einträge",
            correctAnswer = "answer1",
            phoneJokerHint = "Für Listen-Views."
        ),

        // Stufe 10 (Expertenwissen)
        Question(
            id = 319,
            difficulty = 10,
            questionText = "Wie funktioniert @EnvironmentObject?",
            answer1 = "Macht Daten in vielen Views verfügbar",
            answer2 = "Erstellt neue Umgebungs-Views",
            answer3 = "Verwaltet lokale Dateien",
            answer4 = "Führt Netzwerkcode aus",
            correctAnswer = "answer1",
            phoneJokerHint = "Teilt Objekte in Hierarchie."
        ),
        Question(
            id = 320,
            difficulty = 10,
            questionText = "Wofür wird @Binding in SwiftUI verwendet?",
            answer1 = "Verbindung Views/Netzwerk",
            answer2 = "Geteilte Werte zwischen Views",
            answer3 = "Verschlüsselung Eingaben",
            answer4 = "Speicherung Verbindungs-Daten",
            correctAnswer = "answer2",
            phoneJokerHint = "Zwei-Wege-Bindung."
        ),

        // Stufe 11 (Sehr schwer)
        Question(
            id = 321,
            difficulty = 11,
            questionText = "Welche Aufgabe erfüllt @State in SwiftUI?",
            answer1 = "Speichert Kontakte",
            answer2 = "Beobachtet UI-Animationen",
            answer3 = "Speichert UI-Zustand",
            answer4 = "Verknüpft Storyboards",
            correctAnswer = "answer3",
            phoneJokerHint = "Lokaler View-Zustand."
        ),
        Question(
            id = 322,
            difficulty = 11,
            questionText = "Welche Struktur ordnet Views horizontal an?",
            answer1 = "VStack",
            answer2 = "HStack",
            answer3 = "Spacer",
            answer4 = "ZStack",
            correctAnswer = "answer2",
            phoneJokerHint = "H für Horizontal."
        ),

        // Stufe 12 (Expertenwissen)
        Question(
            id = 323,
            difficulty = 12,
            questionText = "Welche Struktur ordnet Views vertikal an?",
            answer1 = "VStack",
            answer2 = "HStack",
            answer3 = "Spacer",
            answer4 = "ZStack",
            correctAnswer = "answer1",
            phoneJokerHint = "V für Vertikal."
        ),
        Question(
            id = 324,
            difficulty = 12,
            questionText = "Was bewirkt ein Spacer() in einer SwiftUI-Ansicht?",
            answer1 = "Speichert leere Datenfelder",
            answer2 = "Fügt Abstand zwischen Views ein",
            answer3 = "Vergrößert Text",
            answer4 = "Zeigt Linie an",
            correctAnswer = "answer2",
            phoneJokerHint = "Für flexiblen Leerraum."
        ),

        // Stufe 13 (Sehr schwer)
        Question(
            id = 325,
            difficulty = 13,
            questionText = "Welcher Parameter für SFSymbol in Image?",
            answer1 = "Image(sfSymbol: “…”)",
            answer2 = "Image(systemName: “…”)",
            answer3 = "Image(icon: “…”)",
            answer4 = "Kein Parameter",
            correctAnswer = "answer2",
            phoneJokerHint = "System-Icons."
        ),
        Question(
            id = 326,
            difficulty = 13,
            questionText = "Welche Stacks gibt es in SwiftUI?",
            answer1 = "HStack, BStack und VStack",
            answer2 = "HStack, VStack und ZStack",
            answer3 = "HStack, ZStack und YStack",
            answer4 = "HStack, KStack und MStack",
            correctAnswer = "answer2",
            phoneJokerHint = "H, V, Z."
        ),

        // Stufe 14 (Expertenwissen)
        Question(
            id = 327,
            difficulty = 14,
            questionText = "Welche Aussage zu Text in SwiftUI ist korrekt?",
            answer1 = "Keine Modifikatoren",
            answer2 = "Nur für Eingaben",
            answer3 = "Zeigt Text, formatierbar",
            answer4 = "Skaliert automatisch",
            correctAnswer = "answer3",
            phoneJokerHint = "Text ist vielseitig."
        ),
        Question(
            id = 328,
            difficulty = 14,
            questionText = "Welche Elemente dienen der Strukturierung von Views?",
            answer1 = "VStack",
            answer2 = "ZStack",
            answer3 = "HStack",
            answer4 = "Alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Alle sind Layout-Container."
        ),

        // Stufe 15 (Millionenfrage)
        Question(
            id = 329,
            difficulty = 15,
            questionText = "Wofür werden SF Symbols verwendet?",
            answer1 = "Apps automatisch übersetzen",
            answer2 = "Standardisierte Icons in iOS-Apps",
            answer3 = "Datenbanken gestalten",
            answer4 = "Akkuverbrauch senken",
            correctAnswer = "answer2",
            phoneJokerHint = "Apples Icon-Set."
        ),
        Question(
            id = 330,
            difficulty = 15,
            questionText = "Wozu dient .padding() in SwiftUI?",
            answer1 = "Abstand um Element",
            answer2 = "Text zentrieren",
            answer3 = "Daten speichern",
            answer4 = "Hintergrundfarben setzen",
            correctAnswer = "answer1",
            phoneJokerHint = "Fügt Innenabstand hinzu."
        ),

        // Weitere iOS/Swift UI Fragen
        // Stufe 1 (Sehr einfach)
        Question(
            id = 368,
            difficulty = 1,
            questionText = "Welche View ermöglicht vertikales/horizontales Scrollen?",
            answer1 = "VerticalScroller",
            answer2 = "HorizontalScroller",
            answer3 = "ScrollView",
            answer4 = "Grid",
            correctAnswer = "answer3",
            phoneJokerHint = "Für scrollbaren Inhalt."
        ),
        Question(
            id = 369,
            difficulty = 1,
            questionText = "Welche Modifier lassen sich auf Text(“Hallo”) anwenden?",
            answer1 = ".font()",
            answer2 = ".fontWeight()",
            answer3 = ".bold()",
            answer4 = "alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Alle sind Text-Modifikatoren."
        ),

        // Stufe 2 (Einfach)
        Question(
            id = 370,
            difficulty = 2,
            questionText = "Welche Property Wrapper für Datenbindung?",
            answer1 = "@Binding",
            answer2 = "@State",
            answer3 = "@Binding und @State",
            answer4 = "@Observable",
            correctAnswer = "answer3",
            phoneJokerHint = "Beide für UI-Bindung."
        ),
        Question(
            id = 371,
            difficulty = 2,
            questionText = "Was passiert bei einem Toggle in SwiftUI?",
            answer1 = "String Wert verändert",
            answer2 = "Int Wert verändert",
            answer3 = "Bool Wert verändert",
            answer4 = "Double Wert verändert",
            correctAnswer = "answer3",
            phoneJokerHint = "Schalter-Zustand."
        ),

        // Stufe 3 (Immer noch einfach)
        Question(
            id = 372,
            difficulty = 3,
            questionText = "Welche Eingabeviews gibt es in SwiftUI?",
            answer1 = "SecureField",
            answer2 = "DatePicker",
            answer3 = "Slider",
            answer4 = "alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Alle sind Eingabeelemente."
        ),
        Question(
            id = 373,
            difficulty = 3,
            questionText = "Warum ist UUID() nützlich mit ForEach?",
            answer1 = "UUID sortiert Liste",
            answer2 = "UUID eindeutige Identifikation",
            answer3 = "UUID zeigt Datum",
            answer4 = "UUID zeigt Text",
            correctAnswer = "answer2",
            phoneJokerHint = "Für eindeutige Elemente."
        ),

        // Stufe 4 (Mittelleicht)
        Question(
            id = 374,
            difficulty = 4,
            questionText = "Welche Elemente benötigen einen Typ, der Identifiable ist?",
            answer1 = "Picker",
            answer2 = "ForEach",
            answer3 = "List",
            answer4 = "alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Für eindeutige Elemente in Listen."
        ),
        Question(
            id = 375,
            difficulty = 4,
            questionText = "Was ist eine bedingte View in SwiftUI?",
            answer1 = "Nur Dark Mode",
            answer2 = "Ersetzt andere Views",
            answer3 = "Mehrfach gerendert",
            answer4 = "Nur bei wahrer if-Bedingung",
            correctAnswer = "answer4",
            phoneJokerHint = "Sichtbarkeit abhängig von Bedingung."
        ),

        // Stufe 5 (Mittel)
        Question(
            id = 376,
            difficulty = 5,
            questionText = "Wie wird ein Picker normalerweise in SwiftUI verwendet?",
            answer1 = "Scrollbare Textfelder",
            answer2 = "Zwischen Screens wechseln",
            answer3 = "Benutzer wählt aus Optionen",
            answer4 = "Views verknüpfen",
            correctAnswer = "answer3",
            phoneJokerHint = "Für Auswahlmenüs."
        ),
        Question(
            id = 377,
            difficulty = 5,
            questionText = "Was ermöglicht ein NavigationLink in SwiftUI?",
            answer1 = "Öffnet neues Fenster",
            answer2 = "Wechsel zu neuer View beim Tippen",
            answer3 = "Automatischer Dark Mode",
            answer4 = "Liste bearbeiten",
            correctAnswer = "answer2",
            phoneJokerHint = "Für Navigation."
        ),

        // Stufe 6 (Mittel)
        Question(
            id = 378,
            difficulty = 6,
            questionText = "Welche Elemente für Navigation in SwiftUI?",
            answer1 = "NavigationStack",
            answer2 = "NavigationLink",
            answer3 = "TabView",
            answer4 = "alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Alle sind Navigations-Elemente."
        ),
        Question(
            id = 379,
            difficulty = 6,
            questionText = "Was macht .sheet() in SwiftUI?",
            answer1 = "Zeigt neue View modal an",
            answer2 = "Erstellt neue Liste",
            answer3 = "Fügt Alert hinzu",
            answer4 = "Fügt Navigation hinzu",
            correctAnswer = "answer1",
            phoneJokerHint = "Modales Fenster."
        ),

        // Stufe 7 (Mittelschwer)
        Question(
            id = 380,
            difficulty = 7,
            questionText = "Wann wird .swipeActions in SwiftUI-Liste verwendet?",
            answer1 = "Liste filtern",
            answer2 = "Inhalte sortieren",
            answer3 = "Mehrere Zeilen auswählen",
            answer4 = "Wischaktionen für Listenelemente",
            correctAnswer = "answer4",
            phoneJokerHint = "Aktionen beim Wischen."
        ),
        Question(
            id = 381,
            difficulty = 7,
            questionText = "Was ist FocusState in SwiftUI?",
            answer1 = "Wechselt Apps",
            answer2 = "Steuert Tastaturfokus",
            answer3 = "Möglichkeit zur Navigation",
            answer4 = "Speichert gedrückte View",
            correctAnswer = "answer2",
            phoneJokerHint = "Für Eingabefelder."
        ),

        // Stufe 8 (Schwer)
        Question(
            id = 382,
            difficulty = 8,
            questionText = "Mit welchen Komponenten werden Benutzerformulare erstellt?",
            answer1 = "SecureField",
            answer2 = "Form",
            answer3 = "TextField",
            answer4 = "alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Alle sind Formular-Elemente."
        ),
        Question(
            id = 383,
            difficulty = 8,
            questionText = "Was macht ein Alert in SwiftUI?",
            answer1 = "Schließt App bei Fehlern",
            answer2 = "Startet Anruf",
            answer3 = "Zeigt Warnung/Nachricht mit Buttons",
            answer4 = "Fügt neue View hinzu",
            correctAnswer = "answer3",
            phoneJokerHint = "Pop-up-Nachricht."
        ),

        // Stufe 9 (Sehr schwer)
        Question(
            id = 384,
            difficulty = 9,
            questionText = "Wofür wird TabView in SwiftUI verwendet?",
            answer1 = "Text horizontal scrollen",
            answer2 = "Zwischen Views wechseln",
            answer3 = "Bilder nebeneinander",
            answer4 = "Inhalte per Wisch löschen",
            correctAnswer = "answer2",
            phoneJokerHint = "Für Tabs."
        ),
        Question(
            id = 385,
            difficulty = 9,
            questionText = "Welche Rolle spielt NavigationPath im Vergleich zu NavigationStack?",
            answer1 = "Hält Verlauf der Navigation",
            answer2 = "Bestimmt Button-Farbe",
            answer3 = "Sorgt für Animation",
            answer4 = "Zeigt Listen in anderen Farben",
            correctAnswer = "answer1",
            phoneJokerHint = "Speichert den Navigationspfad."
        ),

        // Stufe 10 (Expertenwissen)
        Question(
            id = 386,
            difficulty = 10,
            questionText = "Was ist die Hauptaufgabe einer List in SwiftUI?",
            answer1 = "Anzeige von Popups",
            answer2 = "Sortiert Apps",
            answer3 = "Zeigt nur ein Element",
            answer4 = "Zeigt scrollbare Listen von Daten",
            correctAnswer = "answer4",
            phoneJokerHint = "Für scrollbare Datenlisten."
        ),
        Question(
            id = 387,
            difficulty = 10,
            questionText = "Wann wird AsyncImage verwendet?",
            answer1 = "Für asynchrones Laden von Bildern über Netz",
            answer2 = "Bilder lokal gespeichert",
            answer3 = "Bild aus Swift Data laden",
            answer4 = "Animierte Textansichten",
            correctAnswer = "answer1",
            phoneJokerHint = "Für Netzwerkbilder."
        ),

        // Stufe 11 (Sehr schwer)
        Question(
            id = 388,
            difficulty = 11,
            questionText = "Welche Property Wrapper zur Zustandsverwaltung in View?",
            answer1 = "@State",
            answer2 = "@EnvironmentObject",
            answer3 = "@StateObject",
            answer4 = "alle",
            correctAnswer = "answer4",
            phoneJokerHint = "Alle sind für Zustandsverwaltung."
        ),
        Question(
            id = 389,
            difficulty = 11,
            questionText = "Was macht @EnvironmentObject?",
            answer1 = "Text an Konsole",
            answer2 = "Teilt Objekt durch View-Hierarchie",
            answer3 = "API-Authentifizierung",
            answer4 = "Animiert Übergänge",
            correctAnswer = "answer2",
            phoneJokerHint = "Globaler Zugriff auf Objekte."
        ),

        // Stufe 12 (Expertenwissen)
        Question(
            id = 390,
            difficulty = 12,
            questionText = "Was ist der Unterschied zwischen @StateObject und @ObservedObject?",
            answer1 = "@StateObject erstellt, @ObservedObject nutzt extern",
            answer2 = "@StateObject lädt Bilder, @ObservedObject zeigt Texte",
            answer3 = "Kein Unterschied",
            answer4 = "@StateObject für große Daten, @ObservedObject für kleine",
            correctAnswer = "answer1",
            phoneJokerHint = "Besitz vs. Referenz."
        ),
        Question(
            id = 391,
            difficulty = 12,
            questionText = "Wie wird ein View in SwiftUI erstellt?",
            answer1 = "Mit einer Klasse",
            answer2 = "Mit einer Struktur",
            answer3 = "Mit einer Methode",
            answer4 = "Mit einer Schleife",
            correctAnswer = "answer2",
            phoneJokerHint = "Views sind Value Types."
        ),

        // Stufe 13 (Sehr schwer)
        Question(
            id = 392,
            difficulty = 13,
            questionText = "Was passiert bei .onAppear()?",
            answer1 = "View verschwindet",
            answer2 = "View lädt Daten beim Erscheinen",
            answer3 = "View wird geschlossen",
            answer4 = "View wird deaktiviert",
            correctAnswer = "answer2",
            phoneJokerHint = "Lebenszyklus-Methode."
        ),
        Question(
            id = 393,
            difficulty = 13,
            questionText = "Wie werden Daten zwischen Views übergeben?",
            answer1 = "Mit @Binding",
            answer2 = "Mit import",
            answer3 = "Mit for",
            answer4 = "Mit enum",
            correctAnswer = "answer1",
            phoneJokerHint = "Für bidirektionale Daten."
        ),

        // Stufe 14 (Expertenwissen)
        Question(
            id = 394,
            difficulty = 14,
            questionText = "Was bewirkt .clipShape(Circle()) in SwiftUI?",
            answer1 = "Die View wird rund ausgeschnitten",
            answer2 = "Die View wird automatisch animiert",
            answer3 = "Die View wird gelöscht",
            answer4 = "Die View zeigt ein Quadrat an",
            correctAnswer = "answer1",
            phoneJokerHint = "Formt die View."
        ),
        Question(
            id = 395,
            difficulty = 14,
            questionText = "Wofür gibt es das Codable-Protokoll in Swift?",
            answer1 = "Um Schriftarten automatisch zu laden",
            answer2 = "Um Daten in JSON und zurück umzuwandeln",
            answer3 = "Um Netzwerkeinstellungen zu ändern",
            answer4 = "Um mit KI automatisch Code zu generieren",
            correctAnswer = "answer2",
            phoneJokerHint = "Für Serialisierung/Deserialisierung."
        ),

        // Stufe 15 (Millionenfrage)
        Question(
            id = 396,
            difficulty = 15,
            questionText = "Was ist das Client-Server-Modell?",
            answer1 = "Ein System, das ohne Internet automatisch Daten austauscht",
            answer2 = "Ein Modell, um Musik per Bluetooth zu streamen",
            answer3 = "Ein System, bei dem der Client Daten vom Server anfragt",
            answer4 = "Ein Modell, welches nur in Offline-Apps nutzbar ist",
            correctAnswer = "answer3",
            phoneJokerHint = "Grundprinzip der Web-Kommunikation."
        )
    )
}