<template>
  <div class="auth-container">
    <div class="auth-card">
      <h1>註冊</h1>
      <form @submit.prevent="handleRegister">
        <div class="form-group">
          <label for="username">使用者名稱</label>
          <input type="text" id="username" v-model="username" required>
        </div>
        <div class="form-group">
          <label for="password">密碼</label>
          <input type="password" id="password" v-model="password" required>
        </div>
        <div class="form-group">
          <label for="confirm-password">確認密碼</label>
          <input type="password" id="confirm-password" v-model="confirmPassword" required>
        </div>
        <button type="submit" class="btn-submit">註冊</button>
      </form>
      <div class="switch-auth">
        <p>已經有帳號了？ <router-link to="/login">登入</router-link></p>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      username: '',
      email: '',
      password: '',
      confirmPassword: ''
    };
  },
  methods: {
    handleRegister() {
      if (this.password !== this.confirmPassword) {
        alert('密碼不一致！');
        return;
      }
      // 註冊邏輯
      console.log('Username:', this.username, 'Email:', this.email, 'Password:', this.password);
      // 註冊成功後導向登入頁
      this.$router.push('/login');
    }
  }
};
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
