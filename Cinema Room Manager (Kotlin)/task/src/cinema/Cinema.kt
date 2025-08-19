package cinema

fun displayCinema(cinema:Array<Array<Char>>) {
    if (cinema.isEmpty() || cinema[0].isEmpty()) return

    println("\nCinema:")
    for (i in -1..<cinema.size) {
        for (j in -1..<cinema[0].size) {
            if (i == -1 && j == -1) {
                print("  ")
            }
            else if (j == -1) {
                print("${i+1} ")
            }
            else if (i == -1) {
                print("${j+1} ")
            }
            else {
                print("${cinema[i][j]} ")
            }
        }
        println()
    }
}

fun updateCinema(cinema:Array<Array<Char>>, row: Int, seat: Int) {
    cinema[row - 1][seat - 1] = 'B'
}

fun createCinema(r: Int, s: Int): Array<Array<Char>> {
    return Array(r) { Array(s) { 'S' } }
}

fun calcPrice(rows:Int, seats:Int, row:Int) :Int {
    return if (rows*seats <=  60) 10 else if (row > rows / 2) 8 else 10
}

fun displayMenu() {
    println()
    println("""
        1. Show the seats
        2. Buy a ticket
        3. Statistics
        0. Exit
    """.trimIndent())
    println()
}

fun statistics(cinema:Array<Array<Char>>) {
    val rows = cinema.size
    val seats = cinema[0].size
    val tSeats = rows * seats

    val boughtTickets = getBookedSeats(cinema)
    val percentage = (boughtTickets.toDouble() / tSeats) * 100
    val cIncome = getCurrentIncome(cinema)
    val tIncome = if (tSeats <=  60) tSeats * 10 else rows / 2 * seats * 10 + (rows - rows / 2) * seats * 8

    val formatPercentage = "%.2f".format(percentage)
    println("Number of purchased tickets: $boughtTickets")
    println("Percentage: $formatPercentage%")
    println("Current income: $$cIncome")
    println("Total income: $$tIncome")
}

fun getBookedSeats(cinema:Array<Array<Char>>) : Int {
    var booked = 0
    for (r in cinema.indices) {
        for (s in cinema[r].indices) {
            if (cinema[r][s] == 'B') booked++
        }
    }
    return booked
}

fun getCurrentIncome(cinema: Array<Array<Char>>) : Int {
    var income = 0

    for (r in cinema.indices) {
        for (s in cinema[r].indices) {
            if (cinema[r][s] == 'B') income += calcPrice(cinema.size, cinema[0].size, r+1)
        }
    }
    return income
}

fun main() {
    println("Enter the number of rows:")
    val rows = readln().toInt()

    println("Enter the number of seats in each row:")
    val seats = readln().toInt()

    val cinema = createCinema(rows, seats)

    while (true) {
        displayMenu()
        val choice = readln().toInt()

        when (choice) {
            0 -> break
            1 -> {
                displayCinema(cinema)
                continue
            }
            2 -> {
                while (true) {
                    println("\nEnter a row number:")
                    val row = readln().toInt()

                    println("Enter a seat number in that row:")
                    val seat = readln().toInt()

                    if (row !in 1..rows || seat !in 1..seats) {
                        println("\nWrong input!")
                        continue
                    }

                    if (cinema[row - 1][seat - 1] == 'B') {
                        println("\nThat ticket has already been purchased!")
                        continue
                    }

                    val price = calcPrice(rows, seats, row)
                    println("\nTicket price: \$$price")
                    updateCinema(cinema, row, seat)
                    break
                }
            }
            3 -> statistics(cinema)
        }
    }
}