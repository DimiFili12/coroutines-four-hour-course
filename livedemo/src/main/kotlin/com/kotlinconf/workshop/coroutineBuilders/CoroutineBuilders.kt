package com.kotlinconf.workshop.coroutineBuilders

import com.kotlinconf.workshop.network.WorkshopServiceImpl
import kotlinx.coroutines.coroutineScope

val service = WorkshopServiceImpl()

suspend fun main() {
    // coroutineScope examples
    coroutineScope {
        // launch()
        /*
        val job : Job = launch {
            delay(200.milliseconds)
            log(service.networkCall())
        }
        val job2 : Job = launch {
            delay(200.milliseconds)
            log(service.anotherNetworkCall())
        }
        delay(100.milliseconds)
        job.cancel()
        log("Continuing...")
        */

        // async()
        /*
        val userID: Deferred<UserID> = async(CoroutineName("LoginCoroutine")) { service.login("user", "1234") }
        val shopInfo: Deferred<ShopInfo> = async(CoroutineName("LoadShopInfoCoroutine")) { service.loadShopInfo() }
        val orders: List<Order> = service.loadOrders(
            userId = userID.await(),
            shopInfo = shopInfo.await()
        )
        log(orders)
        */
    }

}