package com.example.betsshoplist.domain

class DeleteShopItemUseCase(val repository: ShopListRepository) {
    fun deleteShopItem(shopItem: ShopItem){
        repository.deleteShopItem(shopItem)
    }
}