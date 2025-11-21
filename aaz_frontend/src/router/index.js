import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import GroupDetailView from '../views/GroupDetailView.vue'
import GroupMembersView from '../views/GroupMembersView.vue'
import GroupSearchView from '../views/GroupSearchView.vue'
import SettlementView from '../views/SettlementView.vue'
import StatsView from '../views/StatsView.vue'
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'

const routes = [
  { path: '/home', component: HomeView },
  { path: '/', redirect: '/login' },
  { path: '/login', component: LoginView },
  { path: '/register', component: RegisterView },
  {
    path: '/group/:id',
    component: GroupDetailView,
    // redirect removed to allow empty initial state
    children: [
      { path: 'members', component: GroupMembersView },
      { path: 'search', component: GroupSearchView },
      { path: 'settlement', component: SettlementView },
      { path: 'stats', component: StatsView }
    ]
  }
]

export default createRouter({
  history: createWebHistory(),
  routes
})