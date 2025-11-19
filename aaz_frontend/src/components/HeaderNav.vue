<template>
  <nav class="navbar navbar-expand-lg" style="background: linear-gradient(90deg, #a8e6cf, #dcedc1);">
    <div class="container-fluid">
      <a class="navbar-brand fw-bold text-success">AAZ 旅遊分帳系統</a>
      
      <!-- User Dropdown -->
      <div class="dropdown">
        <a @click.prevent="toggleMenu" class="d-flex align-items-center text-decoration-none text-dark dropdown-toggle" href="#" role="button">
          <img :src="userStore.avatar" class="rounded-circle me-2" style="width: 35px;">
          <span class="me-3">{{ userStore.name }}</span>
        </a>

        <ul class="dropdown-menu dropdown-menu-end" :class="{ show: isMenuOpen }">
          <li>
            <router-link to="/" class="dropdown-item">首頁</router-link>
          </li>
          <li>
            <button class="dropdown-item" type="button">登出</button>
          </li>
        </ul>
      </div>

    </div>
  </nav>
</template>

<script setup>
import { ref } from 'vue';
import { useUserStore } from '@/stores/user';

const userStore = useUserStore();
const isMenuOpen = ref(false);

const toggleMenu = () => {
  isMenuOpen.value = !isMenuOpen.value;
};

// Optional: Add a click-outside-to-close listener
// This is a more advanced feature we can add later if needed.
</script>

<style scoped>
.dropdown-menu.show {
  display: block;
}
</style>