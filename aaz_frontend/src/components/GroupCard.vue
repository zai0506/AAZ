<template>
  <div class="card shadow-sm h-100 border-0">
    <img :src="group.cover" class="card-img-top" style="height: 160px; object-fit: cover;">
    <div class="card-body">
      <h5 class="card-title mb-1">{{ group.name }}</h5>
      <p class="text-muted small">共 {{ group.memberCount }} 人</p>
      <router-link :to="'/group/' + group.id" class="btn btn-outline-primary w-100 btn-sm">
        進入群組
      </router-link>
    </div>
  </div>
</template>

<script>
export default {
  props: ['group']
}
</script>