import axios from './axios';

class TransactionService {
    getTransactions(tripId) {
        return axios.get(`/trips/${tripId}/transactions`);
    }

    addExpense(tripId, expenseData) {
        return axios.post(`/trips/${tripId}/expenses`, expenseData);
    }

    // Future: addIncome, addTransfer
}

export default new TransactionService();
