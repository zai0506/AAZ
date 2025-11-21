<template>
  <div class="auth-container">
    <div class="auth-card">
      <h1>註冊</h1>
      <form @submit.prevent="handleRegister" v-if="!successful">
        <div class="form-group">
          <label for="nickname">暱稱</label>
          <input type="text" id="nickname" v-model="nickname" required>
        </div>
        <div class="form-group">
          <label for="email">電子郵件</label>
          <input type="email" id="email" v-model="email" required>
        </div>
        <div class="form-group">
          <label for="password">密碼</label>
          <input type="password" id="password" v-model="password" required>
        </div>
        
        <div v-if="message" class="alert" :class="successful ? 'alert-success' : 'alert-danger'" role="alert">
          {{ message }}
        </div>

        <button type="submit" class="btn-submit" :disabled="loading">
          <span v-if="loading" class="spinner-border spinner-border-sm"></span>
          <span>註冊</span>
        </button>
      </form>
      <div v-else class="alert alert-success">
        {{ message }} <br>
        即將跳轉至登入頁面...
      </div>
      <div class="switch-auth">
        <p>已經有帳號了？ <router-link to="/login">登入</router-link></p>
      </div>
    </div>
  </div>
</template>


<script setup>
import { ref } from 'vue';
import { useAuthStore } from '@/stores/auth';
import { useRouter } from 'vue-router';

const authStore = useAuthStore();
const router = useRouter();

const nickname = ref('');
const email = ref('');
const password = ref('');
const loading = ref(false);
const message = ref('');
const successful = ref(false);

async function handleRegister() {
  loading.value = true;
  message.value = '';
  successful.value = false;
  
  try {
    const data = await authStore.register({
      nickname: nickname.value,
      email: email.value,
      password: password.value
    });
    message.value = data.message;
    successful.value = true;
    loading.value = false;
    // Optional: Redirect to login after short delay
    setTimeout(() => {
      router.push('/login');
    }, 2000);
  } catch (error) {
    message.value = (error.response && error.response.data && error.response.data.message) ||
                    error.message ||
                    error.toString();
    successful.value = false;
    loading.value = false;
  }
}
</script>

<style scoped>
.auth-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #f0f2f5;
}

.auth-card {
  background: #fff;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 400px;
  text-align: center;
}

h1 {
  margin-bottom: 1.5rem;
  color: #333;
}

.form-group {
  margin-bottom: 1rem;
  text-align: left;
}

label {
  display: block;
  margin-bottom: 0.5rem;
  color: #555;
}

input {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #ccc;
  border-radius: 4px;
  box-sizing: border-box;
}

.btn-submit {
  width: 100%;
  padding: 0.75rem;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  margin-top: 1rem;
}

.btn-submit:hover {
  background-color: #0056b3;
}

.switch-auth {
  margin-top: 1.5rem;
}

.switch-auth p {
  color: #555;
}

.switch-auth a {
  color: #007bff;
  text-decoration: none;
}

.switch-auth a:hover {
  text-decoration: underline;
}
</style>
