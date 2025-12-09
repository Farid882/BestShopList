package com.example.betsshoplist.domain

class GetShopItemUseCase (val repository: ShopListRepository){
    fun getShopItem(shopItemID: Int){
       repository.getShopItem(shopItemID)
    }
}