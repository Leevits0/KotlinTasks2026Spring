package fractionAssignment

import kotlin.math.abs

class Fraction(numerator: Int,
               denominator: Int,
               private val sign: Int = 1
) : Comparable<Fraction> {

    val numerator: Int
    val denominator: Int
    private val sgn: Int  // normalized sign: -1 or +1

    init {
        require(denominator != 0) { "Denominator cannot be zero" }
        require(sign == 1 || sign == -1) { "Sign must be either 1 or -1" }

        var n = numerator
        var d = denominator
        var s = sign

        // push negativity into sign
        if (n < 0) { n = -n; s *= -1}
        if (d < 0) { d = -d; s *= -1}


        val g = gcd(n, d)
        n /= g
        d /= g
        this.numerator = n
        this.denominator = d
        this.sgn = if (n == 0) 1 else s // keep zero positive
    }



    override fun toString(): String {
    return if (sgn < 0) "-$numerator/$denominator" else "$numerator/$denominator"}




    override fun compareTo(other: Fraction): Int {
        val left = this.sgn.toLong() * this.numerator.toLong() * other.denominator.toLong()
        val right = other.sgn.toLong() * other.numerator.toLong() * this.denominator.toLong()
            return when {
                left > right -> 1
                left < right -> -1
                else -> 0
            }
}
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Fraction) return false
        return numerator == other.numerator &&
                denominator == other.denominator &&
                sgn == other.sgn
    }

    override fun hashCode(): Int {
        var result = numerator
        result = 31 * result + denominator
        result = 31 * result + sgn
        return result
    }



    private fun gcd(a: Int, b: Int): Int {
    var x = abs(a)
    var y = abs(b)
    while (y != 0) {
        val t = x % y
        x = y
        y = t
    }
    return if ( x == 0) 1 else x
}

    fun add(other: Fraction): Fraction = this + other


    fun mult(other: Fraction): Fraction = this * other

    operator fun times(other: Fraction): Fraction {
        val num = (this.sgn.toLong() * this.numerator.toLong()) *
                (other.sgn.toLong() * other.numerator.toLong())
        val den = this.denominator.toLong() * other.denominator.toLong()

        val s = if (num < 0) -1 else 1
        val nAbs = kotlin.math.abs(num)

        return Fraction(nAbs.toInt(), den.toInt(), s)
    }




    operator fun div(other: Fraction): Fraction {
        require(other.numerator != 0) { "Division by zero fraction" }

        val num = (this.sgn.toLong() * this.numerator.toLong()) * other.denominator.toLong()
        val den = this.denominator.toLong() * (other.sgn.toLong() * other.numerator.toLong())

        val s = if (num < 0) -1 else 1
        val nAbs = kotlin.math.abs(num)

        return Fraction(nAbs.toInt(), den.toInt(), s)
    }

    operator fun plus(other: Fraction): Fraction {
    val a = this.sgn.toLong() * this.numerator.toLong()
    val b = this.denominator.toLong()
    val c = other.sgn.toLong() * other.numerator.toLong()
    val d = other.denominator.toLong()

    val num = a * d + c * b
    val den = b * d

    // Determine sign and keep numerator positive for constructor
    val s = if (num < 0 ) -1 else 1
    val nAbs = kotlin.math.abs(num)

    return Fraction(nAbs.toInt(), den.toInt(), s)
}

    operator fun minus(other: Fraction): Fraction {
    return this + other.negate()
}

    operator fun unaryMinus(): Fraction = this.negate()


    fun subtr(other: Fraction): Fraction = this - other

    fun negate(): Fraction {
    return Fraction(this.numerator, this.denominator, -this.sgn)
}





}
