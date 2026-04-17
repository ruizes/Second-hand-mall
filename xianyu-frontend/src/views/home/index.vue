<template>
  <div class="home-page">
    <AppHeader />
    
    <div class="banner-section">
      <div class="banner-content">
        <h1 class="banner-title">二手交易，让闲置更有价值</h1>
        <p class="banner-desc">安全、便捷、实惠的二手交易平台</p>
        <el-button type="primary" size="large" @click="goPublish">
          <el-icon><Plus /></el-icon>
          立即发布商品
        </el-button>
      </div>
    </div>

    <div class="main-content">
      <div class="container">
        <div class="section">
          <div class="section-header">
            <h2 class="section-title">
              <el-icon><TrendingCharts /></el-icon>
              热门推荐
            </h2>
            <el-button text type="primary" @click="seeAllRecommend">查看更多</el-button>
          </div>
          <div v-if="recommendList.length > 0" class="recommend-list">
            <el-tag
              v-for="item in recommendList"
              :key="item.id"
              class="recommend-tag"
              @click="searchByRecommend(item.name)"
            >
              {{ item.name }}
            </el-tag>
          </div>
          <el-empty v-else description="暂无推荐" />
        </div>

        <div class="section">
          <div class="section-header">
            <h2 class="section-title">
              <el-icon><Goods /></el-icon>
              最新商品
            </h2>
            <el-button text type="primary" @click="goSearch">查看全部</el-button>
          </div>
          <div v-if="commodityList.length > 0" class="commodity-grid">
            <div
              v-for="item in commodityList"
              :key="item.id"
              class="commodity-card"
              @click="goDetail(item.id)"
            >
              <div class="commodity-image">
                <img :src="item.imgUrl || placeholderImg" :alt="item.name" />
              </div>
              <div class="commodity-info">
                <h3 class="commodity-name">{{ item.name }}</h3>
                <div class="commodity-price">
                  <span class="current-price">¥{{ item.xianjia }}</span>
                  <span class="original-price">¥{{ item.yuanjia }}</span>
                </div>
                <div class="commodity-footer">
                  <span class="location">{{ item.address }}</span>
                  <span class="date">{{ formatDate(item.date) }}</span>
                </div>
              </div>
            </div>
          </div>
          <el-empty v-else description="暂无商品" />
        </div>

        <div v-if="recentOrders.length > 0" class="section">
          <div class="section-header">
            <h2 class="section-title">
              <el-icon><ShoppingCart /></el-icon>
              最近成交
            </h2>
          </div>
          <div class="order-list">
            <div
              v-for="order in recentOrders"
              :key="order.id"
              class="order-item"
            >
              <span class="order-id">订单: {{ order.orderId }}</span>
              <span class="order-price">¥{{ order.merMoney }}</span>
              <span class="order-status">{{ getOrderStatus(order.zhuangtai) }}</span>
              <span class="order-time">{{ formatDate(order.createTime) }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <el-footer class="app-footer">
      <div class="footer-content">
        <div class="footer-info">
          <p>二手交易商城系统</p>
          <p>基于 Spring Boot + Vue3 开发</p>
        </div>
      </div>
    </el-footer>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import {
  Plus, TrendingCharts, Goods, ShoppingCart
} from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import AppHeader from '@/components/AppHeader.vue'
import { getRecentCommodity } from '@/api/commodity'
import { getRecentRecommend } from '@/api/recommend'
import { getRecentOrders } from '@/api/order'

const router = useRouter()

const commodityList = ref([])
const recommendList = ref([])
const recentOrders = ref([])
const placeholderImg = 'https://cube.elemecdn.com/e/fd/0fc7d20532fdaf769a25683617711png.png'

onMounted(() => {
  loadRecentCommodity()
  loadRecommend()
  loadRecentOrders()
})

const loadRecentCommodity = async () => {
  try {
    const res = await getRecentCommodity(8)
    commodityList.value = res.data
  } catch (error) {
    console.error('加载商品失败:', error)
  }
}

const loadRecommend = async () => {
  try {
    const res = await getRecentRecommend(12)
    recommendList.value = res.data
  } catch (error) {
    console.error('加载推荐失败:', error)
  }
}

const loadRecentOrders = async () => {
  try {
    const res = await getRecentOrders(5)
    recentOrders.value = res.data
  } catch (error) {
    console.error('加载订单失败:', error)
  }
}

const formatDate = (date) => {
  if (!date) return ''
  return dayjs(date).format('YYYY-MM-DD')
}

const getOrderStatus = (status) => {
  const statusMap = {
    1: '未付款',
    2: '已付款',
    3: '已发货',
    4: '已完成'
  }
  return statusMap[status] || '未知'
}

const goPublish = () => {
  router.push('/publish')
}

const goDetail = (id) => {
  router.push(`/commodity/${id}`)
}

const goSearch = () => {
  router.push('/search')
}

const searchByRecommend = (keyword) => {
  router.push({
    path: '/search',
    query: { keyword }
  })
}

const seeAllRecommend = () => {
  router.push('/search')
}
</script>

<style scoped lang="scss">
.home-page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.banner-section {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 60px 0;
  text-align: center;
  color: #fff;

  .banner-title {
    font-size: 36px;
    margin-bottom: 15px;
  }

  .banner-desc {
    font-size: 18px;
    margin-bottom: 30px;
    opacity: 0.9;
  }
}

.main-content {
  flex: 1;
  padding: 30px 0;

  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .section {
    background: #fff;
    border-radius: 8px;
    padding: 20px;
    margin-bottom: 20px;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 20px;
      padding-bottom: 15px;
      border-bottom: 1px solid #eee;

      .section-title {
        display: flex;
        align-items: center;
        gap: 8px;
        font-size: 18px;
        color: #333;
        margin: 0;
      }
    }

    .recommend-list {
      display: flex;
      flex-wrap: wrap;
      gap: 10px;

      .recommend-tag {
        cursor: pointer;
        padding: 8px 16px;
        font-size: 14px;
        transition: all 0.3s;

        &:hover {
          transform: scale(1.05);
        }
      }
    }

    .commodity-grid {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
      gap: 20px;

      .commodity-card {
        background: #fff;
        border-radius: 8px;
        overflow: hidden;
        cursor: pointer;
        transition: all 0.3s;
        border: 1px solid #eee;

        &:hover {
          transform: translateY(-5px);
          box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        }

        .commodity-image {
          height: 180px;
          overflow: hidden;
          background: #f5f5f5;

          img {
            width: 100%;
            height: 100%;
            object-fit: cover;
          }
        }

        .commodity-info {
          padding: 12px;

          .commodity-name {
            font-size: 14px;
            color: #333;
            margin: 0 0 8px 0;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
          }

          .commodity-price {
            display: flex;
            align-items: baseline;
            gap: 8px;
            margin-bottom: 8px;

            .current-price {
              font-size: 18px;
              color: #f56c6c;
              font-weight: bold;
            }

            .original-price {
              font-size: 12px;
              color: #999;
              text-decoration: line-through;
            }
          }

          .commodity-footer {
            display: flex;
            justify-content: space-between;
            font-size: 12px;
            color: #999;
          }
        }
      }
    }

    .order-list {
      .order-item {
        display: flex;
        align-items: center;
        padding: 12px 0;
        border-bottom: 1px solid #f0f0f0;
        gap: 20px;

        &:last-child {
          border-bottom: none;
        }

        .order-id {
          flex: 2;
          font-size: 14px;
          color: #333;
        }

        .order-price {
          flex: 1;
          font-size: 16px;
          color: #f56c6c;
          font-weight: bold;
        }

        .order-status {
          flex: 1;
          font-size: 14px;
          color: #67c23a;
        }

        .order-time {
          flex: 1;
          font-size: 12px;
          color: #999;
        }
      }
    }
  }
}

.app-footer {
  background: #333;
  color: #999;
  padding: 30px 0;
  height: auto !important;

  .footer-content {
    max-width: 1200px;
    margin: 0 auto;
    text-align: center;

    p {
      margin: 5px 0;
      font-size: 14px;
    }
  }
}
</style>
