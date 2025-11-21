<template>
  <HeaderNav />
  <div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2 class="text-primary">我的群組</h2>
      <button class="btn btn-success" @click="openCreateModal">+ 新增群組</button>
    </div>

    <div class="row">
      <div class="col-12 text-center" v-if="groupStore.loading">
          <div class="spinner-border" role="status">
            <span class="visually-hidden">Loading...</span>
          </div>
      </div>
      <div class="col-12 text-center" v-if="!groupStore.loading && groupStore.groups.length === 0">
          <p class="text-muted">目前沒有群組，請建立一個！</p>
      </div>
      <div class="col-md-4 mb-4" v-for="group in groupStore.groups" :key="group.id">
        <GroupCard :group="group" @click="goToGroup(group.id)" />
      </div>
    </div>

    <!-- Modal -->
    <div class="modal fade" id="createGroupModal" tabindex="-1" aria-hidden="true">
      <div class="modal-dialog">
        <div class="modal-content">
          <div class="modal-header">
            <h5 class="modal-title">建立新群組</h5>
            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
          </div>
          <div class="modal-body">
            <div class="mb-3">
              <label for="groupName" class="form-label">群組名稱</label>
              <input type="text" class="form-control" id="groupName" v-model="newGroup.name" placeholder="例如：東京五日遊">
            </div>
            <div class="mb-3">
              <label for="currency" class="form-label">主要貨幣</label>
              <select class="form-select" id="currency" v-model="newGroup.baseCurrency">
                <option v-for="curr in currencies" :key="curr" :value="curr">{{ curr }}</option>
              </select>
            </div>
            <div class="mb-3">
              <label for="bulletin" class="form-label">公告欄</label>
              <textarea class="form-control" id="bulletin" v-model="newGroup.bulletin" rows="3"></textarea>
            </div>
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
            <button type="button" class="btn btn-primary" @click="handleCreateGroup" :disabled="groupStore.loading">建立</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useGroupStore } from '@/stores/group';
import { useRouter } from 'vue-router';
import HeaderNav from '@/components/HeaderNav.vue';
import GroupCard from '@/components/GroupCard.vue';
import { Modal } from 'bootstrap';

const groupStore = useGroupStore();
const router = useRouter();

const newGroup = ref({
  name: '',
  baseCurrency: 'TWD',
  bulletin: ''
});
const currencies = ['TWD', 'USD', 'JPY', 'EUR', 'KRW', 'CNY', 'HKD'];
let modalInstance = null;

onMounted(() => {
  groupStore.fetchMyGroups();
  const modalEl = document.getElementById('createGroupModal');
  if (modalEl) {
      modalInstance = new Modal(modalEl);
  }
});

function openCreateModal() {
  newGroup.value = { name: '', baseCurrency: 'TWD', bulletin: '' };
  if (modalInstance) modalInstance.show();
}

async function handleCreateGroup() {
  if (!newGroup.value.name) {
      alert('請輸入群組名稱');
      return;
  }
  try {
    await groupStore.createGroup(newGroup.value);
    if (modalInstance) modalInstance.hide();
  } catch (error) {
    alert('建立群組失敗: ' + error);
  }
}

function goToGroup(id) {
  router.push(`/group/${id}`);
}
</script>

<style scoped>
.modal-backdrop {
    /* Bootstrap handles backdrop */
}
</style>