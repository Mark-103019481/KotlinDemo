package com.example.kotlindemo


fun main(args: Array<String>) {
    val c = Counter(name = "counterZero")
    val c1 = Counter(name = "counterOne")
    val counters = listOf(c, c1, c) //array
    printCounters(counters)

    for (x in 1..4) {
        counters[1].increment()
    }
    printCounters(counters)

    for (x in 1 until 7) {
        counters[0].increment()
    }
    printCounters(counters)
}

fun printCounters(counters: List<Counter>) {
    for (c in counters) {
        println("${c.name} is ${c.count}")
    }
    println("-------")
}

class Counter(val name: String) {
    var count = 0

    fun increment() {
        count += 1
    }
}