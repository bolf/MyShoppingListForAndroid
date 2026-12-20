package me.blf.myshoppinglist.data.mapper

import me.blf.myshoppinglist.data.local.dto.PurchasingItemDetailsDto
import me.blf.myshoppinglist.data.local.dto.PurchasingWithStoreDto
import me.blf.myshoppinglist.data.local.dto.ShoppingItemWithCategoryDto
import me.blf.myshoppinglist.data.local.entity.PurchasingEntity
import me.blf.myshoppinglist.data.local.entity.PurchasingItemEntity
import me.blf.myshoppinglist.data.local.entity.ShoppingItemCategoryEntity
import me.blf.myshoppinglist.data.local.entity.ShoppingItemEntity
import me.blf.myshoppinglist.data.local.entity.StoreEntity
import me.blf.myshoppinglist.model.Purchasing
import me.blf.myshoppinglist.model.PurchasingItem
import me.blf.myshoppinglist.model.ShoppingItem
import me.blf.myshoppinglist.model.ShoppingItemCategory
import me.blf.myshoppinglist.model.Store

fun StoreEntity.toDomain(): Store = Store(id = id, name = name)

fun Store.toEntity(): StoreEntity = StoreEntity(id = id, name = name)

fun ShoppingItemCategoryEntity.toDomain(): ShoppingItemCategory =
    ShoppingItemCategory(id = id, name = name, order = order)

fun ShoppingItemCategory.toEntity(): ShoppingItemCategoryEntity =
    ShoppingItemCategoryEntity(id = id, name = name, order = order)

fun ShoppingItemWithCategoryDto.toDomain(): ShoppingItem =
    ShoppingItem(id = id, name = name,
        category = ShoppingItemCategory(id = categoryId, name = categoryName, order = categoryOrder))

fun ShoppingItem.toEntity(): ShoppingItemEntity = ShoppingItemEntity(id = id, name = name,
    categoryId = category.id)

fun PurchasingItemDetailsDto.toDomain(): PurchasingItem = PurchasingItem(id = id,
    purchasing = Purchasing(id = purchasingId, store = Store(id = storeId, name = storeName),
        date = date, done = done), shoppingItem = ShoppingItem(id = shoppingItemId,
        name = shoppingItemName, category = ShoppingItemCategory(id = shoppingItemCategoryId,
            name = shoppingItemCategoryName, order = shoppingItemCategoryOrder)),
    plannedQuantity = plannedQuantity, actualQuantity = actualQuantity, price = price,
    fulfilmentState = fulfilmentState)

fun PurchasingItem.toEntity(): PurchasingItemEntity = PurchasingItemEntity(id = id,
purchasingId = purchasing.id, shoppingItemId = shoppingItem.id, plannedQuantity = plannedQuantity,
actualQuantity = actualQuantity, price = price, fulfilmentState = fulfilmentState)

fun Purchasing.toEntity(): PurchasingEntity = PurchasingEntity(id = id, storeId = store.id,
    date = date, done = done, comment = comment, manualTotal = manualTotal)

fun PurchasingWithStoreDto.toDomain(): Purchasing = Purchasing(id = id, store = Store(id = storeId,
    name = storeName), date = date, done = done, comment = comment, manualTotal = manualTotal,
    itemsCount = itemsCount, autoTotal = autoTotal)

