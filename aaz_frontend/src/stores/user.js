// src/stores/user.js
import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', {
  state: () => ({
    id: 1,
    name: 'Zack',
    avatar: '/images/avatar1.jpg'
  })
})