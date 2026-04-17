<template>
  <el-header class="app-header">
    <div class="header-content">
      <div class="logo" @click="goHome">
        <span class="logo-text">二手交易</span>
        <span class="logo-sub">商城</span>
      </div>
      
      <div class="search-box">
        <el-input
          v-model="searchKeyword"
          placeholder="搜索宝贝"
          @keyup.enter="handleSearch"
          class="search-input"
        >
          <template #prefix>
            <el-icon><Search /></el-icon>
          </template>
          <template #append>
            <el-button @click="handleSearch">搜索</el-button>
          </template>
        </el-input>
      </div>

      <div class="header-right">
        <div class="category-dropdown" @click="toggleCategoryMenu">
          <el-icon><Goods /></el-icon>
          <span>商品分类</span>
          <el-icon><ArrowDown v-if="!showCategoryMenu" /><ArrowUp v-else /></el-icon>
        </div>

        <div class="user-section">
          <template v-if="userStore.isLoggedIn">
            <el-dropdown @command="handleCommand">
              <div class="user-info">
                <el-avatar :size="32">
                  <el-icon><User /></el-icon>
                </el-avatar>
                <span class="username">{{ userStore.username }}</span>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="user">
                    <el-icon><User /></el-icon>
                    个人中心
                  </el-dropdown-item>
                  <el-dropdown-item command="orders">
                    <el-icon><Document /></el-icon>
                    我的订单
                  </el-dropdown-item>
                  <el-dropdown-item command="solds">
                    <el-icon><Sell /></el-icon>
                    我的出售
                  </el-dropdown-item>
                  <el-dropdown-item command="publish">
                    <el-icon><Plus /></el-icon>
                    发布商品
                  </el-dropdown-item>
                  <el-dropdown-item v-if="userStore.isAdmin" command="admin">
                    <el-icon><Setting /></el-icon>
                    管理后台
                  </el-dropdown-item>
                  <el-dropdown-item divided command="logout">
                    <el-icon><SwitchButton /></el-icon>
                    退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template v-else>
            <el-button type="primary" @click="goLogin">登录</el-button>
            <el-button @click="goRegister">注册</el-button>
          </template>
        </div>
      </div>
    </div>

    <div v-if="showCategoryMenu" class="category-menu" @mouseleave="closeCategoryMenu">
      <div class="category-list">
        <div
          v-for="category in parentCategories"
          :key="category.id"
          class="category-item"
          @mouseenter="handleCategoryHover(category)"
        >
          <span>{{ category.name }}</span>
          <el-icon><ArrowRight /></el-icon>
        </div>
      </div>
      <div v-if="hoveredCategory" class="sub-category">
        <div
          v-for="subCategory in subCategories"
          :key="subCategory.id"
          class="sub-category-item"
          @click="goCategory(subCategory.id)"
        >
          {{ subCategory.name }}
        </div>
      </div>
    </div>
  </el-header>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/store/user'
import { ElMessageBox, ElMessage } from 'element-plus'
import {
  Search, Goods, ArrowDown, ArrowUp, User, Document, Sell, Plus,
  Setting, SwitchButton, ArrowRight
} from '@element-plus/icons-vue'
import { getParentCategories, getChildrenCategories } from '@/api/category'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const searchKeyword = ref('')
const showCategoryMenu = ref(false)
const parentCategories = ref([])
const hoveredCategory = ref(null)
const subCategories = ref([])

onMounted(() => {
  loadParentCategories()
})

const loadParentCategories = async () => {
  try {
    const res = await getParentCategories()
    parentCategories.value = res.data
  } catch (error) {
    console.error('加载分类失败:', error)
  }
}

const toggleCategoryMenu = () => {
  showCategoryMenu.value = !showCategoryMenu.value
  if (showCategoryMenu.value && hoveredCategory.value) {
    loadSubCategories(hoveredCategory.value.id)
  }
}

const closeCategoryMenu = () => {
  showCategoryMenu.value = false
}

const handleCategoryHover = async (category) => {
  hoveredCategory.value = category
  await loadSubCategories(category.id)
}

const loadSubCategories = async (parentId) => {
  try {
    const res = await getChildrenCategories(parentId)
    subCategories.value = res.data
  } catch (error) {
    console.error('加载子分类失败:', error)
  }
}

const goHome = () => {
  router.push('/home')
}

const goLogin = () => {
  router.push('/login')
}

const goRegister = () => {
  router.push('/register')
}

const goCategory = (id) => {
  router.push(`/category/${id}`)
  showCategoryMenu.value = false
}

const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({
      path: '/search',
      query: { keyword: searchKeyword.value.trim() }
    })
    searchKeyword.value = ''
  }
}

const handleCommand = async (command) => {
  switch (command) {
    case 'user':
      router.push('/user')
      break
    case 'orders':
      router.push('/user/orders')
      break
    case 'solds':
      router.push('/user/solds')
      break
    case 'publish':
      router.push('/publish')
      break
    case 'admin':
      router.push('/admin')
      break
    case 'logout':
      try {
        await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await userStore.doLogout()
        ElMessage.success('已退出登录')
        router.push('/home')
      } catch {
        // 取消
      }
      break
  }
}
</script>

<style scoped lang="scss">
.app-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 0;
  height: auto !important;

  .header-content {
    max-width: 1200px;
    margin: 0 auto;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 15px 0;
  }

  .logo {
    display: flex;
    flex-direction: column;
    cursor: pointer;

    .logo-text {
      font-size: 24px;
      font-weight: bold;
      color: #fff;
    }

    .logo-sub {
      font-size: 12px;
      color: rgba(255, 255, 255, 0.8);
    }
  }

  .search-box {
    flex: 1;
    max-width: 500px;
    margin: 0 40px;

    .search-input {
      :deep(.el-input-group__append) {
        padding: 0;
        background: #fff;

        .el-button {
          border: none;
          background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
          color: #fff;
        }
      }
    }
  }

  .header-right {
    display: flex;
    align-items: center;
    gap: 20px;

    .category-dropdown {
      display: flex;
      align-items: center;
      gap: 5px;
      color: #fff;
      cursor: pointer;
      padding: 8px 15px;
      border-radius: 4px;
      transition: background 0.3s;

      &:hover {
        background: rgba(255, 255, 255, 0.15);
      }
    }

    .user-info {
      display: flex;
      align-items: center;
      gap: 8px;
      color: #fff;
      cursor: pointer;

      .username {
        max-width: 80px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
    }
  }
}

.category-menu {
  position: absolute;
  top: 100%;
  left: 0;
  right: 0;
  background: #fff;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  display: flex;
  z-index: 1000;
  max-height: 400px;

  .category-list {
    width: 200px;
    background: #f8f9fa;
    border-right: 1px solid #eee;

    .category-item {
      padding: 15px 20px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      cursor: pointer;
      color: #333;
      transition: all 0.3s;

      &:hover {
        background: #fff;
        color: #667eea;
      }
    }
  }

  .sub-category {
    flex: 1;
    padding: 15px 20px;
    display: flex;
    flex-wrap: wrap;
    gap: 10px;
    align-content: flex-start;

    .sub-category-item {
      padding: 8px 16px;
      background: #f8f9fa;
      border-radius: 4px;
      cursor: pointer;
      color: #666;
      transition: all 0.3s;

      &:hover {
        background: #667eea;
        color: #fff;
      }
    }
  }
}
</style>
