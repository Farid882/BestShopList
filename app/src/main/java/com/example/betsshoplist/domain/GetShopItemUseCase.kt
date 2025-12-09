package com.example.betsshoplist.domain

class GetShopItemUseCase (private val repository: ShopListRepository){
    fun getShopItem(shopItemId: Int): ShopItem{
       repository.getShopItem(shopItemId)
    }
}