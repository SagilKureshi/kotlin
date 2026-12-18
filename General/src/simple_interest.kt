import java.util.Scanner
fun main(){
    var reader = Scanner(System.`in`)
    print("Enter amount of money : ")
    var p = reader.nextDouble()
    print("Enter Interest Rate : ")
    var r = reader.nextDouble()
    print("Enter Number of year : ")
    var n = reader.nextInt()

    var si = (p*r*n)/100
    println("Your Interest Rate is : $si")
}