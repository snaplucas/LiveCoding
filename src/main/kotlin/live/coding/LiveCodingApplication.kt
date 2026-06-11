package live.coding

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class LiveCodingApplication

fun main(args: Array<String>) {
    runApplication<LiveCodingApplication>(*args)
}
