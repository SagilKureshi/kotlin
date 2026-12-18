import java.util.Scanner
fun main(){
    var reader = Scanner(System.`in`)
    print("Enter number of Days : ")
    var days = reader.nextInt()
    var months = days/30
    val remainingDays = days % 30

    println("$months months and $remainingDays days")
}