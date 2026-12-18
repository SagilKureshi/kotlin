package Uni_pract

import jdk.internal.org.jline.utils.Colors.s

fun main(){
    var s = 10
    var k = 20

    println("Before Swaping :- ")
    println("S = $s")
    println("K = $k")

    s = s + k
    k = s - k
    s = s - k
    println("After Swaping :- ")
    println("S = $s")
    print("K = $k")

}