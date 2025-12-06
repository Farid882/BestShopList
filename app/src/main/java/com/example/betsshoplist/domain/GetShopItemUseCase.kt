package com.example.betsshoplist.domain

class GetShopItemUseCase (val repository: ShopListRepository){
    fun getShopItem(shopItem: ShopItem){
       repository.getShopItem()
    }
}