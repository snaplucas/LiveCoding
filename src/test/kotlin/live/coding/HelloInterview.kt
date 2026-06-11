package live.coding

import java.util.Stack
import kotlin.test.Test
import kotlin.text.iterator

class HelloInterview {

    @Test
    fun testing() {
//        println(twoSum(intArrayOf(1, 2, 3, 4, 5), 10))
//        println(maxArea(intArrayOf(1, 8, 6, 2, 5, 4, 8, 3, 7)))
//        moveZeroes(intArrayOf(2,0,4,0,9))
//        println(triangleNumber(intArrayOf(1,2,3,4)))
//        sortColors(intArrayOf(2, 1, 2, 0, 1, 0, 1, 0, 1))
//        println(twoSumUnsorted(intArrayOf(2, 7, 11, 15), 9).contentToString())
//        println(maxSubarraySum(intArrayOf(2, 1, 5, 1, 3, 2), 3))
//        isValidParenthesis("(){({})}")
        println(maxProfit(intArrayOf(7,1,5,3,6,4)))

    }

    fun maxProfit(prices: IntArray): Int {
        if (prices.isEmpty()) {
            return 0
        }

        var minPrice = prices[0]
        var maxProfit = 0

        for (price in prices) {
            minPrice = minOf(minPrice, price)
            maxProfit = maxOf(maxProfit, price - minPrice)
        }

        return maxProfit
    }

    fun isValidParenthesis(s: String): Boolean {
        val stack = Stack<Char>()
        val mapping = mapOf(
            ')' to '(',
            '}' to '{',
            ']' to '['
        )

        for (c in s) {
            if (c in mapping) {
                if (stack.isEmpty() || stack.peek() != mapping[c]) {
                    return false
                }
                stack.pop()
            } else {
                stack.push(c)
            }
        }

        return stack.isEmpty()
    }


    fun maxScore(cards: IntArray, k: Int): Int {
        var total = 0

        for (card in cards) {
            total += card
        }

        if (k == cards.size) {
            return total
        }

        var windowSum = 0
        var maxPoints = 0
        var start = 0

        for (end in cards.indices) {
            windowSum += cards[end]

            if (end - start + 1 == cards.size - k) {
                maxPoints = maxOf(total - windowSum, maxPoints)
                windowSum -= cards[start]
                start++
            }
        }

        return maxPoints
    }

    fun maxSubarraySum(nums: IntArray, k: Int): Int {
        var maxSum = Int.MIN_VALUE
        var windowSum = 0
        var start = 0

        for (end in nums.indices) {
            windowSum += nums[end]

            if (end - start + 1 == k) {
                maxSum = maxOf(maxSum, windowSum)
                windowSum -= nums[start]
                start++
            }
        }
        return maxSum
    }

    fun maxArea(heights: IntArray): Int {
        var left = 0
        var right = heights.size - 1
        var currentMax = 0

        while (left < right) {
            val width = right - left
            val height = minOf(heights[left], heights[right])
            val currentArea = width * height

            currentMax = maxOf(currentMax, currentArea)

            if (heights[left] < heights[right]) {
                left++
            } else {
                right--
            }
        }

        return currentMax
    }

    fun twoSum(nums: IntArray, target: Int): Boolean {
        var left = 0
        var right = nums.size - 1

        while (left < right) {
            if (nums[left] + nums[right] == target) return true
            if (nums[left] + nums[right] < target) {
                left++
            }
            right--
        }
        return false
    }

    fun triangleNumber(nums: IntArray): Int {
        nums.sort()
        var count = 0
        for (i in nums.lastIndex downTo 2) {
            var left = 0
            var right = i - 1

            while (left < right) {
                if (nums[left] + nums[right] > nums[i]) {
                    count += right - left
                    right--
                } else {
                    left++
                }
            }
        }
        return count
    }

    fun moveZeroes(nums: IntArray) {
        var nextNonZero = 0

        for (i in nums.indices) {
            if (nums[i] != 0) {
                val temp = nums[nextNonZero]
                nums[nextNonZero] = nums[i]
                nums[i] = temp
                nextNonZero++
            }
        }
        println(nums.contentToString())
    }

    fun sortColors(nums: IntArray) {
    }

    fun twoSumUnsorted(nums: IntArray, target: Int): IntArray {
        val map = mutableMapOf<Int, Int>()

        for (i in nums.indices) {
            val complement = target - nums[i]

            if (map.containsKey(complement)) {
                return intArrayOf(map[complement]!!, i)
            }

            map[nums[i]] = i
        }

        return intArrayOf(-1, -1)
    }

}