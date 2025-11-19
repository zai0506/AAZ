<template>
  <div class="mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="text-secondary">群組成員</h4>
      <button class="btn btn-outline-secondary btn-sm">編輯成員</button>
    </div>
    <ul class="list-group">
      <li v-for="member in members" :key="member.id" class="list-group-item d-flex align-items-center">
        <img :src="member.avatar" class="rounded-circle me-3" style="width: 40px; height: 40px;">
        <span>{{ member.name }}</span>
      </li>
    </ul>
    <div class="text-center mt-3">
      <router-link :to="`/group/${$route.params.id}`" class="btn btn-light btn-sm">回到群組</router-link>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';

// Fake data for now
const members = ref([
  { id: 1, name: 'Zack', avatar: '/images/avatar1.jpg' },
  { id: 2, name: 'Alice', avatar: '/images/avatar2.jpg' },
  { id: 3, name: 'Bob', avatar: '/images/avatar3.jpg' },
]);
</script>