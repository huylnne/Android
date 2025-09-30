import kotlin.math.abs

class Fraction(var numerator: Int, var denominator: Int) {

    fun input() {
        do {
            print("Enter numerator: ")
            numerator = readLine()!!.toInt()
            print("Enter denominator (not 0): ")
            denominator = readLine()!!.toInt()
            if (denominator == 0) {
                println("Denominator cannot be 0, please re-enter!")
            }
        } while (denominator == 0)
    }

    fun printFraction() {
        println("$numerator/$denominator")
    }

    fun simplify() {
        val g = gcd(abs(numerator), abs(denominator))
        numerator /= g
        denominator /= g
        if (denominator < 0) {
            numerator = -numerator
            denominator = -denominator
        }
    }

    fun compare(other: Fraction): Int {
        val left = this.numerator * other.denominator
        val right = other.numerator * this.denominator
        return left.compareTo(right)
    }

    fun add(other: Fraction): Fraction {
        val newNum = this.numerator * other.denominator + other.numerator * this.denominator
        val newDen = this.denominator * other.denominator
        val result = Fraction(newNum, newDen)
        result.simplify()
        return result
    }

    private fun gcd(a: Int, b: Int): Int {
        return if (b == 0) a else gcd(b, a % b)
    }
}

fun main() {
    print("Enter number of fractions: ")
    val n = readLine()!!.toInt()

    val arr = Array(n) { Fraction(1, 1) }

    for (i in arr.indices) {
        println("Enter fraction ${i + 1}:")
        arr[i] = Fraction(1, 1)
        arr[i].input()
    }

    println("\nFractions entered:")
    arr.forEach { it.printFraction() }

    println("\nFractions simplified:")
    arr.forEach {
        it.simplify()
        it.printFraction()
    }

    var sum = Fraction(0, 1)
    for (f in arr) {
        sum = sum.add(f)
    }
    println("\nSum of fractions = ")
    sum.printFraction()

    var max = arr[0]
    for (f in arr) {
        if (f.compare(max) > 0) {
            max = f
        }
    }
    print("\nMax fraction is: ")
    max.printFraction()

    arr.sortWith(Comparator { a, b -> b.compare(a) })
    println("\nFractions sorted descending:")
    arr.forEach { it.printFraction() }
}
