<template>
  <div class="crud-table">
    <el-card shadow="never">
      <!-- 工具栏 -->
      <div class="toolbar">
        <div class="toolbar-left">
          <el-input
            v-model="query.keyword"
            placeholder="输入关键字搜索"
            clearable
            style="width: 220px"
            @keyup.enter="handleSearch"
            @clear="handleSearch"
          />
          <el-select
            v-if="statusDict"
            v-model="query.status"
            placeholder="全部状态"
            clearable
            style="width: 150px"
            @change="handleSearch"
          >
            <el-option
              v-for="(item, value) in statusDict"
              :key="value"
              :label="item.label"
              :value="Number(value)"
            />
          </el-select>
          <el-button type="primary" :icon="Search" @click="handleSearch">
            搜索
          </el-button>
          <el-button :icon="Refresh" @click="handleReset">重置</el-button>
        </div>
        <div class="toolbar-right">
          <el-button type="primary" :icon="Plus" @click="handleAdd">新增</el-button>
        </div>
      </div>

      <!-- 表格 -->
      <el-table
        v-loading="loading"
        :data="list"
        border
        stripe
        height="calc(100vh - 260px)"
      >
        <el-table-column type="index" label="#" width="60" fixed />
        <el-table-column
          v-for="col in displayColumns"
          :key="col.prop"
          :prop="col.prop"
          :label="col.label"
          min-width="150"
          show-overflow-tooltip
        >
          <template #default="{ row }">
            <el-tag
              v-if="tagOf(col, row)"
              :type="tagOf(col, row).type"
              size="small"
              effect="light"
            >
              {{ tagOf(col, row).label }}
            </el-tag>
            <span v-else>{{ row[col.prop] }}</span>
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          :width="auditConfig ? 200 : 150"
          fixed="right"
        >
          <template #default="{ row }">
            <el-button v-if="auditConfig" link type="warning" @click="openAudit(row)">
              审核
            </el-button>
            <el-button link type="primary" @click="handleEdit(row)">编辑</el-button>
            <el-button link type="danger" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        class="pagination"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        :current-page="query.current"
        :page-size="query.size"
        :page-sizes="[10, 20, 50, 100]"
        @current-change="handlePageChange"
        @size-change="handleSizeChange"
      />
    </el-card>

    <!-- 新增/编辑弹窗 -->
    <el-dialog
      v-model="dialog.visible"
      :title="dialog.mode === 'add' ? '新增' : '编辑'"
      width="600px"
      top="6vh"
      destroy-on-close
    >
      <el-form :model="dialog.form" label-width="130px" class="crud-form">
        <el-form-item
          v-for="col in formColumns"
          :key="col.prop"
          :label="col.label"
        >
          <el-select
            v-if="dictOf(col)"
            v-model="dialog.form[col.prop]"
            :disabled="isDisabled(col)"
            placeholder="请选择"
            style="width: 100%"
          >
            <el-option
              v-for="(item, value) in dictOf(col)"
              :key="value"
              :label="item.label"
              :value="Number(value)"
            />
          </el-select>
          <el-input
            v-else-if="col.type === 'string'"
            v-model="dialog.form[col.prop]"
            :disabled="isDisabled(col)"
            placeholder="请输入"
          />
          <el-input
            v-else-if="col.type === 'textarea'"
            v-model="dialog.form[col.prop]"
            type="textarea"
            :rows="3"
            placeholder="请输入"
          />
          <el-input-number
            v-else-if="col.type === 'number'"
            v-model="dialog.form[col.prop]"
            :controls="false"
            :disabled="isDisabled(col)"
            style="width: 100%"
            placeholder="请输入数字"
          />
          <el-input
            v-else-if="col.type === 'decimal'"
            v-model="dialog.form[col.prop]"
            placeholder="请输入数值"
          />
          <el-date-picker
            v-else-if="col.type === 'datetime'"
            v-model="dialog.form[col.prop]"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="选择日期时间"
            style="width: 100%"
          />
          <el-date-picker
            v-else-if="col.type === 'date'"
            v-model="dialog.form[col.prop]"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="选择日期"
            style="width: 100%"
          />
          <el-time-picker
            v-else-if="col.type === 'time'"
            v-model="dialog.form[col.prop]"
            value-format="HH:mm:ss"
            placeholder="选择时间"
            style="width: 100%"
          />
          <el-input v-else v-model="dialog.form[col.prop]" placeholder="请输入" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialog.visible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="handleSubmit">
          保存
        </el-button>
      </template>
    </el-dialog>

    <!-- 审核弹窗 -->
    <el-dialog
      v-model="audit.visible"
      :title="auditConfig ? auditConfig.title : '审核'"
      width="540px"
      destroy-on-close
    >
      <el-descriptions :column="1" border size="small" class="audit-desc">
        <el-descriptions-item label="记录 ID">
          {{ audit.row ? audit.row[primaryKey] : '—' }}
        </el-descriptions-item>
        <el-descriptions-item :label="auditFieldLabel">
          <el-tag
            v-if="currentAuditTag"
            :type="currentAuditTag.type"
            size="small"
            effect="light"
          >
            {{ currentAuditTag.label }}
          </el-tag>
          <span v-else>{{ audit.row ? audit.row[auditField] : '—' }}</span>
        </el-descriptions-item>
      </el-descriptions>

      <el-form label-width="90px" class="audit-form">
        <el-form-item label="审核结果">
          <el-radio-group v-model="audit.value">
            <el-radio-button
              v-for="o in auditOptions"
              :key="o.value"
              :value="o.value"
            >
              {{ o.label }}
            </el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="auditConfig && auditConfig.commentField" label="审核意见">
          <el-input
            v-model="audit.comment"
            type="textarea"
            :rows="3"
            placeholder="请输入审核意见（可选）"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="audit.visible = false">取消</el-button>
        <el-button type="primary" :loading="auditing" @click="submitAudit">
          提交审核
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, watch } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Refresh, Plus } from '@element-plus/icons-vue'
import { fetchPage, createOne, updateOne, removeOne } from '@/api/crud'
import { resolveDict, resolveTag } from '@/config/dicts'
import { getAuditConfig } from '@/config/audit'
import { useUserStore } from '@/store/user'

const props = defineProps({
  resource: {
    type: Object,
    required: true
  }
})

const userStore = useUserStore()

const loading = ref(false)
const submitting = ref(false)
const auditing = ref(false)
const list = ref([])
const total = ref(0)

const query = reactive({ current: 1, size: 10, keyword: '', status: null })
const dialog = reactive({ visible: false, mode: 'add', form: {} })
const audit = reactive({ visible: false, row: null, value: null, comment: '' })

const auditConfig = computed(() => getAuditConfig(props.resource.key))
const auditOptions = computed(() => (auditConfig.value ? auditConfig.value.options : []))
const auditField = computed(() => (auditConfig.value ? auditConfig.value.field : ''))
const primaryKey = computed(
  () => props.resource.columns.find((c) => c.pk)?.prop || 'id'
)

const auditFieldLabel = computed(() => {
  const col = props.resource.columns.find((c) => c.prop === auditField.value)
  return col ? col.label : '当前状态'
})

// 列表展示列（隐藏软删除字段）
const displayColumns = computed(() =>
  props.resource.columns.filter((c) => c.prop !== 'deletedAt')
)

// 表单列（排除系统字段与自增主键）
const formColumns = computed(() =>
  props.resource.columns.filter((c) => !c.system && !c.auto)
)

// 状态筛选字典（仅当表本身含 status 字段且有字典时启用）
const statusDict = computed(() => {
  const hasColumn = props.resource.columns.some((c) => c.prop === 'status')
  return hasColumn ? resolveDict(props.resource.key, 'status') : null
})

const isDisabled = (col) => dialog.mode === 'edit' && col.pk

const dictOf = (col) => resolveDict(props.resource.key, col.prop)
const tagOf = (col, row) =>
  resolveTag(props.resource.key, col.prop, row[col.prop])

const currentAuditTag = computed(() => {
  if (!audit.row || !auditField.value) return null
  return resolveTag(props.resource.key, auditField.value, audit.row[auditField.value])
})

const load = async () => {
  loading.value = true
  try {
    const params = { current: query.current, size: query.size }
    if (query.keyword) params.keyword = query.keyword
    if (query.status !== null && query.status !== '') params.status = query.status
    const data = await fetchPage(props.resource.api, params)
    list.value = data?.records || []
    total.value = Number(data?.total || 0)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  query.current = 1
  load()
}

const handleReset = () => {
  query.keyword = ''
  query.status = null
  query.current = 1
  load()
}

const handlePageChange = (page) => {
  query.current = page
  load()
}

const handleSizeChange = (size) => {
  query.size = size
  query.current = 1
  load()
}

const handleAdd = () => {
  dialog.mode = 'add'
  dialog.form = {}
  formColumns.value.forEach((col) => {
    dialog.form[col.prop] = undefined
  })
  dialog.visible = true
}

const handleEdit = (row) => {
  dialog.mode = 'edit'
  dialog.form = JSON.parse(JSON.stringify(row))
  dialog.visible = true
}

const handleSubmit = async () => {
  if (!dialog.form || Object.keys(dialog.form).length === 0) {
    ElMessage.warning('表单为空')
    return
  }
  submitting.value = true
  try {
    if (dialog.mode === 'add') {
      await createOne(props.resource.api, dialog.form)
      ElMessage.success('新增成功')
    } else {
      await updateOne(props.resource.api, dialog.form)
      ElMessage.success('修改成功')
    }
    dialog.visible = false
    load()
  } finally {
    submitting.value = false
  }
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定要删除该条记录吗？', '提示', {
    type: 'warning',
    confirmButtonText: '确定',
    cancelButtonText: '取消'
  })
  await removeOne(props.resource.api, row[primaryKey.value])
  ElMessage.success('删除成功')
  load()
}

const openAudit = (row) => {
  audit.row = row
  audit.value = null
  audit.comment = ''
  audit.visible = true
}

const submitAudit = async () => {
  if (audit.value === null || audit.value === undefined) {
    ElMessage.warning('请选择审核结果')
    return
  }
  auditing.value = true
  try {
    const payload = JSON.parse(JSON.stringify(audit.row))
    payload[auditField.value] = audit.value
    const cfg = auditConfig.value
    if (cfg.commentField && audit.comment) {
      payload[cfg.commentField] = audit.comment
    }
    if (cfg.operatorField) {
      payload[cfg.operatorField] = userStore.userInfo?.id ?? null
    }
    if (cfg.timeField) {
      payload[cfg.timeField] = formatNow()
    }
    await updateOne(props.resource.api, payload)
    ElMessage.success('审核已提交')
    audit.visible = false
    load()
  } finally {
    auditing.value = false
  }
}

function formatNow() {
  const d = new Date()
  const p = (n) => String(n).padStart(2, '0')
  return `${d.getFullYear()}-${p(d.getMonth() + 1)}-${p(d.getDate())} ${p(
    d.getHours()
  )}:${p(d.getMinutes())}:${p(d.getSeconds())}`
}

// 切换资源时重新加载
watch(
  () => props.resource.key,
  () => {
    query.current = 1
    query.keyword = ''
    query.status = null
    load()
  },
  { immediate: true }
)
</script>

<style scoped>
.toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 14px;
}

.toolbar-left {
  display: flex;
  gap: 8px;
}

.pagination {
  margin-top: 16px;
  justify-content: flex-end;
}

.crud-form {
  max-height: 60vh;
  overflow-y: auto;
  padding-right: 8px;
}

.audit-desc {
  margin-bottom: 16px;
}

.audit-form {
  margin-top: 4px;
}
</style>
