<template>
  <HeaderNav />
  <div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2 class="text-primary">我的群組</h2>
      <button class="btn btn-success" @click="showModal = true">+ 新增群組</button>
    </div>

    <div class="row">
      <div class="col-md-4 mb-4" v-for="group in groups" :key="group.id">
        <GroupCard :group="group" />
      </div>
    </div>

    <!-- Modal -->
    <div v-if="showModal" class="modal-backdrop" @click="showModal = false">
      <div class="modal-content" @click.stop>
        <h5>新增群組</h5>
        <input v-model="newGroupName" placeholder="群組名稱" />
        <button @click="createGroup">建立</button>
        <button @click="showModal = false">取消</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import HeaderNav from '@/components/HeaderNav.vue'
import GroupCard from '@/components/GroupCard.vue'
import { ref } from 'vue'

const showModal = ref(false)
const newGroupName = ref('')
const groups = ref([
  { id: 1, name: '東京7日遊', memberCount: 4, cover: '/images/tokyo.jpg' }
])

function createGroup() {
  if (newGroupName.value) {
    groups.value.push({
      id: groups.value.length + 1,
      name: newGroupName.value,
      memberCount: 1,
      cover: '/images/default.jpg'
    })
    newGroupName.value = ''
    showModal.value = false
  }
}
</script>

<style scoped>
.modal-backdrop {
  position: fixed; top: 0; left: 0; right: 0; bottom: 0;
  background: rgba(0,0,0,0.5); display: flex; justify-content: center; align-items: center;
}
.modal-content {
  background: white; padding: 20px; border-radius: 8px; width: 300px;
}
</style>