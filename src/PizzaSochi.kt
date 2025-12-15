class PizzaSochi(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,
    romanPizzaPrice,
    sicilianPizzaPrice,
    tyroleanPizzaPrice
), Sauce{  // ← Два интерфейса через запятую

    // острый соус
    var sauceHotPrice = 0.0
    var sauceHotCount = 0        // количество острого соуса
    //Кетчуп
    var sauceKetchupPrice = 0.0
    var sauceKetchupCount = 0    // количество кетчупа

    // Методы из интерфейсов
    override fun showStatistics() {
        if(clientCount>0)
        {
            super.showStatistics()
            println("\nПродано соусов на сумму: $sumPrice")
            println("Продано напитков на сумму: $sumPrice")
            println("Сумма сделанных скидок: $totalDiscountSum")
            val money =
                ((neapolitanPizzaCount * neapolitanPizzaPrice +
                        romanPizzaCount * romanPizzaPrice +
                        sicilianPizzaCount * sicilianPizzaPrice +
                        tyroleanPizzaCount * tyroleanPizzaPrice) + sumPrice + sauceHotPrice + sauceKetchupPrice) - totalDiscountSum

            println("Всего заработано: $money")

            println("\n--- Статистика по соусам ---")
            println("Острый: $sauceHotCount | Общая стоимость: $sauceHotPrice\nКетчуп: $sauceKetchupCount | Общая стоимость: $sauceKetchupPrice")
            println("--- Статистика по чекам ---")
            val checkPercent = (checkPhotoCount.toDouble() / clientCount) * 100
            val noCheckPercent = 100 - checkPercent
            println("Процент людей, показавших чек: $checkPercent%")
            println("Процент людей, не показавших чек: $noCheckPercent%")

            println("\n--- Статистика по кофе ---")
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

    override fun getSauce() {
        println("Выберите соус:")
        println("1. Острый соус (80 руб)")
        println("2. Кетчуп (100 руб)")
        println("0. Без соуса")

        when (readln()) {
            "1" -> {
                println("Вы выбрали острый соус")
                sauceHotCount++
                sauceHotPrice += 80
            }
            "2" -> {
                println("Вы выбрали кетчуп")
                sauceKetchupCount++
                sauceKetchupPrice += 100
            }
            "0" -> println("Без соуса")
            else -> {println("ERROR")
                drinkSale()
            }
        }
    }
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

    override fun showCheckPhoto() {
        println("У вас есть фотография чека?\n1. Да\n2. Нет")
        if (readln() == "1")
        {
            println("Вам будет скидка 50 рублей с покупки")
            checkPhotoCount++
            totalDiscountSum += 50
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        clientCount++
        lastSelectedPizza = "Неаполитанская"
        println("Спасибо за покупку неаполитанской пиццы в Сочи")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        clientCount++
        lastSelectedPizza = "Римская"
        println("Спасибо за покупку римской пиццы в Сочи")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        clientCount++
        lastSelectedPizza = "Сицилийская"
        println("Спасибо за покупку сицилийской пиццы в Сочи")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        clientCount++
        lastSelectedPizza = "Тирольская"
        println("Спасибо за покупку тирольской пиццы в Сочи")
    }
}
