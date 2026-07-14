import api from "../api/axios";
import { ENDPOINTS } from "../constants/api";

const AppointmentsServices = {

    getAllAppointments() {
        return api.get(ENDPOINTS.APPOINTMENTS.ALL)
            .then(res => res.data);
    },

    getAppointmentById(id) {
        return api.get(ENDPOINTS.APPOINTMENTS.BY_ID(id))
            .then(res => res.data);
    },

    createAppointment(data) {
        return api.post(
            ENDPOINTS.APPOINTMENTS.CREATE,
            data
        ).then(res => res.data);
    },

    updateAppointment(id, data) {
        return api.put(
            ENDPOINTS.APPOINTMENTS.UPDATE(id),
            data
        ).then(res => res.data);
    },

    deleteAppointment(id) {
        return api.delete(
            ENDPOINTS.APPOINTMENTS.DELETE(id)
        ).then(res => res.data);
    }

};

export default AppointmentsServices;