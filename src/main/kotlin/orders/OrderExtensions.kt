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
    // Итерируемся по копии списка (products возвращает toList),
    // чтобы безопасно модифицировать содержимое заказа
    products.forEach { originalProduct ->
        val newPrice = originalProduct.price * (100 - discountPercent) / 100

        val discountedProduct = originalProduct.copy(price = newPrice)

        // Заменяем старый продукт на новый
        removeProductById(originalProduct.id)
        addProduct(discountedProduct)

        // Логируем действие, если логгер передан
        logger?.invoke("Discount applied to product ${originalProduct.id}: old price ${originalProduct.price}, new price $newPrice")
    }
}