package com.marvol.shoppinglist.domain.engine

object KeyNormalizer {
    private val STOP_WORDS: Set<String> = setOf(
        // English units & quantities
        "kg", "kilo", "kilos", "kilogram", "kilograms",
        "g", "gr", "gram", "grams",
        "lb", "lbs", "pound", "pounds",
        "oz", "ounce", "ounces",
        "l", "liter", "liters", "litre", "litres", "ml",
        "pack", "packet", "packets", "bottle", "bottles", "box", "boxes",
        "piece", "pieces", "item", "items", "bunch", "bunches",
        // English fillers & verbs
        "some", "of", "a", "an", "the", "buy", "get", "need", "please",

        // Ukrainian units & quantities
        "кг", "кіло", "кілограм", "кілограмів", "кілограма",
        "г", "гр", "грам", "грамів", "грама", "мл",
        "л", "літр", "літрів", "літра",
        "пачка", "пачки", "пачок", "пачку",
        "пляшка", "пляшки", "пляшок", "пляшку",
        "упаковка", "упаковки", "упаковок", "упаковку",
        "коробка", "коробки", "коробок",
        "банка", "банки", "банок", "банку",
        "штук", "штука", "штуки", "шт", "пучок", "пучки",
        // Ukrainian fillers & verbs
        "купити", "будь", "ласка", "треба", "взяти", "купи", "ще", "декілька", "трохи"
    )

    fun normalize(text: String): String {
        if (text.isBlank()) return ""

        val lowercased = text.lowercase()

        val sanitizedBuilder = StringBuilder()
        for (ch in lowercased) {
            if (ch.isLetter() || ch == ' ' || ch == '\'' || ch == '’') {
                sanitizedBuilder.append(ch)
            } else {
                sanitizedBuilder.append(' ')
            }
        }

        val allTokens = sanitizedBuilder.toString()
            .split("\\s+".toRegex())
            .filter { it.isNotBlank() }

        val filteredTokens = allTokens.filter { token ->
            token !in STOP_WORDS
        }

        val finalTokens = if (filteredTokens.isNotEmpty()) filteredTokens else allTokens

        return finalTokens.joinToString(" ")
    }
}
