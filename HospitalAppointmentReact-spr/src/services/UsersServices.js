import api from "../api/axios";
import { ENDPOINTS } from "../constants/api";

const UsersServices = {

    getAllUsers() {
        return api.get(
            ENDPOINTS.USERS.ALL
        );
    },

    getUserById(id) {
        return api.get(
            ENDPOINTS.USERS.BY_ID(id)
        );
    },

    createUser(data) {
        return api.post(
            ENDPOINTS.USERS.CREATE,
            data
        );
    },

    updateUser(id, data) {
        return api.put(
            ENDPOINTS.USERS.UPDATE(id),
            data
        );
    },

    deleteUser(id) {
        return api.delete(
            ENDPOINTS.USERS.DELETE(id)
        );
    }

};

export default UsersServices;