export const API_BASE_URL = import.meta.env.VITE_API_BASE_URL;

export const ENDPOINTS = {

   AUTH: {
    LOGIN: "/auth/login",
    REGISTER: "/auth/register",
    FORGOT_PASSWORD: "/auth/forgot-password",
    CHANGE_PASSWORD: "/auth/change-password",
    PROFILE: "/auth/me",
},

USERS: {
    ALL: "/users",
    BY_ID: (id) => `/users/${id}`,
    CREATE: "/users",
    UPDATE: (id) => `/users/${id}`,
    DELETE: (id) => `/users/${id}`,
},

DEPARTMENTS: {
    ALL: "/departments",
    BY_ID: (id) => `/departments/${id}`,
    CREATE: "/departments",
    UPDATE: (id) => `/departments/${id}`,
    DELETE: (id) => `/departments/${id}`,
},

DOCTORS: {
    ALL: "/doctors",
    BY_ID: (id) => `/doctors/${id}`,
    CREATE: "/doctors",
    UPDATE: (id) => `/doctors/${id}`,
    DELETE: (id) => `/doctors/${id}`,
},

PATIENTS: {
    ALL: "/patients",
    BY_ID: (id) => `/patients/${id}`,
    CREATE: "/patients",
    UPDATE: (id) => `/patients/${id}`,
    DELETE: (id) => `/patients/${id}`,
},

APPOINTMENTS: {
    ALL: "/appointments",
    BY_ID: (id) => `/appointments/${id}`,
    CREATE: "/appointments",
    UPDATE: (id) => `/appointments/${id}`,
    DELETE: (id) => `/appointments/${id}`,
},
CONTACTS: {
    ALL: "/contacts",
    BY_ID: (id) => `/contacts/${id}`,
    CREATE: "/contacts",
    DELETE: (id) => `/contacts/${id}`,
  },

};