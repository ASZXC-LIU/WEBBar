<template>
    <div class="container">
        <el-card class="table-card" shadow="hover">
            <!-- 操作区 -->
            <div class="action-bar">
                <el-button v-permission="'admin'" type="primary" @click="handleAdd()">上机</el-button>
                <el-button v-permission="'admin'" type="danger" @click="handleBatchDelete"
                    :disabled="multipleSelection.length === 0">批量删除</el-button>
                <el-button @click="toggleSelection()">清空选项</el-button>
                <el-input v-model="search" placeholder="搜索类型名称" clearable  class="search-input" />
            </div>

            <!-- 表格 -->
            <el-table ref="multipleTableRef" :data="classData" border stripe highlight-current-row row-key="id"
                class="custom-table" @selection-change="handleSelectionChange">
                <el-table-column type="selection" width="50" />
                <el-table-column property="userId" label="用户ID" >
                    <template #default="scope">
                        <!-- <a @click="handleUserClick(scope.row)">{{ scope.row.userId }}</a> -->
                        <el-button type="text" @click="handleUserClick(scope.row)">{{ scope.row.userId }}</el-button>
                        
                    </template>
                </el-table-column>
                <el-table-column property="computerId" label="机位ID" />

                <el-table-column property="fee" label="花费" />
                <el-table-column v-permission="'admin'" label="操作" width="180" align="center">
                    <template #default="scope">
                        <el-button type="text" @click="handleEdit(scope.row)">修改</el-button>
                        <el-button type="text" @click="DeleteOne(scope.$index, scope.row)">删除</el-button>
                    </template>
                </el-table-column>
            </el-table>



            <!-- 分页 -->
            <div class="pagination-wrapper">
                <el-pagination background layout="total, prev, pager, next" :total="queryParams.total"
                    v-model:current-page="queryParams.page" :page-size="queryParams.pageSize"
                    @update:current-page="handlePageChange" />
            </div>


            <el-dialog :title="title" v-model="dialogUser" width="30%">
                <el-form :model="formDataUser" label-width="100px">
                    
                    <el-form-item label="居民姓名">
                        <el-input v-model="formDataUser.idCardName" disabled></el-input>
                    </el-form-item>
                    <el-form-item label="身份证号">
                        <el-input v-model="formDataUser.idCardNumber" disabled></el-input>
                    </el-form-item>
                    <el-form-item label="手机号">
                        <el-input v-model="formDataUser.phone" disabled />
                    </el-form-item>
                    <el-form-item label="邮箱">
                        <el-input v-model="formDataUser.email" disabled />
                    </el-form-item>
                    <el-form-item label="存款">
                        <el-input v-model="formDataUser.balance"  disabled/>
                    </el-form-item>
                </el-form>

                <template #footer>
                    <div class="dialog-footer">
                        <el-button @click="cancel()">取消</el-button>
                        
                    </div>
                </template>
            </el-dialog>



            <!-- 更新对话框 -->
            <el-dialog :title="title" v-model="dialogUpdate" width="30%">
                <el-form :model="formData" label-width="100px">
                    <el-form-item label="机位ID">
                        <el-input v-model="formData.computerId"></el-input>
                    </el-form-item>
                    <el-form-item label="用户ID">
                        <el-input v-model="formData.userId"></el-input>
                    </el-form-item>
                    <el-form-item label="花费">
                        <el-input v-model="formData.fee" placeholder="请输入花费" />
                    </el-form-item>
                </el-form>

                <template #footer>
                    <div class="dialog-footer">
                        <el-button @click="cancel()">取消</el-button>
                        <el-button type="primary" @click="submitForm()">确定</el-button>
                    </div>
                </template>
            </el-dialog>

            <!-- 添加对话框 -->
            <el-dialog :title="title" v-model="dialogAdd" width="30%">
                <el-form :model="formData" label-width="100px">
                    <el-form-item label="机位ID">
                        <el-input v-model="formData.computerId"></el-input>
                    </el-form-item>
                    <el-form-item label="用户ID">
                        <el-input v-model="formData.userId"></el-input>
                    </el-form-item>
                    <el-form-item label="花费">
                        <el-input v-model="formData.fee" placeholder="请输入花费" />
                    </el-form-item>
                </el-form>

                <template #footer>
                    <div class="dialog-footer">
                        <el-button @click="cancel()">取消</el-button>
                        <el-button type="primary" @click="submitAdd()">确定</el-button>
                    </div>
                </template>
            </el-dialog>
        </el-card>
    </div>
</template>

<style scoped>
/* 整体页面背景渐变+居中 */
.container {
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: start;
    background: linear-gradient(135deg, #f0f9ff, #dbeafe);
    padding: 40px 20px;
    box-sizing: border-box;
}

/* 卡片整体 */
.table-card {
    width: 100%;
    max-width: 1000px;
    border-radius: 16px;
    box-shadow: 0 8px 20px rgb(0 0 0 / 0.1);
    padding: 30px;
    background-color: #ffffff;
}

/* 操作栏区域 */
.action-bar {
    display: flex;
    flex-wrap: wrap;
    gap: 16px;
    margin-bottom: 20px;
    align-items: center;
}

/* 搜索框样式 */
.search-input {
    flex: 1;
    max-width: 220px;
}

/* 表格样式 */
.custom-table {
    width: 100%;
}

/* 分页器区域 */
.pagination-wrapper {
    margin-top: 24px;
    display: flex;
    justify-content: flex-end;
}
</style>


<script>
import { onMounted, ref, watch } from 'vue'
import { getList, add, update, deleteOne, deleteMany } from '@/api/record'
import {userInfoServiceById} from '@/api/login'
import { ElMessage, ElMessageBox } from 'element-plus'
export default {
    name: 'Dish',
    setup() {
        const multipleTableRef = ref([])
        const search = ref('')
        const classData = ref([])
        const multipleSelection = ref([])
        const queryParams = ref({
            computerId: '',
            userId: '',
            startTime: '',
            endTime: '',
            total: 0,
            page: 1,
            pageSize: 5
        })
        const formDataUser = ref({
            id: '',
            idCardName: '',
            idCardNumber: '',
            phone: '',
            email: '',
            balance: '',
        })
        const formData = ref({
            id: '',
            computerId: '',
            userId: '',
            startTime: '',
            endTime: '',
            fee: '',
        })
        const dialogUpdate = ref(false)
        const dialogUser = ref(false)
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

        
        const handleUserClick = async (row) => { 

            userInfoServiceById({ id: row.userId }).then(res => { 
                console.log(res);
                if (res.code == 200) {
                    formDataUser.value = res.data;
                    dialogUser.value = true;
                }
            });
        };
        const handleEdit = async (row) => {


            // 打开弹窗前，确保分类列表已加载
            dialogUpdate.value = true;
            Object.assign(formData.value, row);  // 拷贝 row 到 formData
        };

        const statusEdit = (row) => {
            const query = {
                computerId: row.computerId,
                
            };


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

        function cleanQueryParams() {
            
            queryParams.value.computerId = '';
            queryParams.value.userId = '';
            queryParams.value.startTime = '';
            queryParams.value.endTime = '';
        }
        function handleAdd() {
            cleanFormData()
            title.value = '添加'
            dialogAdd.value = true

        }
        function handleUser() {
            cleanFormDataUser()
            title.value = '用户信息'
            dialogUser.value = true

        }
        const cleanFormData = () => {
            formData.value = {
                id: '',
                computerId: '',
                userId: '',
                startTime: '',
                endTime: '',
                fee: '',
            }
            
        }
        const cleanFormDataUser = () => {
            formDataUser.value = {
                id: '',
                idCardName: '',
                idCardNumber: '',
                phone: '',
                email: '',
                balance: '',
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
            cleanFormDataUser();
            dialogUpdate.value = false;
            dialogAdd.value = false;
            dialogUser.value = false;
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
            formDataUser,
            dialogUser,
            handleUserClick
        }
    }
}









</script>