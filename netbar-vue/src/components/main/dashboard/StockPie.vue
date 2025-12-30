<template>
    <el-card >
        <template #header>产品类型占比</template>
        <div ref="pieRef" style="height: 200px;"></div>
    </el-card>
</template>
<script setup>
import { onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import { ElMessage } from 'element-plus'
import { fetchTypePie } from '@/api/echarts'

const pieRef = ref(null)
const chartData = ref([])

const getData = () => {
    fetchTypePie().then(res => {
        if (res.code === 200) {
            chartData.value = res.data
            renderChart()
        } else {
            ElMessage.error(res.message || '获取失败')
        }
    })
}

const renderChart = () => {
    const chart = echarts.init(pieRef.value)

    // 确保传给data的是一个数组，元素是普通对象，形如 { name: 'xxx', value: 数字 }
    const pieData = chartData.value.map(item => ({
        name: item.name || '未知',
        value: Number(item.value) || 0
    }))

    chart.setOption({
        tooltip: { trigger: 'item' },
        legend: { top: 'bottom' },
        series: [
            {
                name: '产品类型',
                type: 'pie',
                radius: ['30%', '60%'],
                avoidLabelOverlap: false,
                label: { show: false },
                labelLine: { show: false },
                data: pieData
            }
        ]
    })
}


onMounted(() => {
    getData()
})
</script>

