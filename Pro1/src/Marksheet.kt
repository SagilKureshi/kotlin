package Uni_pract
import java.util.Scanner

fun main(){

    var sc = Scanner(System.`in`)
    println("======== Marksheet  :- ===========")

    print("Enter your name : ")
    var name  = sc.nextLine()

    print("Enter your Roll No.  : ")
    var rollNo = sc.nextInt()

    print("ASP.NET : ")
    var asp = sc.nextInt()

    print("Android :- ")
    var android = sc.nextInt()

    print("Machine Learning : ")
    var ml = sc.nextInt()

    print("Cloud Computing : ")
    var cc = sc.nextInt()


    println("Your name : $name")
    println("Your roll No : $rollNo")
    println("Your aspect : $asp")
    println("Your aspect : $android")
    println("Your aspect : $ml")
    println("Your aspect : $cc")

    var total = asp + android + ml + cc
    var percentage = (total * 2 ) / 4

    println("Total Marks :  $total")
    println("percentage : $percentage")

}