import java.util.Scanner
fun main(){
    var reader = Scanner(System.`in`)
    print("Enter No 1 : ")
    var n1 = reader.nextFloat()
    print("Enter No 2 : ")
    var n2 = reader.nextFloat()

    println("sum of $n1 and $n2 is ${n1+n2}")
    println("substraction of $n1 and $n2 is ${n1-n2}")
    println("Multiplication of $n1 and $n2 is ${n1*n2}")
    println("Division of $n1 and $n2 is ${n1/n2}")
}