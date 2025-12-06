package com.example.betsshoplist.domain

interface ShopListRepository {
    fun addShopItem()
    fun deleteShopItem()
    fun editeShopItem()
    fun getShopItem()
    fun getShopList()
}