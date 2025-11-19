<template>
  <div class="mt-4">
    <h4 class="text-secondary">結算報告</h4>
    <p class="text-muted">這裡是計算後誰該給誰錢的結果。</p>
    <div class="text-center mt-3">
      <router-link :to="`/group/${$route.params.id}`" class="btn btn-light btn-sm">回到群組</router-link>
    </div>
  </div>
</template>

<script setup>
</script>