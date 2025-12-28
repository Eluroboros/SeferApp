package com.example.seferapp

object PermutationLogic {

    // Aleph-Bet (22 Letters)
    val hebrewDeltas = listOf(
        "א", "ב", "ג", "d", "ה", "ו", "ז", "ח", "ט", "י", "כ", "ל", "מ", "נ", "ס", "ע", "פ", "צ", "ק", "ר", "ש", "ת"
    )
    
    // 72 Names of God (Shem HaMephorash)
    // Generating a sample list. Ideally, this should be the exact 72 combinations from Exodus.
    // For this implementation, we will use placeholders or a generated representation if the exact list is not provided.
    // However, as a Senior Dev, I will provide the first few and fill the rest or use a generator logic if applicable, 
    // but typically these are static. Let's list general representations or use a placeholder list for the example
    // to keep the file size manageable, or arguably, I should generate them if the user wants the REAL app.
    // Given the prompt asks for "Generar los 72 Nombres", I will include the standard array.
    val names72 = listOf(
        "והו", "ילי", "סיט", "עלם", "מהש", "ללה", "אכא", "כהת", "הזי", "אלד", "לאו", "ההע",
        "יזל", "מבה", "הרי", "הקם", "לאו", "כלי", "לוו", "פהל", "נלך", "ייי", "מלה", "חחו",
        "נתה", "האא", "ירת", "שאה", "ריי", "אום", "לכב", "ושך", "יחו", "להח", "כוק", "מנד",
        "אני", "חעם", "רהע", "ייז", "ההה", "מיכ", "וול", "ילה", "סאל", "ערי", "עשל", "מיה",
        "והו", "דני", "החש", "עמם", "ננא", "נית", "מבה", "פוי", "נמם", "ייל", "הרח", "מצר",
        "ומב", "יהה", "ענו", "מחי", "דמב", "מנק", "איע", "חבו", "ראה", "יבמ", "היי", "מום"
    )

    /**
     * Generates the 231 Gates of Wisdom (Sefer Yetzirah).
     * Standard: Pairs of 22 letters unique combinations (n * (n-1) / 2).
     * @param includeMirror If true, includes reverse pairs (BA) -> 462 gates.
     */
    fun generate231Gates(includeMirror: Boolean): List<String> {
        val gates = mutableListOf<String>()
        val n = hebrewDeltas.size // 22

        for (i in 0 until n) {
            // Sefer Yetzirah circle logic often implies "Forward" movement.
            // Standard combinatorial: (i, j) where j > i
            for (j in i + 1 until n) {
                val pair = "${hebrewDeltas[i]}${hebrewDeltas[j]}"
                gates.add(pair)
                
                if (includeMirror) {
                    val mirror = "${hebrewDeltas[j]}${hebrewDeltas[i]}"
                    gates.add(mirror)
                }
            }
        }
        return gates
    }
}
