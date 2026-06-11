package live.coding

import kotlin.math.abs
import kotlin.test.Test
import kotlin.text.iterator

@Suppress("unused")
class ProblemSolving {

    @Test
    fun testing() {
//        migratoryBirds(arrayOf(1, 4, 4, 4, 5, 3, 1, 1))
//        println(sockMerchant(9, arrayOf(10, 20, 20, 10, 10, 30, 50, 10, 20)))
//        println(pageCount(5, 4))
    }

    fun compareTriplets(alice: Array<Int>, bob: Array<Int>): Array<Int> {
        val alicePoints = alice.zip(bob).count { it.first > it.second }
        val bobPoints = bob.zip(alice).count { it.first > it.second }
        return arrayOf(alicePoints, bobPoints)
    }

    fun diagonalDifference(matrix: Array<Array<Int>>): Int {
        var total = 0
        for (i in matrix.indices) {
            total += matrix[i][i]
        }

        var total2 = 0
        val reversedMatrix = matrix.reversed()
        for (i in reversedMatrix.indices) {
            total2 += reversedMatrix[i][i]
        }
        return abs(total - total2)
    }

    fun diagonalDifference_v2(matrix: Array<Array<Int>>) =
        abs(matrix.indices.sumOf { i -> matrix[i][i] } - matrix.reversed().indices.sumOf { i -> matrix.reversed()[i][i] })

    fun plusMinus(arr: Array<Int>) {
        val floatArray = arr.map { it.toFloat() }.toFloatArray()
        val floatSize = floatArray.size.toFloat()
        val positive = floatArray.count { it > 0 } / floatSize
        val negative = floatArray.count { it < 0 } / floatSize
        val zero = floatArray.count { it == 0f } / floatSize

        println(positive)
        println(negative)
        println(zero)
    }

    fun staircase(n: Int) {
        for (i in 1..n) {
            println(" ".repeat(n - i) + "#".repeat(i))
        }
    }

    fun miniMaxSum(arr: Array<Int>) {
        val longArray = arr.map { it.toLong() }
        val min = longArray.sorted().dropLast(1).sum()
        val max = longArray.sorted().reversed().dropLast(1).sum()
        println("$min $max")
    }

    fun miniMaxSum_v2(arr: Array<Int>) {
        val longs = arr.map { it.toLong() }
        val total = longs.sum()
        val min = longs.minOrNull()!!
        val max = longs.maxOrNull()!!

        println("${total - max} ${total - min}")
    }

    fun birthdayCakeCandles(candles: Array<Int>): Int {
        val max = candles.maxOrNull()
        return candles.count { it == max }
    }

    fun birthdayCakeCandles_v2(candles: Array<Int>): Int =
        candles.maxOrNull()?.let { max -> candles.count { it == max } } ?: 0

    fun gradingStudents(grades: Array<Int>): Array<Int> {
        return grades.map { grade ->
            if (grade < 38) {
                grade
            } else {
                when {
                    (grade + 1) % 5 == 0 -> grade + 1
                    (grade + 2) % 5 == 0 -> grade + 2
                    else -> grade
                }
            }
        }.toTypedArray()
    }

    fun gradingStudents_v2(grades: List<Int>): List<Int> =
        grades.map { grade -> if (grade >= 38 && (5 - grade % 5) < 3) grade + (5 - grade % 5) else grade }

    fun countApplesAndOranges(s: Int, t: Int, a: Int, b: Int, apples: Array<Int>, oranges: Array<Int>) {
        println(apples.map { it + a }.count { it in s..t })
        println(oranges.map { it + b }.count { it in s..t })
    }

    fun kangaroo(x1: Int, v1: Int, x2: Int, v2: Int): String {
        if (v2 >= v1) {
            return "NO"
        }
        return if ((x2 - x1) % (v1 - v2) == 0) "YES" else "NO"
    }

    fun getTotalX(a: Array<Int>, b: Array<Int>): Int {
        var count = 0
        for (number in 1..100) {
            if (a.all { number % it == 0 } && b.all { it % number == 0 }) {
                count++
            }
        }
        return count
    }

    fun getTotal_v2(a: Array<Int>, b: Array<Int>) =
        (1..100).toList().count { number -> a.all { number % it == 0 } && b.all { it % number == 0 } }

    fun breakingRecords(scores: Array<Int>): Array<Int> {
        var recordMax = scores.first()
        var recordMin = scores.first()
        var maxTotal = 0
        var minTotal = 0
        for (score in scores) {
            if (score > recordMax) {
                recordMax = score
                maxTotal++
            }
            if (score < recordMin) {
                recordMin = score
                minTotal++
            }
        }

        return arrayOf(maxTotal, minTotal)
    }

    fun birthday(s: Array<Int>, d: Int, m: Int): Int {
        var count = 0
        for (i in s.indices) {
            if (s.drop(i).take(m).sum() == d) {
                count++
            }
        }
        return count
    }

    fun birthday_v2(s: Array<Int>, d: Int, m: Int) = s.indices.count { i -> s.drop(i).take(m).sum() == d }

    fun countResponseTimeRegressions(responseTimes: Array<Int>): Int {
        var acc = 0
        for (i in responseTimes.indices) {
            if (responseTimes[i] > responseTimes.take(i).average()) {
                acc++
            }
        }
        return acc
    }

    fun countResponseTimeRegressions_v2(responseTimes: Array<Int>): Int {
        return responseTimes.indices.count { i ->
            i > 0 && responseTimes[i] > responseTimes.take(i).average()
        }
    }

    fun isAlphabeticPalindrome(code: String): Boolean {
        val codeAsList = code.toList().map { it.lowercaseChar() }.filter { it.isLetter() }
        return codeAsList == codeAsList.reversed()
    }

    fun divisibleSumPairs(n: Int, k: Int, list: Array<Int>): Int {
        val pairs = list.flatMapIndexed { i, a -> list.drop(i + 1).map { b -> a to b } }
        return pairs.count { (it.first + it.second) % k == 0 }
    }

    fun migratoryBirds(arr: Array<Int>) = arr.sorted().groupingBy { it }.eachCount().maxBy { it.value }.key

    // TODO:
    fun bonAppetit(bill: Array<Int>, k: Int, b: Int) {
    }

    fun sockMerchant(n: Int, ar: Array<Int>): Int {
        return ar.groupingBy { it }
            .eachCount()
            .map { it.value / 2 }
            .sumOf { it }
    }

    fun pageCount(numberOfPages: Int, page: Int): Int {
        return (page / 2).coerceAtMost(numberOfPages / 2 - page / 2)
    }

    fun countingValleys(steps: Int, path: String): Int {
        return 0
    }

    // TODO: fix
    fun maxDistinctSubstringLengthInSessions(sessionString: String): Int {
        var count = 0
        val list = mutableListOf<Char>()
        for (char in sessionString.filter { it.isLetter() }) {
            if (!list.contains(char) && list.size > count) {
                list.add(char)
                if (list.size > count) {
                    count++
                }
            } else {
                list.clear()
                if (list.size > count) {
                    count = list.size
                }
            }
        }
        return count
    }

}