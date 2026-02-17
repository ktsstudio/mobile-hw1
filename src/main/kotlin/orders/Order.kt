package orders

class Order(
    val id: Int
) : PriceCalculator {

    private val _products: MutableList<Product> = mutableListOf()

    /** Read-only view of products in the order. */
    val products: List<Product> get() = _products.toList()

    var status: OrderStatus = OrderStatus.Created
        private set

    /**
     * Adds a product to the order.
     * If the product is null, it should be ignored.
     */
    fun addProduct(product: Product?) {
        product?.let {
            _products.add(it)
        }
        // TODO: add product to _products, ignore null
    }

    /**
     * Removes the first product matching [productId].
     */
    fun removeProductById(productId: Int) {
        _products.removeIf { it.id == productId }
        // TODO: remove product from _products by id
    }

    /**
     * Returns the total price of all products in the order.
     */
    override fun calculateTotal(): Int {
        return  _products.sumOf { it.price }
    }

    /**
     * Marks the order as paid.
     * Throws [IllegalStateException] if the order has no products.
     */
    fun pay() {
        if(products.isNotEmpty()){
            status = OrderStatus.Paid
        }
        else{
            throw IllegalStateException("Order has no products")
        }
        // TODO: throw if _products is empty, otherwise set status to Paid
    }

    /**
     * Cancels the order with the given reason.
     * If [reason] is null, use "Unknown reason".
     */
    fun cancel(reason: String?) {
        status = OrderStatus.Cancelled(reason = reason ?: "Unknown reason")
        // TODO: set status to Cancelled with reason (default "Unknown reason" if null)
    }
}
