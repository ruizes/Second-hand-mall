<template>
  <div class="admin-commodity">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>商品管理</span>
        </div>
      </template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="商品名称">
          <el-input v-model="searchForm.name" placeholder="请输入商品名称" clearable @keyup.enter="handleSearch" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.state" placeholder="请选择状态" clearable>
            <el-option label="上架" :value="true" />
            <el-option label="下架" :value="false" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="商品名称" min-width="200" />
        <el-table-column prop="xianjia" label="现价" width="100">
          <template #default="{ row }">
            <span class="price">¥{{ row.xianjia }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="yuanjia" label="原价" width="100">
          <template #default="{ row }">
            <span class="original-price">¥{{ row.yuanjia }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="state" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.state ? 'success' : 'danger'">
              {{ row.state ? '上架' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="date" label="发布时间" width="180">
          <template #default="{ row }">
            {{ formatDate(row.date) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleView(row)">
              查看
            </el-button>
            <el-button
              :type="row.state ? 'danger' : 'success'"
              link
              size="small"
              @click="handleToggleState(row)"
            >
              {{ row.state ? '下架' : '上架' }}
            </el-button>
            <el-button type="danger" link size="small" @click="handleDelete(row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="searchForm.pageNum"
        v-model:page-size="searchForm.pageSize"
        :total="total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="fetchData"
        @current-change="fetchData"
        class="pagination"
      />
    </el-card>

    <el-dialog v-model="detailVisible" title="商品详情" width="600px">
      <el-descriptions :column="2" border v-if="currentCommodity">
        <el-descriptions-item label="商品名称">{{ currentCommodity.name }}</el-descriptions-item>
        <el-descriptions-item label="现价">
          <span class="price">¥{{ currentCommodity.xianjia }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="原价">
          <span class="original-price">¥{{ currentCommodity.yuanjia }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="运费">¥{{ currentCommodity.yunfei }}</el-descriptions-item>
        <el-descriptions-item label="新旧程度">
          {{ currentCommodity.oldOrNew ? '全新' : '二手' }}
        </el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="currentCommodity.state ? 'success' : 'danger'">
            {{ currentCommodity.state ? '上架' : '下架' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="联系方式" :span="2">
          <span>{{ currentCommodity.zhenshiname }} - {{ currentCommodity.phone }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="地址" :span="2">{{ currentCommodity.address }}</el-descriptions-item>
        <el-descriptions-item label="商品描述" :span="2">{{ currentCommodity.miaoshu }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import dayjs from 'dayjs'
import { getAdminCommodityList, updateCommodityState, deleteAdminCommodity } from '@/api/admin'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const detailVisible = ref(false)
const currentCommodity = ref(null)

const searchForm = reactive({
  pageNum: 1,
  pageSize: 10,
  name: '',
  state: null
})

const formatDate = (date) => {
  if (!date) return ''
  return dayjs(date).format('YYYY-MM-DD HH:mm:ss')
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getAdminCommodityList(searchForm)
    tableData.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error('加载数据失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  searchForm.pageNum = 1
  fetchData()
}

const handleReset = () => {
  searchForm.name = ''
  searchForm.state = null
  handleSearch()
}

const handleView = (row) => {
  currentCommodity.value = row
  detailVisible.value = true
}

const handleToggleState = async (row) => {
  try {
    await ElMessageBox.confirm(
      `确定要${row.state ? '下架' : '上架'}该商品吗？`,
      '提示',
      { type: 'warning' }
    )
    await updateCommodityState(row.id, !row.state)
    ElMessage.success('操作成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('操作失败:', error)
    }
  }
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该商品吗？', '提示', { type: 'warning' })
    await deleteAdminCommodity(row.id)
    ElMessage.success('删除成功')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped lang="scss">
.admin-commodity {
  .card-header {
    font-size: 16px;
    font-weight: bold;
  }

  .search-form {
    margin-bottom: 20px;
  }

  .pagination {
    margin-top: 20px;
    text-align: right;
  }

  .price {
    color: #f56c6c;
    font-weight: bold;
  }

  .original-price {
    color: #999;
    text-decoration: line-through;
  }
}
</style>
