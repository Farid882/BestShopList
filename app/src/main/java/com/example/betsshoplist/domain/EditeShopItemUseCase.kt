package com.example.betsshoplist.domain

class EditeShopItemUseCase(val repository: ShopListRepository) {
    fun editeShopItem(shopItemId:Int){
        repository.editeShopItem()
    }
}