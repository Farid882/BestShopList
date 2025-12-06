package com.example.betsshoplist.domain

class AddShopItemUseCase (val repository: ShopListRepository){
    fun addShopItem(shopItem: ShopItem){
        repository.addShopItem()
    }
}
