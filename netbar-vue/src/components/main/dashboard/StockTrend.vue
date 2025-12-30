<template>
    <el-card>
        <template #header>出入库趋势图</template>
        <div ref="chartRef" style="height: 350px;"></div>
    </el-card>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import { ElMessage } from 'element-plus'
import { trend } from '@/api/echarts'

const chartRef = ref(null)
const chartData = ref([])

const trendParams = ref({
    year: 2025
})

const getTrendData = () => {
    trend(trendParams.value).then(res => {
        if (res.code === 200) {
            chartData.value = res.data
            updateChart()
            ElMessage.success('获取成功')
        } else {
            ElMessage.error(res.message || '数据获取失败')
        }
    })
}

const getSeriesData = (type) => {
    return chartData.value.map(item => type === 'in' ? item.in : item.out)
}

let chart = null
const updateChart = () => {
    if (!chart) {
        chart = echarts.init(chartRef.value)
    }

    chart.setOption({
        tooltip: { trigger: 'axis' },
        legend: { data: ['入库', '出库'] },
        xAxis: {
            type: 'category',
            data: Array.from({ length: 12 }, (_, i) => `${i + 1}月`)
        },
        yAxis: { type: 'value' },
        series: [
            {
                name: '入库',
                type: 'line',
                data: getSeriesData('in')
            },
            {
                name: '出库',
                type: 'line',
                data: getSeriesData('out')
            }
        ]
    })
}

onMounted(() => {
    getTrendData()
})
</script>

