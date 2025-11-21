import { defineStore } from 'pinia';
import GroupService from '../api/group.service';

export const useGroupStore = defineStore('group', {
    state: () => ({
        groups: [],
        currentGroup: null,
        loading: false,
        error: null
    }),
    actions: {
        async fetchMyGroups() {
            this.loading = true;
            try {
                const response = await GroupService.getMyGroups();
                this.groups = response.data;
                this.error = null;
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
            } finally {
                this.loading = false;
            }
        },
        async createGroup(groupData) {
            this.loading = true;
            try {
                const response = await GroupService.createGroup(groupData);
                this.groups.push(response.data);
                this.error = null;
                return response.data;
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
                throw error;
            } finally {
                this.loading = false;
            }
        },
        async fetchGroupDetails(id) {
            this.loading = true;
            try {
                const response = await GroupService.getGroup(id);
                this.currentGroup = response.data;
                this.error = null;
            } catch (error) {
                this.error = error.response?.data?.message || error.message;
            } finally {
                this.loading = false;
            }
        },
        async addMember(tripId, memberData) {
            try {
                const response = await GroupService.addMember(tripId, memberData);
                if (this.currentGroup && this.currentGroup.id == tripId) {
                    this.currentGroup.members.push(response.data);
                }
                return response.data;
            } catch (error) {
                throw error;
            }
        }
    }
});
