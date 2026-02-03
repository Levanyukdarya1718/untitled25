//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val num = intArrayOf(3,5,7,9,11)
    val result = sumArray(num)
    println("Сумма Элементов массива: $result")


    val array = intArrayOf(5,4,6,9,10)
    println("Max number = ${maxOfNumbers(3,7,5,5)}")
    println("Max number = ${maxOfNumbers(16,5,17)}")
    println("Max number = ${maxOfNumbers(-1,-7,-6)}")
    println("Max number = ${maxOfNumbers()}")
}

fun sumArray(numbers: IntArray): Int {
    var sum = 0
    for (i in 0 until numbers.size) {
        sum += numbers[i]
    }
    return sum
}

fun maxOfNumbers(vararg numbers: Int): Int {
    if(numbers.isEmpty())
        return 0
    var max = numbers[0]
    for (i in 1 until numbers.size) {
        if (numbers[i] > max) {
            max = numbers[i]
        }
    }
    return max
}