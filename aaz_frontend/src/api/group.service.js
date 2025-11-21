import axios from './axios';

class GroupService {
    createGroup(group) {
        return axios.post('/trips', group);
    }

    getMyGroups() {
        return axios.get('/trips');
    }

    getGroup(id) {
        return axios.get(`/trips/${id}`);
    }

    addMember(tripId, member) {
        return axios.post(`/trips/${tripId}/members`, member);
    }
}

export default new GroupService();
