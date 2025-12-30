<template>
  <div class="container">
    <el-card class="table-card" shadow="hover">
      <!-- 操作区 -->
      <div class="action-bar">
        <el-button v-permission="'admin'" type="primary" @click="handleAdd()">出/入库</el-button>
        <el-button v-permission="'admin'" type="danger" @click="handleBatchDelete" :disabled="multipleSelection.length === 0">批量删除</el-button>
        <el-button @click="toggleSelection()">清空选项</el-button>
        <el-input v-model="search" placeholder="搜索产品名称" clearable  class="search-input" />
      </div>

      <!-- 表格区域 -->
      <el-table
        ref="multipleTableRef"
        :data="classData"
        border
        stripe
        highlight-current-row
        row-key="id"
        class="custom-table"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="50" />
        <el-table-column property="id" label="ID" />
        <el-table-column property="itemId" label="货品名称">
          <template #default="scope">
            {{ getItemName(scope.row.itemId) }}
          </template>
        </el-table-column>
        <el-table-column property="storageId" label="所在仓库">
          <template #default="scope">
            {{ getStorageName(scope.row.storageId) }}
          </template>
        </el-table-column>
        <el-table-column property="quantity" label="数量" />
        <el-table-column property="ioType" label="工单类型">
          <template #default="scope">
            <span v-if="scope.row.ioType === 1">入库</span>
            <span v-else-if="scope.row.ioType === 0">出库</span>
            <span v-else>未知类型</span>
          </template>
        </el-table-column>
        <el-table-column property="recordTime" label="操作时间" />
        <el-table-column property="note" label="备注" />
        <el-table-column v-permission="'admin'" label="操作" width="180" align="center">
          <template #default="scope">
            <el-button  type="text" @click="handleEdit(scope.row)">修改</el-button>
            <el-button  type="text" @click="DeleteOne(scope.$index, scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页器 -->
      <div class="pagination-wrapper">
        <el-pagination
          background
          layout="total, prev, pager, next"
          :total="queryParams.total"
          v-model:current-page="queryParams.page"
          :page-size="queryParams.pageSize"
          @update:current-page="handlePageChange"
        />
      </div>
    </el-card>

    <!-- 修改弹窗 -->
    <el-dialog :title="title" v-model="dialogUpdate" width="30%">
      <el-form :model="formData" label-width="100px">
        <el-form-item label="ID：">
          <el-input v-model="formData.id" disabled />
        </el-form-item>
        <el-form-item label="选择产品：">
          <el-select v-model="formData.itemId" placeholder="请选择产品">
            <el-option v-for="item in itemList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="选择仓库：">
          <el-select v-model="formData.storageId" placeholder="请选择仓库">
            <el-option v-for="item in storageList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="数量：">
          <el-input v-model="formData.quantity" placeholder="请输入数量" />
        </el-form-item>
        <el-form-item label="类型：">
          <el-select v-model="formData.ioType" placeholder="请选择类型">
            <el-option label="入库" :value="1" />
            <el-option label="出库" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注：">
          <el-input v-model="formData.note" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="cancel()">取消</el-button>
          <el-button type="primary" @click="submitForm()">确定</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 添加弹窗 -->
    <el-dialog :title="title" v-model="dialogAdd" width="30%">
      <el-form :model="formData" label-width="100px">
        <el-form-item label="选择产品：">
          <el-select v-model="formData.itemId" placeholder="请选择产品">
            <el-option v-for="item in itemList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="选择仓库：">
          <el-select v-model="formData.storageId" placeholder="请选择仓库">
            <el-option v-for="item in storageList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="数量：">
          <el-input v-model="formData.quantity" placeholder="请输入数量" />
        </el-form-item>
        <el-form-item label="类型：">
          <el-select v-model="formData.ioType" placeholder="请选择类型">
            <el-option label="入库" :value="1" />
            <el-option label="出库" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注：">
          <el-input v-model="formData.note" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="cancel()">取消</el-button>
          <el-button type="primary" @click="submitAdd()">确定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: start;
  background: linear-gradient(135deg, #f0f9ff, #dbeafe);
  padding: 40px 20px;
  box-sizing: border-box;
}

.table-card {
  width: 100%;
  max-width: 1200px;
  border-radius: 16px;
  box-shadow: 0 8px 20px rgb(0 0 0 / 0.1);
  padding: 30px;
  background-color: #ffffff;
}

.action-bar {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  margin-bottom: 20px;
  align-items: center;
}

.search-input {
  flex: 1;
  max-width: 220px;
}

.custom-table {
  width: 100%;
}

.pagination-wrapper {
  margin-top: 24px;
  display: flex;
  justify-content: flex-end;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>


<script>
import { onMounted, ref, watch } from 'vue'
import { getList, add, update, deleteOne, deleteMany } from '@/api/io'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getStorages } from '@/api/storage'
import { getItems } from '@/api/item'

export default {
    name: 'Dish',
    setup() {
        const multipleTableRef = ref([])
        const categoryList = ref([])
        const search = ref('')
        const classData = ref([])
        const multipleSelection = ref([])
        const storageList = ref([])
        const itemList = ref([])

        const queryParams = ref({
            id: '',
            itemId: '',
            storageId: '',
            quantity: '',
            ioType: '',
            record_time: '',
            note: '',
            total: 0,
            page: 1,
            pageSize: 5
        })
        const formData = ref({
            itemId: '',
            storageId: '',
            quantity: '',
            ioType: '',
            note: '',
        })
        const dialogUpdate = ref(false)
        const dialogAdd = ref(false)
        const title = ref('')


        const handleSelectionChange = (val) => {
            multipleSelection.value = val;
        }


        const toggleSelection = () => {
            multipleTableRef.value.clearSelection();
        }
        const handlePageChange = (val) => {
            queryParams.value.page = val
            fetchData()
            toggleSelection() // 清空选择
        }

        const handleEdit = async (row) => {


            // 打开弹窗前，确保分类列表已加载
            dialogUpdate.value = true;
            Object.assign(formData.value, row);  // 拷贝 row 到 formData
        };

        const statusEdit = (row) => {
            const query = {
                id: row.id,
                status: row.status === 1 ? 0 : 1
            };


        }
        const getListList = () => {
            getStorages().then(res => {
                storageList.value = res.data
            })
        }
        const getItemList = () => {
            getItems().then(res => {
                itemList.value = res.data
            })
        }


        const handleDelete = (row) => {
            const ids = [row.id] // 单个删除也传数组
            deleteDishs({ ids }).then(res => {
                if (res.code == 200) {
                    ElMessage.success(res.message ? res.message : '删除成功!');
                } else {
                    ElMessage.error(res.message ? res.message : '删除失败!');
                }
            })
        }

        const DeleteOne = (index, row) => {
            ElMessageBox.confirm('是否删除该数据?', '提示', {
                type: 'warning'
            }).then(() => {
                deleteOne(row).then(res => {
                    if (res.code == 200) {
                        ElMessage.success(res.message ? res.message : '删除成功!');
                        fetchData();
                    } else {
                        ElMessage.error(res.message ? res.message : '删除失败!');
                    }
                })
            }).catch(() => {
                ElMessage.info('已取消删除')
            })

        }
        const fetchData = () => {
            getList(queryParams.value).then(res => {
                console.log(res)
                classData.value = res.data.records
                console.log(classData.value)
                queryParams.value.page = Number(res.data.current)
                queryParams.value.pageSize = Number(res.data.size)
                queryParams.value.total = Number(res.data.total)
            })
        }
        const getStorageName = (id) => {
            const storage = storageList.value.find(item => item.id === id)
            return storage ? storage.name : '未知仓库'
        }

        const getItemName = (id) => {
            const item = itemList.value.find(item => item.id === id)
            return item ? item.name : '未知产品'
        }
        function cleanQueryParams() {
            
            queryParams.value.id = ''
            queryParams.value.name = ''
            queryParams.value.address = ''
        }
        function handleAdd() {
            cleanFormData()
            title.value = '入库'
            dialogAdd.value = true

        }
        const cleanFormData = () => {
            formData.value = {
                id: '',
                name: '',
                address: '',
            }
        }
        const submitAdd = async () => {

            add(formData.value).then(res => {
                if (res.code == 200) {
                    ElMessage.success('添加成功!');
                    dialogAdd.value = false;
                    fetchData()
                    cleanFormData()
                } else {
                    ElMessage.error(res.message ? res.message : '添加失败!');

                }
            })
        }

        const cancel = async () => {
            cleanQueryParams();
            cleanFormData();
            dialogUpdate.value = false;
            dialogAdd.value = false;
        }
        const submitForm = async () => {

            update(formData.value).then(res => {
                if (res.code == 200) {
                    ElMessage.success('修改成功!');
                    dialogUpdate.value = false;
                    fetchData()
                } else {
                    ElMessage.error(res.message ? res.message : '修改失败!');

                    dialogUpdate.value = false;
                }
            })

            cleanFormData();
        }

        const handleBatchDelete = () => {
            const ids = multipleSelection.value.map(item => item.id)
            deleteMany({ ids }).then(res => {
                if (res.code == 200) {
                    ElMessage.success(res.message || '批量删除成功')
                    fetchData()
                } else {
                    ElMessage.error(res.message || '批量删除失败')
                }
            })
        }




        onMounted(() => {
            fetchData()
            getListList()
            getItemList()
        })
        watch(search, (newVal) => {
            if (newVal.trim()) {
                // 有条件搜索
                queryParams.value.name = newVal.trim()
                fetchData({})
            } else {
                queryParams.value.name = ''
                fetchData()
            }
        })

        return {
            multipleTableRef,
            classData,
            search,
            multipleSelection,
            handleSelectionChange,
            toggleSelection,
            handleEdit,
            handleDelete,
            handlePageChange,
            queryParams,
            dialogUpdate,
            title,
            cancel,
            submitForm,
            formData,
            handleBatchDelete,
            DeleteOne,
            handleAdd,
            submitAdd,
            dialogAdd,
            statusEdit,
            getStorageName,
            getItemName,
            itemList,
            storageList
        }
    }
}




</script>