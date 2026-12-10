package Uni_pract

var num1 = 122
var num2 = 122
var num3 = 3

fun main(){
    if(num1>num2 && num1>num3){
        print("$num1 is Maximum")
    }else if(num2>num1 && num2>num3){
        print("$num2 is Maximum")
    }
    else if(num3>num1 && num3>num2){
        print("$num3 is Maximum")
    }else{
        print("one or many numbers has same value")
    }
}