<template>
  <div class="mt-4">
    <h4 class="text-secondary">搜尋支出</h4>
    <p class="text-muted">在這裡可以搜尋這個群組的支出紀錄。</p>
    <div class="input-group mb-3">
      <input type="text" class="form-control" placeholder="輸入關鍵字...">
      <button class="btn btn-outline-primary" type="button">搜尋</button>
    </div>
    <div class="text-center mt-3">
      <router-link :to="`/group/${$route.params.id}`" class="btn btn-light btn-sm">回到群組</router-link>
    </div>
  </div>
</template>

<script setup>
</script>