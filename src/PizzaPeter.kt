class PizzaPeter(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,
    romanPizzaPrice,
    sicilianPizzaPrice,
    tyroleanPizzaPrice
), Drink {


    override fun drinkSale() {

        println("Вы будете кофе?\n1. Да\n2. Нет")
        if (readln() == "1"){
            println("С вас 200 рублей")
            drinkCount++      // сколько раз взяли напиток
            sumPrice+=200
            when (lastSelectedPizza) {
                "Неаполитанская" -> coffeeWithNeapolitan++
                "Римская" -> coffeeWithRoman++
                "Сицилийская" -> coffeeWithSicilian++
                "Тирольская" -> coffeeWithTyrolean++
            }
        }
    }

    override fun showStatistics() {
        if(clientCount>0)
        {
            super.showStatistics()
        println("\nПродано напитков на сумму: $sumPrice")
        val money =
            (neapolitanPizzaCount * neapolitanPizzaPrice +
                    romanPizzaCount * romanPizzaPrice +
                    sicilianPizzaCount * sicilianPizzaPrice +
                    tyroleanPizzaCount * tyroleanPizzaPrice) + sumPrice

        println("Всего заработано: $money")

        val coffeePercent = (drinkCount.toDouble() / clientCount) * 100
        val noCoffeePercent = 100 - coffeePercent
        println("Процент людей, купивших кофе: $coffeePercent%")
        println("Процент людей, отказавшихся от кофе: $noCoffeePercent%")
        println("\n--- Пицца, с которой чаще всего берут кофе ---")
            val maxCoffee = maxOf(coffeeWithNeapolitan, coffeeWithRoman, coffeeWithSicilian, coffeeWithTyrolean)
            if (maxCoffee == 0) {
                println("Кофе не покупали")
            } else {
                when (maxCoffee) {
                    coffeeWithNeapolitan -> {
                        val percent = (coffeeWithNeapolitan.toDouble() / neapolitanPizzaCount) * 100
                        println("Неаполитанская: $coffeeWithNeapolitan раз из $neapolitanPizzaCount ($percent%)")
                    }
                    coffeeWithRoman -> {
                        val percent = (coffeeWithRoman.toDouble() / romanPizzaCount) * 100
                        println("Римская: $coffeeWithRoman раз из $romanPizzaCount ($percent%)")
                    }
                    coffeeWithSicilian -> {
                        val percent = (coffeeWithSicilian.toDouble() / sicilianPizzaCount) * 100
                        println("Сицилийская: $coffeeWithSicilian раз из $sicilianPizzaCount ($percent%)")
                    }
                    coffeeWithTyrolean -> {
                        val percent = (coffeeWithTyrolean.toDouble() / tyroleanPizzaCount) * 100
                        println("Тирольская: $coffeeWithTyrolean раз из $tyroleanPizzaCount ($percent%)")
                    }
                }
            }
        }
        else println("Клиентов не было")
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        clientCount++
        lastSelectedPizza = "Неаполитанская"
        println("Спасибо за покупку неаполитанской пиццы в Санкт-Петербурге")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        clientCount++
        lastSelectedPizza = "Римская"
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        clientCount++
        lastSelectedPizza = "Сицилийская"
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        clientCount++
        lastSelectedPizza = "Тирольская"
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге")
    }
}
