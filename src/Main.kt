//Question 01 Function
fun whoAmI(value: Any): String {
    return value::class.simpleName ?: "Unknown Type"
}

//Question 02 Function
fun AreaOfCircle(Radius:Double): Double{
    val pi=3.14159265359
    return pi * Radius * Radius
}

fun Circumference(Radius:Double): Double{
    val pi=3.14159265359
    return pi * Radius * Radius
}

//Question 03 Function
fun greetings(name: String, age: Int) {
    println("Hello $name! You are $age years old.")
    if (age >= 18) {
        println("You are eligible to apply for a driving license.")
    } else {
        println("Sorry, you are not eligible to apply for a driving license.")
    }
}




fun main()
{
    //Quesiton 01
    println("-----------------Q1-----------------")
    println(whoAmI(42))
    println(whoAmI(3.14))
    println(whoAmI("Hello"))
    println(whoAmI(true))
    println(whoAmI(listOf(1, 2, 3)))
    println()

    //Question 02
    println("-----------------Q2-----------------")
    var Radius = 3.6 // i put var so i change the value

    val circumferenceOFcircle = Circumference(Radius)
    val areaOFcircle = AreaOfCircle(Radius)


    println("Radius Of the Circle Is = $Radius")
    println("Area Of The Circle Is = $areaOFcircle")
    println("Circumference of the circle is = $circumferenceOFcircle")

    //Quesiton 03
    println("-----------------Q3-----------------")
    greetings("Kavindu", 20)
    greetings("Nimal", 16)
    println()


    //Question 04
    println("-----------------Q4-----------------")
    val names = arrayOf("Amal", "Kamal", "Sithara", "Dilani", "Nadeesha")
    for ((index, name) in names.withIndex()) {
        println("Index $index: $name")
    }

}