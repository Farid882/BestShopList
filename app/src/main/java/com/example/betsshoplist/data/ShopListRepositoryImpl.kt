package com.example.betsshoplist.data

import androidx.lifecycle.LiveData
import com.example.betsshoplist.domain.ShopItem
import com.example.betsshoplist.domain.ShopListRepository

object ShopListRepositoryImpl : ShopListRepository {
    private val shopList = mutableListOf<ShopItem>()
    override fun addShopItem(shopItem: ShopItem) {
        TODO("Not yet implemented")
    }

    override fun deleteShopItem(shopItem: ShopItem) {
        TODO("Not yet implemented")
    }

    override fun editeShopItem(shopItem: ShopItem) {
        TODO("Not yet implemented")
    }

    override fun getShopItem(shopItemId: Int) {
        TODO("Not yet implemented")
    }

    override fun getShopList(): LiveData<List<ShopItem>> {
        TODO("Not yet implemented")
    }

}