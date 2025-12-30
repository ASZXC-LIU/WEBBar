<template>
  <div style="padding: 10px;">
    <el-row :gutter="20">
      <el-col :span="8" v-for="item in summaryData" :key="item.title">
        <el-card shadow="hover" @click="goToPage(item.route)" style="margin-bottom: 10px;">
          <div class="summary-item">
            <div class="summary-title">{{ item.title }}</div>
            <div class="summary-value">{{ item.value }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getSummary } from '@/api/echarts' 
import { useRouter } from 'vue-router'
const router = useRouter()
const goToPage = (route) => {
  if (route) {
    router.push(route)
  }
}

const summaryData = ref([])

const fetchSummary = async () => {
  try {
    const res = await getSummary()
    if (res.code === 200) {
      const d = res.data
      summaryData.value = [
        { title: '今日上机', value: d.totalToday, route: '/computer/record' },
        { title: '剩余机位', value: d.availableComputerCount, route: '/computer/index' },
        { title: '本月入库', value: d.monthIn, route: '/storage/iorecords' },
        { title: '本月出库', value: d.monthOut, route: '/storage/iorecords' },
        { title: '今日入库', value: d.dayIn, route: '/storage/iorecords' },
        { title: '今日出库', value: d.dayOut, route: '/storage/iorecords' },
      ]
    }
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  fetchSummary()
})
</script>

<style scoped>
.summary-item {
  text-align: center;
}

.summary-title {
  font-size: 16px;
  color: #666;
  margin-bottom: 8px;
}

.summary-value {
  font-size: 24px;
  font-weight: bold;
  color: #409EFF;
}
</style>
