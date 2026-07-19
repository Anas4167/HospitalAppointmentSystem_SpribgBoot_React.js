import { Routes, Route } from "react-router-dom";

import PublicLayout from "../layouts/PublicLayout";
import PrivateLayout from "../layouts/PrivateLayout";

import ProtectedRoute from "./ProtectedRoute";
import { ROLES } from "../constants/roles";


// Public Pages
import Home from "../pages/Home";
import About from "../pages/About";
import Services from "../pages/Services";
import Booking from "../pages/Booking";
import Contacts from "../pages/contacts/Contact";
import ContactsForm from "../components/ContactsForm";


// Auth Pages
import Login from "../pages/auth/Login";
import Register from "../pages/auth/Register";
import ForgotPassword from "../pages/auth/ForgotPassword";
import ChangePassword from "../pages/auth/ChangePassword";


// Private Pages
import Dashboard from "../pages/dashboard/Dashboard";

import Departments from "../pages/departments/Departments";
import Doctors from "../pages/doctors/Doctors";
import Patients from "../pages/patients/Patients";
import Users from "../pages/users/Users";

import Appointments from "../pages/appointments/Appointments";


// Error Pages
import NotFound from "../pages/NotFound";
import Unauthorized from "../pages/Unauthorized";
import Profile from "../pages/profile/Profile";


const AppRoute = () => {


return (

<Routes>


{/* public routes */}

<Route element={<PublicLayout />}>

<Route path="/" element={<Home />} />

<Route path="/about" element={<About />} />

<Route path="/services" element={<Services />} />

<Route path="/booking" element={<Booking />} />

<Route path="/contactForm" element={<ContactsForm />} />


{/* Authentication */}

<Route path="/login" element={<Login />} />

<Route path="/register" element={<Register />} />

<Route path="/forgot-password" element={<ForgotPassword />}/>

<Route path="/change-password" element={<ChangePassword />}/>

</Route>

{/* private routes */}

<Route element={ 
  <ProtectedRoute> 
    <PrivateLayout />
    </ProtectedRoute>
} >


<Route path="/dashboard" element={<Dashboard />} />

<Route path="/departments" element={<Departments />}/>

<Route path="/doctors" element={<Doctors />}/>

<Route path="/patients" element={<Patients />}/>

<Route path="/users" element={<Users />}/>

<Route path="/appointments" element={<Appointments />}/>

<Route path="/contact" element={<Contacts />} />

<Route path="/profile" element={<Profile/>}/>

</Route>

{/* error routes */}
<Route path="/unauthorized" element={<Unauthorized />}/>

<Route path="*" element={<NotFound />} />

</Routes>


);

};


export default AppRoute;