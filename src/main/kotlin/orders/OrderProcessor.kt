package orders

import orders.OrderStatus.*

/**
 * Returns a human-readable description of the order status.
 * Use a `when` expression on [order].status:
 *   - Created  -> "Order {id} is new"
 *   - Paid     -> "Order {id} is paid"
 *   - Cancelled -> "Order {id} is cancelled: {reason}"
 */
fun processOrder(order: Order): String {
    return when (val status = order.status) {

        Created ->
            "Order ${order.id} is new"

        Paid ->
            "Order ${order.id} is paid"

        is Cancelled ->
            "Order ${order.id} is cancelled: ${status.reason}"
    }
}

