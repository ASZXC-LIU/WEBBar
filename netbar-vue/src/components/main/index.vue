<template>
    <div class="dashboard-container">
        <!-- 第一行 -->
        <el-row :gutter="20" class="mb-4">
            <el-col :span="16">
                <el-card shadow="always">
                    <InventorySummary />
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="always">
                    <StockPie />
                </el-card>
            </el-col>
        </el-row>

        <!-- 第二行 -->
        <el-row :gutter="20">
            <el-col :span="16">
                <el-card shadow="always">
                    <StockTrend />
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="always">
                    <AlertTable />
                </el-card>
            </el-col>
        </el-row>
    </div>
</template>

<script setup>
import InventorySummary from '@/components/main/dashboard/InventorySummary.vue'
import StockTrend from '@/components/main/dashboard/StockTrend.vue'
import StockPie from '@/components/main/dashboard/StockPie.vue'
import AlertTable from '@/components/main/dashboard/AlertTable.vue'

</script>

<style scoped>
.dashboard-container {
    padding: 20px;
    background-color: #f5f7fa;
    min-height: 100vh;
}

.mb-4 {
    margin-bottom: 20px;
}
</style>
