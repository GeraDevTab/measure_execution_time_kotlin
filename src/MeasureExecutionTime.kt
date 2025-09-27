import kotlin.system.measureTimeMillis

fun main() {
    val time = measureTimeMillis {
        Thread.sleep(200)
    }
    println("Time : $time ms")
}