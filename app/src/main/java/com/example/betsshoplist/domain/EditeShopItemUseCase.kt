package com.example.betsshoplist.domain

class EditeShopItemUseCase(private val repository: ShopListRepository) {
    fun editeShopItem(shopItem: ShopItem){
        repository.editeShopItem(shopItem)
    }
}