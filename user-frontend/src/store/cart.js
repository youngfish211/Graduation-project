import { defineStore } from 'pinia'
import {
  API,
  fetchBy,
  fetchById,
  createOne,
  updateOne,
  removeOne
} from '@/api'
import { useUserStore } from '@/store/user'

// 会话内缓存，减少重复请求
const skuCache = new Map()
const productCache = new Map()

async function getSku(id) {
  if (!id) return null
  if (skuCache.has(id)) return skuCache.get(id)
  try {
    const sku = await fetchById(API.productSku, id)
    skuCache.set(id, sku)
    return sku
  } catch (e) {
    skuCache.set(id, null)
    return null
  }
}

async function getProduct(id) {
  if (!id) return null
  if (productCache.has(id)) return productCache.get(id)
  try {
    const p = await fetchById(API.product, id)
    productCache.set(id, p)
    return p
  } catch (e) {
    productCache.set(id, null)
    return null
  }
}

/**
 * 购物车：数据以后端 cart / cart_item 表为准。
 */
export const useCartStore = defineStore('cart', {
  state: () => ({
    cartId: null,
    items: [],
    loading: false
  }),

  getters: {
    count: (s) => s.items.reduce((sum, it) => sum + (Number(it.quantity) || 0), 0),
    selectedItems: (s) => s.items.filter((it) => it.selected === 1 || it.selected === true),
    isEmpty: (s) => s.items.length === 0
  },

  actions: {
    /** 获取或创建当前用户购物车 */
    async ensureCart() {
      const userStore = useUserStore()
      if (!userStore.isLogin) return null
      if (this.cartId) return this.cartId
      const carts = await fetchBy(API.cart, 'list-by-user-id', { userId: userStore.userId })
      if (Array.isArray(carts) && carts.length) {
        this.cartId = carts[0].id
      } else {
        await createOne(API.cart, { userId: userStore.userId })
        const again = await fetchBy(API.cart, 'list-by-user-id', { userId: userStore.userId })
        this.cartId = Array.isArray(again) && again.length ? again[0].id : null
      }
      return this.cartId
    },

    /** 加载并补全购物车条目（含 SKU 与商品信息） */
    async load() {
      const userStore = useUserStore()
      if (!userStore.isLogin) {
        this.items = []
        return []
      }
      this.loading = true
      try {
        const cartId = await this.ensureCart()
        if (!cartId) {
          this.items = []
          return []
        }
        const rows = await fetchBy(API.cartItem, 'list-by-cart-id', { cartId })
        const list = Array.isArray(rows) ? rows : []
        const enriched = []
        for (const row of list) {
          const sku = await getSku(row.skuId)
          const product = sku ? await getProduct(sku.productId) : null
          enriched.push({ ...row, sku, product })
        }
        this.items = enriched
        return enriched
      } finally {
        this.loading = false
      }
    },

    /** 加入购物车（同 SKU 叠加数量） */
    async add(skuId, quantity = 1) {
      const cartId = await this.ensureCart()
      if (!cartId) throw new Error('未登录')
      const rows = await fetchBy(API.cartItem, 'list-by-cart-id', { cartId })
      const exist = (Array.isArray(rows) ? rows : []).find((r) => r.skuId === skuId)
      if (exist) {
        await updateOne(API.cartItem, {
          ...exist,
          quantity: (Number(exist.quantity) || 0) + Number(quantity)
        })
      } else {
        await createOne(API.cartItem, {
          cartId,
          skuId,
          quantity: Number(quantity),
          selected: 1
        })
      }
      await this.load()
    },

    async setQuantity(itemId, quantity) {
      const item = this.items.find((it) => it.id === itemId)
      if (!item) return
      const qty = Math.max(1, Number(quantity) || 1)
      await updateOne(API.cartItem, { ...item, quantity: qty })
      item.quantity = qty
    },

    async toggleSelected(itemId, selected) {
      const item = this.items.find((it) => it.id === itemId)
      if (!item) return
      const val = selected ? 1 : 0
      await updateOne(API.cartItem, { ...item, selected: val })
      item.selected = val
    },

    async setAllSelected(selected) {
      const val = selected ? 1 : 0
      for (const item of this.items) {
        if ((item.selected === 1) !== selected) {
          await updateOne(API.cartItem, { ...item, selected: val })
          item.selected = val
        }
      }
    },

    async removeItem(itemId) {
      await removeOne(API.cartItem, itemId)
      this.items = this.items.filter((it) => it.id !== itemId)
    },

    reset() {
      this.cartId = null
      this.items = []
    }
  }
})
