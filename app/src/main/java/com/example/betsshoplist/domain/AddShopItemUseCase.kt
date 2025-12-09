package com.example.betsshoplist.domain

class AddShopItemUseCase (private val repository: ShopListRepository){
    fun addShopItem(shopItem: ShopItem){
        repository.addShopItem(shopItem)
    }
}
