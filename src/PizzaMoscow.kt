class PizzaMoscow(
    neapolitanPizzaPrice: Double,
    romanPizzaPrice: Double,
    sicilianPizzaPrice: Double,
    tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice,
    romanPizzaPrice,
    sicilianPizzaPrice,
    tyroleanPizzaPrice
), CheckPhoto{

    override fun showStatistics() {
        if(clientCount>0)
        { super.showStatistics()
        println("\nСумма сделанных скидок: $totalDiscountSum")
        val money =
            (neapolitanPizzaCount * neapolitanPizzaPrice +
                    romanPizzaCount * romanPizzaPrice +
                    sicilianPizzaCount * sicilianPizzaPrice +
                    tyroleanPizzaCount * tyroleanPizzaPrice) - totalDiscountSum

        println("Всего заработано: $money")
        println("\n--- Статистика по чекам ---")
        val checkPercent = (checkPhotoCount.toDouble() / clientCount) * 100
        val noCheckPercent = 100 - checkPercent
        println("Процент людей, показавших чек: $checkPercent%")
        println("Процент людей, не показавших чек: $noCheckPercent%")
        }else println("Клиентов не было")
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
        println("Спасибо за покупку неаполитанской пиццы в Москве")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        clientCount++
        println("Спасибо за покупку римской пиццы в Москве")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        clientCount++
        println("Спасибо за покупку сицилийской пиццы в Москве")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        clientCount++
        println("Спасибо за покупку тирольской пиццы в Москве")
    }
}
