abstract class PizzaCity(
    val neapolitanPizzaPrice: Double,
    val romanPizzaPrice: Double,
    val sicilianPizzaPrice: Double,
    val tyroleanPizzaPrice: Double,
) {

    var clientCount = 0 //кол-во клиентов
    var neapolitanPizzaCount = 0
    var romanPizzaCount = 0
    var sicilianPizzaCount = 0
    var tyroleanPizzaCount = 0
    //питер
    var drinkCount = 0        // сколько раз взяли напиток
    var sumPrice = 0.0          // сумма за кофе
    //москва
    var checkPhotoCount = 0        // сколько раз показали чек
    var totalDiscountSum = 0.0     // общая сумма скидок

    var lastSelectedPizza = ""  // Запомним последний выбор

    var coffeeWithNeapolitan = 0
    var coffeeWithRoman = 0
    var coffeeWithSicilian = 0
    var coffeeWithTyrolean = 0

    abstract fun neapolitanPizzaSale()
    abstract fun romanPizzaSale()
    abstract fun sicilianPizzaSale()
    abstract fun tyroleanPizzaSale()
    open fun showStatistics() {
        println("--- Общая статистика по пицце ---")
        println("Продано сицилийской пиццы: $sicilianPizzaCount")
        println("Продано неаполитанской пиццы: $neapolitanPizzaCount")
        println("Продано римской пиццы: $romanPizzaCount")
        println("Продано тирольской пиццы: $tyroleanPizzaCount")
    }


}
