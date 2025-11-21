import { defineStore } from 'pinia';
import TransactionService from '../api/transaction.service';

export const useTransactionStore = defineStore('transaction', {
    state: () => ({
        transactions: [],
        loading: false,
        error: null
    }),
    actions: {
        async fetchTransactions(tripId) {
            this.loading = true;
            try {
                const response = await TransactionService.getTransactions(tripId);
                this.transactions = response.data;
                this.error = null;
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
            } finally {
                this.loading = false;
            }
        },
        async addExpense(tripId, expenseData) {
            this.loading = true;
            try {
                const response = await TransactionService.addExpense(tripId, expenseData);
                this.transactions.unshift(response.data); // Add to top
                this.error = null;
                return response.data;
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
                throw error;
            } finally {
                this.loading = false;
            }
        }
    }
});
