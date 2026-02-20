package orders

class Order(
    val id: Int,
) : PriceCalculator {

    private val _products: MutableList<Product> = mutableListOf()

    /** Read-only view of products in the order. */
    val products: List<Product> get() = _products.toList()

    var status: OrderStatus = OrderStatus.Created
        private set

    fun addProduct(product: Product?) = product?.let { _products.add(product) }

    fun removeProductById(productId: Int) {
        _products.removeAll { it.id == productId }
    }

    override fun calculateTotal(): Int {
        return _products.sumOf { it.price }
    }

    fun pay() {
        check(_products.isEmpty()) { "Can't pay empty order" }

        status = OrderStatus.Paid
    }

    fun cancel(reason: String?) {
        status = OrderStatus.Cancelled(reason ?: "Unknown reason")
    }
}
