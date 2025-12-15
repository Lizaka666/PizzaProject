import kotlin.system.exitProcess

fun main() {
    val pizzaPeter = PizzaPeter(
        neapolitanPizzaPrice = 175.0,
        romanPizzaPrice = 241.5,
        sicilianPizzaPrice = 167.5,
        tyroleanPizzaPrice = 215.0

    )
    val pizzaSochi = PizzaSochi(
        neapolitanPizzaPrice = 200.0,
        romanPizzaPrice = 230.5,
        sicilianPizzaPrice = 300.5,
        tyroleanPizzaPrice = 500.0
    )
    val pizzaMoscow = PizzaMoscow(
        neapolitanPizzaPrice = 215.0,
        romanPizzaPrice = 250.5,
        sicilianPizzaPrice = 180.5,
        tyroleanPizzaPrice = 240.0
    )
    var currentPizzaCity: PizzaCity
    while (true) {
    println("Добрый день! Выберите город")
    println("1. Москва\n2. Санкт-Петербург\n3. Сочи\n\n0. Выход")

    currentPizzaCity = when (readln()) {
        "1" -> pizzaMoscow
        "2" -> pizzaPeter
        "3" -> pizzaSochi
        "0" -> {
            println("Bye")
            break
        }
        else -> {
            println("ERROR")
            continue
        }
    }
    println("Выберите пиццу:")
    println("1. Неаполитанская пицца\n2. Римская пицца\n3. Сицилийская пицца\n4. Тирольская пицца\n\n0. Показать статистику"
    )
        selectPizza(currentPizzaCity)
    }
}

private fun selectPizza(currentPizzaCity: PizzaCity) {
    when (readln()) {
        "1" -> {
            currentPizzaCity.neapolitanPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "2" -> {
            currentPizzaCity.romanPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "3" -> {
            currentPizzaCity.sicilianPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "4" -> {
            currentPizzaCity.tyroleanPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "0" -> currentPizzaCity.showStatistics()
        else -> {
            println("ERROR")
            exitProcess(status = 1)
        }
    }
}

fun selectAddService(currentPizzaCity: PizzaCity) {
    when (currentPizzaCity) {
        is Sauce -> {currentPizzaCity.getSauce()
            currentPizzaCity.showCheckPhoto()
            currentPizzaCity.drinkSale()}
        is CheckPhoto -> currentPizzaCity.showCheckPhoto()
        is Drink -> currentPizzaCity.drinkSale()


    }
}

