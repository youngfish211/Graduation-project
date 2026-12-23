<template>
  <div class="resource-page">
    <template v-if="resource">
      <div class="page-header">
        <div class="page-title">
          <span>{{ moduleTitle }} / {{ resource.title }}</span>
          <el-tag v-if="auditConfig" type="warning" size="small" effect="plain" class="audit-badge">
            支持{{ auditConfig.title }}
          </el-tag>
        </div>
        <div class="page-desc">
          数据表：<code>{{ resource.key }}</code> · 接口：<code>{{ resource.api }}</code>
        </div>
      </div>
      <CrudTable :resource="resource" />
    </template>
    <el-empty v-else description="未找到对应的资源" />
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { findResource } from '@/config/adminModules'
import { getAuditConfig } from '@/config/audit'
import CrudTable from '@/components/CrudTable.vue'

const route = useRoute()

const resource = computed(() => findResource(route.meta.resourceKey))
const moduleTitle = computed(() => route.meta.moduleTitle || '')
const auditConfig = computed(() =>
  resource.value ? getAuditConfig(resource.value.key) : null
)
</script>

<style scoped>
.page-header {
  margin-bottom: 12px;
}

.page-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 18px;
  font-weight: 600;
  color: #1f2d3d;
}

.audit-badge {
  font-weight: 400;
}

.page-desc {
  margin-top: 4px;
  font-size: 12px;
  color: #909399;
}

.page-desc code {
  background-color: #f5f7fa;
  padding: 1px 6px;
  border-radius: 4px;
  color: #409eff;
}
</style>
