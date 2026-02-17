package orders

/**
 * Applies a percentage discount to every product in the order.
 *
 * Hint: use [products] to read the current list, [removeProductById] and
 * [addProduct] to replace each product with a discounted copy.
 * Use [Product.copy] to create a new product with a modified price.
 *
 * @param discountPercent discount percentage (e.g. 10 means 10%)
 * @param logger optional callback invoked with a log message for each product
 */
fun Order.applyDiscount(
    discountPercent: Int,
    logger: ((String) -> Unit)? = null
) {
    val currentProducts = products.toList()
    for (product in currentProducts) {
        val discountAmount = (product.price * discountPercent) / 100
        val newPrice = product.price - discountAmount
        val discountedProduct = product.copy(price = newPrice)
        discountedProduct.also {
            logger?.invoke("Discount applied for ${it.name}: ${product.price} -> ${it.price}")
        }
        removeProductById(product.id)
        addProduct(discountedProduct)
    }
}