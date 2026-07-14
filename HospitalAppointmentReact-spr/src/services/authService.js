import api from "../api/axios";
import { ENDPOINTS } from "../constants/api";

const authService = {
  login(data) {
    return api.post(ENDPOINTS.AUTH.LOGIN, data).then((res) => res.data);
  },

  register(data) {
    return api.post(ENDPOINTS.AUTH.REGISTER, data).then((res) => res.data);
  },

  forgotPassword(data) {
    return api
      .put(ENDPOINTS.AUTH.FORGOT_PASSWORD, data)
      .then((res) => res.data);
  },

  changePassword(data) {
    return api
      .put(ENDPOINTS.AUTH.CHANGE_PASSWORD, data)
      .then((res) => res.data);
  },
};

export default authService;