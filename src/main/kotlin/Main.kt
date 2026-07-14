// Kotlin newsletter application (build variant 3)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Newsletter(val id: Int, val name: String, val archived: String? = null)

fun main() {
    val items = mutableListOf<Newsletter>()
    items.add(Newsletter(1, "first"))

    val first: Newsletter? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
