import java.io.File
import java.nio.charset.Charset
fun main(){
    val input = "src/main/resources/input.txt"

    val file = File(input)
    val lines: List<String> = file.readLines(Charset.defaultCharset())
    var currentNum = 50
    var count = 0

    for (lines in lines){
        val dir = lines.first()
        val num = lines.substring(1).toInt()
        when(dir){
            'L' -> {
                println("$currentNum-$num = ${currentNum - num}")
                currentNum -= num
                if (currentNum < 0){
                    while(true){
                        if(currentNum in 1..100)break
                        currentNum += 100

                    }
                    println("underflow: $currentNum")

                }
            }
            'R' -> {
                println("$currentNum+$num = ${currentNum + num}")
                currentNum += num
                if (currentNum > 100) {
                    while (true) {
                        if (currentNum in 1..100) break
                        currentNum -= 100

                    }
                    println("overflow: $currentNum")
                }
            }
        }
        if(currentNum == 0 || currentNum == 100){
            count++
            println("count incresed: " + count)
        }


    }
    println("count: $count")
}

