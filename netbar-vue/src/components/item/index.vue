<template>
  <div class="container">
    <el-card class="table-card" shadow="hover">
      <!-- 操作区 -->
      <div class="action-bar">
        <el-button v-permission="'admin'" type="primary" @click="handleAdd()">添加</el-button>
        <el-button v-permission="'admin'"type="danger" @click="handleBatchDelete" :disabled="multipleSelection.length === 0">批量删除</el-button>
        <el-button @click="toggleSelection()">清空选项</el-button>
        <el-input v-model="search" placeholder="搜索货品名称" clearable  class="search-input" />
      </div>

      <!-- 表格 -->
      <el-table ref="multipleTableRef" :data="classData" border stripe highlight-current-row row-key="id"
        class="custom-table" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" />
        <el-table-column property="name" label="货品名称" width="140" />
        <el-table-column property="typeName" label="货品分类" width="180" />
 
        <el-table-column property="description" label="货品描述" />
        <el-table-column label="操作" width="220" align="center">
          <template #default="scope">
            <el-button size="small" @click="handleDetail(scope.row)">查看详情</el-button>
            <el-button v-permission="'admin'" size="small" type="danger" @click="DeleteOne(scope.$index, scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-wrapper">
        <el-pagination background layout="total, prev, pager, next" :total="queryParams.total"
          v-model:current-page="queryParams.page" :page-size="queryParams.pageSize"
          @update:current-page="handlePageChange" />
      </div>
    </el-card>

    <!-- 修改弹窗 -->
    <el-dialog :title="title" v-model="dialogUpdate" width="30%">
      <el-form :model="formData" label-width="100px">
        <el-form-item label="ID：">
          <el-input v-model="formData.id" disabled />
        </el-form-item>
        <el-form-item label="货品名称：">
          <el-input v-model="formData.name" placeholder="请输入货品名称" maxlength="14" />
        </el-form-item>
        <el-form-item label="选择仓库：">
          <el-select v-model="formData.storageId" placeholder="请选择仓库">
            <el-option v-for="item in storageList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="库存总量：">
          <el-input v-model="formData.quantity" placeholder="请输入库存总量" />
        </el-form-item>
        <el-form-item label="货品分类：">
          <el-select v-model="formData.typeId" placeholder="请选择分类">
            <el-option v-for="item in itemTypesList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述：">
          <el-input v-model="formData.description" placeholder="请输入描述" />
        </el-form-item>
        <el-form-item label="状态：">
          <el-select v-model="formData.status" placeholder="请选择状态">
            <el-option v-for="item in statusList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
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
        <el-form-item label="货品名称：">
          <el-input v-model="formData.name" placeholder="请输入货品名称" maxlength="14" />
        </el-form-item>
        <el-form-item label="货品分类：">
          <el-select v-model="formData.typeId" placeholder="请选择分类">
            <el-option v-for="item in itemTypesList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="货品描述：">
          <el-input v-model="formData.description" placeholder="请输入货品描述" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="cancel()">取消</el-button>
          <el-button type="primary" @click="submitAdd()">确定</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 详情弹窗 -->
    <el-dialog :title="title" v-model="dialogDetail" width="80%">
      <el-table :data="detailData" border stripe row-key="id" style="width: 100%" :show-overflow-tooltip="true">
        <el-table-column type="selection" width="55" />
        <el-table-column property="itemName" label="货品名称" width="140" />
        <el-table-column label="库存总数量">
          <template #default="scope">
            <span>{{ scope.row.totalQuantity }} 台</span>
          </template>
        </el-table-column>
        <el-table-column property="status" label="状态" width="120">
          <template #default="scope">
            <span v-if="scope.row.totalQuantity <= 5">库存紧张</span>
            <span v-else-if="scope.row.totalQuantity == 0">无库存</span>
            <span v-else>正常</span>
          </template>
        </el-table-column>
        <el-table-column property="storageName" label="所在仓库" width="180" />
        <el-table-column v-permission="'admin'" label="操作" width="150" align="center">
          <template #default="scope">
            <el-button  size="small" type="danger" @click="DeleteOne(scope.$index, scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
import { onMounted, ref, watch,computed } from 'vue'
import { getItemList, addItem, deleteItems, deleteItem, getItemById, updateItem, getItemByName } from '@/api/item'
import { useTokenStore } from '@/stores/token'
import { getStockByItemId } from '@/api/io'
import { getStorages } from '@/api/storage'
import { getItemTypes } from '@/api/itemType'
import { ElMessage, ElMessageBox } from 'element-plus'
export default {
  name: 'Dish',
  setup() {
    const multipleTableRef = ref([])

    const statusList = ref([
      { id: 0, name: '无库存' },
      { id: 1, name: '库存紧张' },
      { id: 2, name: '正常' }
    ])
    const storageList = ref([])
    const itemTypesList = ref([])
    const tokenStore = useTokenStore()
    const isAdmin = computed(() => tokenStore.userInfo?.isRole === 0)
    const search = ref('')
    const classData = ref([])
    const detailData = ref([])
    const multipleSelection = ref([])

    //搜索用
    const queryParams = ref({
      id: '',
      name: '',
      quantity: '',
      typeId: '',
      description: '',
      storageId: '',
      status: '',
      page: 1,
      pageSize: 10,
      total: 0
    })


    const formData = ref({
      id: '',
      name: '',
      quantity: '',
      storageId: '',
      typeId: '',
      description: '',
      status: '',
      // setmealDishes: []
    })

    const dishOptions = ref([])
    const dialogUpdate = ref(false)
    const dialogDetail = ref(false)
    const dialogAdd = ref(false)
    const title = ref('')
    const selectedDishs = () => {
      getDishList({}).then(res => {

        if (res.code == 200) {

          dishOptions.value = res.data;

          ElMessage.success('获取成功');
        } else {
          ElMessage.error(res.message ? res.message : '用户名获取失败!');
        }

      })
    }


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
      // 如果分类列表还没加载完成，就加载
      const query = {
        id: row.id
      }
      getItemById(query).then(res => {
        formData.value = res.data;

      })
      console.log('formData:', formData);
      // 打开弹窗前，确保分类列表已加载
      dialogUpdate.value = true;
      // Object.assign(formData.value, row);  // 拷贝 row 到 formData
    };

    const handleDetail = async (row) => {
      // 如果分类列表还没加载完成，就加载
      const itemId = row.id
      getStockByItemId(itemId, 1, 10).then(res => {
        detailData.value = res.data.records;

      })
      // 打开弹窗前，确保分类列表已加载
      dialogDetail.value = true;
      // Object.assign(formData.value, row);  // 拷贝 row 到 formData
    };



    const DeleteOne = (index, row) => {
      ElMessageBox.confirm('是否删除该数据?', '提示', {
        type: 'warning'
      }).then(() => {
        deleteItem(row).then(res => {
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
      getItemList(queryParams.value).then(res => {
        console.log('res:', res);
        classData.value = res.data.records
        queryParams.value.page = Number(res.data.current)
        queryParams.value.pageSize = Number(res.data.size)
        queryParams.value.total = Number(res.data.total)
      })

    }

    function cleanQueryParams() {
      queryParams.value = {
        id: '',
        name: '',
        quantity: '',
        typeId: '',
        description: '',
        status: '',

      }
    }
    function handleAdd() {

      title.value = '添加'
      cleanFormData();
      dialogAdd.value = true
    }
    const cleanFormData = () => {
      formData.value = {
        id: '',
        name: '',
        quantity: '',
        typeId: '',
        description: '',
        status: '',
      }
    }
    const submitAdd = async () => {

      addItem(formData.value).then(res => {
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
      dialogDetail.value = false;
    }
    const submitForm = async () => {
      updateItem(formData.value).then(res => {
        if (res.code == 200) {
          ElMessage.success('修改成功!');
          dialogUpdate.value = false;
          fetchData()
        } else {
          ElMessage.error(res.message ? res.message : '修改失败!');

          dialogUpdate.value = false;
        }
      })
    }

    const handleBatchDelete = () => {
      const ids = multipleSelection.value.map(item => item.id)
      deleteItems({ ids }).then(res => {
        if (res.code == 200) {
          ElMessage.success(res.message || '批量删除成功')
          fetchData()
        } else {
          ElMessage.error(res.message || '批量删除失败')
        }
      })
    }


    const statusHandle = (data) => {
      const ids = multipleSelection.value.map(item => item.id)
      const query = {
        ids,
        status: data
      }
      comboStatusByStatus({ query }).then(res => {
        if (res.code == 200) {
          ElMessage.success(res.message || '批量修改成功')
          fetchData()
        } else {
          ElMessage.error(res.message || '批量修改失败')
        }
      })
    }

    const statusEdit = (row) => {
      const query = {
        id: row.id,
        status: row.status === 1 ? 0 : 1
      };

      comboStatusByStatu(query).then(res => {
        if (res.code == 200) {
          ElMessage.success(res.message ? res.message : '修改成功!');
          fetchData();
        } else {
          ElMessage.error(res.message ? res.message : '修改失败!');
        }
      })
    }

    const getListList = () => {
      getStorages().then(res => {
        storageList.value = res.data
      })
    }

    const getItemTypesList = () => {
      getItemTypes().then(res => {
        itemTypesList.value = res.data
      })
    }


    onMounted(() => {
      fetchData()
      getListList()
      getItemTypesList()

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
      detailData,
      search,
      multipleSelection,
      handleSelectionChange,
      toggleSelection,
      handleEdit,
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
      itemTypesList,
      statusList,
      dialogAdd,
      statusHandle,
      statusEdit,
      getItemById,
      getStorages,
      storageList,
      handleDetail,
      getItemByName,
      dialogDetail,
      isAdmin 
    }
  }
}




const handleSelectionChange = (val) => {
  multipleSelection.value = val;
}
const toggleSelection = () => {
  multipleTableRef.value.clearSelection();
}



onMounted(() => {
  getSetmealList(classData).then(res => {
    classData.value = res.data.data
  })
})

</script>

<style scoped>
.container {
  min-height: 100vh;
  padding: 40px 20px;
  background: linear-gradient(135deg, #f0f9ff, #dbeafe);
  display: flex;
  justify-content: center;
  align-items: flex-start;
  box-sizing: border-box;
}

.table-card {
  width: 100%;
  max-width: 1200px;
  background-color: #fff;
  border-radius: 16px;
  box-shadow: 0 8px 20px rgb(0 0 0 / 0.1);
  padding: 30px;
  box-sizing: border-box;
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

