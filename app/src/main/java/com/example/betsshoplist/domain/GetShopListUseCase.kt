package com.example.betsshoplist.domain

class GetShopListUseCase (val repository: ShopListRepository){
    fun getShopList(){
        return repository.getShopList()
    }
}