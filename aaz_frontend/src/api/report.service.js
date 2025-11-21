import axios from './axios';

class ReportService {
    getBalanceReport(tripId) {
        return axios.get(`/trips/${tripId}/reports/balance`);
    }

    getStatsReport(tripId) {
        return axios.get(`/trips/${tripId}/reports/stats`);
    }
}

export default new ReportService();
