<template>
  <el-card>
    <template #header>库存告警物品</template>
    <el-table :data="alertList" style="width: 100%">
      <el-table-column prop="name" label="物品名称" />
      <el-table-column prop="category" label="分类" />
      <el-table-column prop="stock" label="库存数量" />
      <el-table-column label="状态">
        <template #default="{ row }">
          <el-tag type="danger" v-if="row.stock < 5">紧缺</el-tag>
          <el-tag v-else>正常</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getStockAlerts } from '@/api/echarts'

const alertList = ref([])

const fetchAlerts = async () => {
  try {
    const res = await getStockAlerts()
    if (res.code === 200) {
      alertList.value = res.data
    }
  } catch (e) {
    console.error(e)
  }
}

onMounted(() => {
  fetchAlerts()
})
</script>
