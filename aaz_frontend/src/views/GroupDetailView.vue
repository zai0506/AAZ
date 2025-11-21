<template>
  <HeaderNav />
  
  <div class="container mt-4" v-if="group">
    <div class="d-flex align-items-center mb-3">
        <button class="btn btn-outline-secondary me-3" @click="goBack">&lt; 返回</button>
        <h2>{{ group.name }}</h2>
        <span class="badge bg-info ms-2">{{ group.tripCode }}</span>
    </div>

    <div class="card mb-4">
        <div class="card-body">
            <p class="card-text">{{ group.bulletin || '暫無公告' }}</p>
            <p class="text-muted small">主要貨幣: {{ group.baseCurrency }}</p>
        </div>
    </div>

    <ul class="nav nav-tabs mb-4">
      <li class="nav-item">
        <a class="nav-link" :class="{ active: activeTab === 'transactions' }" href="#" @click.prevent="activeTab = 'transactions'">明細</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" :class="{ active: activeTab === 'members' }" href="#" @click.prevent="activeTab = 'members'">成員</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" :class="{ active: activeTab === 'settlement' }" href="#" @click.prevent="activeTab = 'settlement'">結算</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" :class="{ active: activeTab === 'stats' }" href="#" @click.prevent="activeTab = 'stats'">統計</a>
      </li>
    </ul>

    <!-- Tab Content -->
    <div v-if="activeTab === 'transactions'">
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h4 class="text-secondary mb-0">支出明細</h4>
            <button class="btn btn-success" @click="openAddExpenseModal">+ 記一筆</button>
        </div>
        
        <div v-if="transactionStore.loading" class="text-center">
            <div class="spinner-border" role="status"></div>
        </div>
        
        <div v-else-if="transactions.length === 0" class="text-center text-muted py-4">
            尚無支出紀錄，快來記一筆吧！
        </div>

        <div class="list-group" v-else>
            <div class="list-group-item list-group-item-action" v-for="txn in transactions" :key="txn.id">
                <div class="d-flex w-100 justify-content-between">
                    <h5 class="mb-1">{{ txn.title }}</h5>
                    <small class="text-muted">{{ txn.date }}</small>
                </div>
                <p class="mb-1">
                    <span class="badge bg-primary me-2">{{ txn.category }}</span>
                    {{ txn.payerName }} 付了 <strong>{{ txn.amount }} {{ txn.currency }}</strong>
                </p>
                <small class="text-muted" v-if="txn.currency !== group.baseCurrency">
                    (約 {{ txn.convertedAmount }} {{ group.baseCurrency }})
                </small>
            </div>
        </div>
    </div>

    <div v-if="activeTab === 'members'">
        <div class="list-group">
            <div class="list-group-item d-flex justify-content-between align-items-center" v-for="member in group.members" :key="member.id">
                <span>{{ member.displayName }} <span v-if="member.isCreator" class="badge bg-warning text-dark">主辦人</span></span>
                <span class="text-muted" v-if="member.userId">已連結</span>
                <span class="text-muted" v-else>虛擬成員</span>
            </div>
        </div>
        <button class="btn btn-primary mt-3" @click="openAddMemberModal">+ 新增成員</button>
    </div>
    
    <div v-if="activeTab === 'settlement'">
        <div v-if="loadingReport" class="text-center py-4">
            <div class="spinner-border" role="status"></div>
        </div>
        <div v-else-if="balanceReport">
            <h4 class="mt-4 mb-3">結算建議</h4>
            <div class="card mb-4" v-if="balanceReport.suggestedDebts.length > 0">
                <ul class="list-group list-group-flush">
                    <li class="list-group-item" v-for="(debt, index) in balanceReport.suggestedDebts" :key="index">
                        <div class="d-flex align-items-center">
                            <span class="fw-bold text-danger">{{ debt.fromMemberName }}</span>
                            <span class="mx-2">應支付給</span>
                            <span class="fw-bold text-success">{{ debt.toMemberName }}</span>
                            <span class="ms-auto fw-bold">{{ debt.amount }} {{ debt.currency }}</span>
                        </div>
                    </li>
                </ul>
            </div>
            <div v-else class="alert alert-success">
                目前沒有需要結算的債務！
            </div>

            <h5 class="mt-4 mb-3">成員餘額</h5>
            <div class="table-responsive">
                <table class="table table-bordered">
                    <thead>
                        <tr>
                            <th>成員</th>
                            <th>餘額 ({{ group.baseCurrency }})</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="mb in balanceReport.memberBalances" :key="mb.memberId">
                            <td>{{ mb.memberName }}</td>
                            <td :class="mb.balance >= 0 ? 'text-success' : 'text-danger'">
                                {{ mb.balance >= 0 ? '+' : '' }}{{ mb.balance }}
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <div v-if="activeTab === 'stats'">
        <div v-if="loadingReport" class="text-center py-4">
            <div class="spinner-border" role="status"></div>
        </div>
        <div v-else-if="statsReport">
            <div class="card text-center mb-4">
                <div class="card-body">
                    <h5 class="card-title text-muted">總支出</h5>
                    <h2 class="card-text text-primary">{{ statsReport.totalExpense }} {{ statsReport.currency }}</h2>
                </div>
            </div>

            <h5 class="mb-3">類別統計</h5>
            <div class="mb-4">
                <div v-for="cat in statsReport.categoryStats" :key="cat.category" class="mb-2">
                    <div class="d-flex justify-content-between mb-1">
                        <span>{{ cat.category }}</span>
                        <span>{{ cat.amount }} ({{ cat.percentage.toFixed(1) }}%)</span>
                    </div>
                    <div class="progress">
                        <div class="progress-bar" role="progressbar" :style="{ width: cat.percentage + '%' }"></div>
                    </div>
                </div>
            </div>

            <h5 class="mb-3">誰付了錢？</h5>
            <div>
                <div v-for="mem in statsReport.memberStats" :key="mem.memberName" class="mb-2">
                    <div class="d-flex justify-content-between mb-1">
                        <span>{{ mem.memberName }}</span>
                        <span>{{ mem.amount }} ({{ mem.percentage.toFixed(1) }}%)</span>
                    </div>
                    <div class="progress">
                        <div class="progress-bar bg-info" role="progressbar" :style="{ width: mem.percentage + '%' }"></div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <AddExpenseModal 
        ref="addExpenseModalRef" 
        :members="group.members" 
        :currencies="currencies"
        @submit="handleAddExpense" 
    />
  </div>
  <div v-else class="container mt-4 text-center">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
  </div>

  <!-- Add Member Modal -->
  <div class="modal fade" id="addMemberModal" tabindex="-1" aria-hidden="true">
      <div class="modal-dialog">
        <div class="modal-content">
          <div class="modal-header">
            <h5 class="modal-title">新增成員</h5>
            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
          </div>
          <div class="modal-body">
            <div class="mb-3">
              <label for="memberName" class="form-label">成員名稱 (顯示用)</label>
              <input type="text" class="form-control" id="memberName" v-model="newMember.displayName" placeholder="例如：小明">
            </div>
            <div class="mb-3">
              <label for="memberEmail" class="form-label">連結使用者 Email (選填)</label>
              <input type="email" class="form-control" id="memberEmail" v-model="newMember.email" placeholder="若對方已註冊，可輸入 Email 連結">
            </div>
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
            <button type="button" class="btn btn-primary" @click="handleAddMember">新增</button>
          </div>
        </div>
      </div>
    </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useGroupStore } from '@/stores/group';
import { useTransactionStore } from '@/stores/transaction';
import HeaderNav from '@/components/HeaderNav.vue';
import AddExpenseModal from '@/components/AddExpenseModal.vue';
import { Modal } from 'bootstrap';

import ReportService from '@/api/report.service';

const route = useRoute();
const router = useRouter();
const groupStore = useGroupStore();
const transactionStore = useTransactionStore();

const groupId = route.params.id;
const activeTab = ref('transactions');
const newMember = ref({ displayName: '', email: '' });
let modalInstance = null;
const addExpenseModalRef = ref(null);

const currencies = ['TWD', 'USD', 'JPY', 'EUR', 'KRW', 'CNY', 'HKD'];

const balanceReport = ref(null);
const statsReport = ref(null);
const loadingReport = ref(false);

onMounted(async () => {
    if (groupId) {
        await groupStore.fetchGroupDetails(groupId);
        await transactionStore.fetchTransactions(groupId);
    }
    const modalEl = document.getElementById('addMemberModal');
    if (modalEl) {
        modalInstance = new Modal(modalEl);
    }
});

const group = computed(() => groupStore.currentGroup);
const transactions = computed(() => transactionStore.transactions);

// Watch activeTab to fetch report when switching to settlement or stats
import { watch } from 'vue';
watch(activeTab, async (newTab) => {
    if (newTab === 'settlement') {
        loadingReport.value = true;
        try {
            const response = await ReportService.getBalanceReport(groupId);
            balanceReport.value = response.data;
        } catch (error) {
            console.error(error);
        } finally {
            loadingReport.value = false;
        }
    } else if (newTab === 'stats') {
        loadingReport.value = true;
        try {
            const response = await ReportService.getStatsReport(groupId);
            statsReport.value = response.data;
        } catch (error) {
            console.error(error);
        } finally {
            loadingReport.value = false;
        }
    }
});

function goBack() {
    router.push('/home');
}

function openAddMemberModal() {
    newMember.value = { displayName: '', email: '' };
    if (modalInstance) modalInstance.show();
}

async function handleAddMember() {
    if (!newMember.value.displayName && !newMember.value.email) {
        alert('請輸入名稱或 Email');
        return;
    }
    try {
        await groupStore.addMember(groupId, newMember.value);
        if (modalInstance) modalInstance.hide();
    } catch (error) {
        alert('新增成員失敗: ' + error);
    }
}

function openAddExpenseModal() {
    if (addExpenseModalRef.value) {
        addExpenseModalRef.value.show();
    }
}

async function handleAddExpense(payload) {
    try {
        await transactionStore.addExpense(groupId, payload);
        if (addExpenseModalRef.value) {
            addExpenseModalRef.value.hide();
        }
    } catch (error) {
        alert('新增支出失敗: ' + error);
    }
}
</script>

<style scoped>
/* Add any specific styles here */
</style>