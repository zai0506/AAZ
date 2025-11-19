<template>
  <HeaderNav />
  <div class="container mt-4">
    <div class="p-4 mb-4 bg-light rounded-3">
      <h2 class="display-6 fw-bold">{{ group.name }}</h2>
    </div>

    <!-- Function Bar -->
    <ul class="nav nav-pills nav-fill mb-4">
      <li class="nav-item">
        <router-link :to="`/group/${$route.params.id}/members`" class="nav-link" active-class="active">成員</router-link>
      </li>
      <li class="nav-item">
        <router-link :to="`/group/${$route.params.id}/settlement`" class="nav-link" active-class="active">結算</router-link>
      </li>
      <li class="nav-item">
        <router-link :to="`/group/${$route.params.id}/stats`" class="nav-link" active-class="active">統計</router-link>
      </li>
      <li class="nav-item">
        <router-link :to="`/group/${$route.params.id}/search`" class="nav-link" active-class="active">搜尋</router-link>
      </li>
    </ul>

    <!-- Conditional Content Area -->
    <!-- If a child route like 'members' or 'search' is active, show the router-view -->
    <router-view v-if="isFunctionPageActive" />

    <!-- Otherwise, show the main transaction list -->
    <div v-else>
      <hr class="my-4">
      <h4 class="text-secondary">支出明細</h4>
      <p class="text-muted">這裡是該群組的所有支出紀錄。</p>
      <!-- Transaction list will be rendered here -->
    </div>

  </div>
</template>

<script setup>
import HeaderNav from '@/components/HeaderNav.vue';
import { ref, computed } from 'vue';
import { useRoute } from 'vue-router';

const route = useRoute();

// A function page is active if the route has more than one matched record
// (the parent /group/:id and the child e.g. /members)
const isFunctionPageActive = computed(() => route.matched.length > 1);

// Fake data for now
const group = ref({ name: '東京7日遊' });
</script>