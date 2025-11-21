<template>
  <div class="modal fade" id="addExpenseModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-lg">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">新增支出</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="handleSubmit">
            <div class="row mb-3">
              <div class="col-md-8">
                <label class="form-label">標題</label>
                <input type="text" class="form-control" v-model="form.title" required placeholder="例如：午餐、車票">
              </div>
              <div class="col-md-4">
                <label class="form-label">類別</label>
                <select class="form-select" v-model="form.category">
                  <option value="FOOD">飲食</option>
                  <option value="TRANSPORT">交通</option>
                  <option value="ACCOMMODATION">住宿</option>
                  <option value="TICKET">票券</option>
                  <option value="SHOPPING">購物</option>
                  <option value="OTHER">其他</option>
                </select>
              </div>
            </div>

            <div class="row mb-3">
              <div class="col-md-6">
                <label class="form-label">金額</label>
                <input type="number" class="form-control" v-model="form.amount" required min="0" step="0.01">
              </div>
              <div class="col-md-6">
                <label class="form-label">幣別</label>
                <select class="form-select" v-model="form.currency">
                  <option v-for="curr in currencies" :key="curr" :value="curr">{{ curr }}</option>
                </select>
              </div>
            </div>

            <div class="mb-3">
              <label class="form-label">誰付的錢？</label>
              <select class="form-select" v-model="form.paidByMemberId" required>
                <option v-for="member in members" :key="member.id" :value="member.id">
                  {{ member.displayName }}
                </option>
              </select>
            </div>

            <div class="mb-3">
              <label class="form-label">日期</label>
              <input type="date" class="form-control" v-model="form.expenseDate" required>
            </div>

            <div class="mb-3">
              <label class="form-label">分帳方式 (目前僅支援平均分攤)</label>
              <div class="form-check">
                <input class="form-check-input" type="checkbox" checked disabled>
                <label class="form-check-label">所有成員平均分攤</label>
              </div>
            </div>
          </form>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
          <button type="button" class="btn btn-primary" @click="handleSubmit">儲存</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue';
import { Modal } from 'bootstrap';

const props = defineProps({
  members: { type: Array, default: () => [] },
  currencies: { type: Array, default: () => ['TWD', 'USD', 'JPY', 'EUR'] }
});

const emit = defineEmits(['submit']);

const form = ref({
  title: '',
  category: 'FOOD',
  amount: '',
  currency: 'TWD',
  paidByMemberId: '',
  expenseDate: new Date().toISOString().split('T')[0],
  notes: ''
});

let modalInstance = null;

onMounted(() => {
  const modalEl = document.getElementById('addExpenseModal');
  if (modalEl) {
    modalInstance = new Modal(modalEl);
  }
});

// Set default payer when members load
watch(() => props.members, (newMembers) => {
  if (newMembers.length > 0 && !form.value.paidByMemberId) {
    form.value.paidByMemberId = newMembers[0].id;
  }
}, { immediate: true });

function show() {
  if (modalInstance) modalInstance.show();
}

function hide() {
  if (modalInstance) modalInstance.hide();
}

function handleSubmit() {
  if (!form.value.title || !form.value.amount || !form.value.paidByMemberId) {
    alert('請填寫完整資訊');
    return;
  }
  
  // Construct payload
  const payload = {
    ...form.value,
    // Default split: Equal split among all members
    splits: props.members.map(m => ({
      memberId: m.id,
      amount: (form.value.amount / props.members.length).toFixed(2) // Backend should handle precision better, but this is for display
    }))
  };
  
  emit('submit', payload);
}

defineExpose({ show, hide });
</script>
