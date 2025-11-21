import { defineStore } from 'pinia';
import AuthService from '@/api/auth.service';

const user = JSON.parse(localStorage.getItem('user'));
const initialState = user
    ? { status: { loggedIn: true }, user }
    : { status: { loggedIn: false }, user: null };

export const useAuthStore = defineStore('auth', {
    state: () => (initialState),
    actions: {
        async login(user) {
            try {
                const response = await AuthService.login(user);
                this.status.loggedIn = true;
                this.user = response;
                return Promise.resolve(response);
            } catch (error) {
                this.status.loggedIn = false;
                this.user = null;
                return Promise.reject(error);
            }
        },
        logout() {
            AuthService.logout();
            this.status.loggedIn = false;
            this.user = null;
        },
        async register(user) {
            try {
                const response = await AuthService.register(user);
                return Promise.resolve(response);
            } catch (error) {
                return Promise.reject(error);
            }
        }
    }
});
