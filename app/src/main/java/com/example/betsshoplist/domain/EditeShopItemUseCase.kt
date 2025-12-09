package com.example.betsshoplist.domain

class EditeShopItemUseCase(val repository: ShopListRepository) {
    fun editeShopItem(shopItem: ShopItem){
        repository.editeShopItem(shopItem)
    }
}