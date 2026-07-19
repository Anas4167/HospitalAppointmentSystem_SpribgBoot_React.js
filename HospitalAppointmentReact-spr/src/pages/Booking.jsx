import { useEffect, useState } from "react";
import { CalendarDays, FileText, Stethoscope } from "lucide-react";
import Swal from "sweetalert2";
import { Link, useNavigate } from "react-router-dom";

import DoctorsServices from "../Services/DoctorsServices";
import AppointmentsServices from "../Services/AppointmentsServices";
import PatientsServices from "../Services/PatientsServices";

function Booking() {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");
  const isLoggedIn = !!token;

  const [patients, setPatients] = useState([]);
  const [doctors, setDoctors] = useState([]);

  const [form, setForm] = useState({
  patientId: "",
  doctorId: "",
  appointmentDate: "",
  reason: "",
  paymentStatus: "Pending",
  status: "Pending",
});

  useEffect(() => {
  loadPatients();
  loadDoctors();
}, []);

  const loadPatients = async () => {
  try {
    const response = await PatientsServices.getAllPatients();
    setPatients(response.data);
  } catch (error) {
    console.error(error);

    Swal.fire(
      "Error",
      error.response?.data?.message || "Unable to load patients",
      "error"
    );
  }
};
  const loadDoctors = async () => {
    try {
      const response = await DoctorsServices.getAllDoctors();
      setDoctors(response.data);
    } catch (error) {
      console.error(error);

      Swal.fire(
        "Error",
        error.response?.data?.message || "Unable to load doctors",
        "error"
      );
    }
  };

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (
      !form.patientId ||
      !form.doctorId ||
      !form.appointmentDate ||
      !form.reason
    ) {
      Swal.fire(
        "Validation",
        "Please fill in all fields.",
        "warning"
      );
      return;
    }

    try {
      const payload = {
        patientId: Number(form.patientId),
        doctorId: Number(form.doctorId),
        appointmentDate: form.appointmentDate,
        reason: form.reason,
        paymentStatus: form.paymentStatus,
        status: form.status,
      };

      const response =
        await AppointmentsServices.createAppointment(payload);

      Swal.fire(
        "Success",
        response.data?.message || "Appointment booked successfully.",
        "success"
      );

      navigate("/appointments");
    } catch (error) {
      console.error(error);

      Swal.fire(
        "Error",
        error.response?.data?.message ||
          "Unable to book appointment.",
        "error"
      );
    }
  };
  if (!isLoggedIn) {
  return (
    <div className="max-w-xl mx-auto py-20">
      <div className="bg-white dark:bg-gray-900 rounded-2xl shadow border dark:border-gray-700 p-10 text-center">

        <h1 className="text-3xl font-bold mb-4">
          Book Appointment
        </h1>

        <p className="text-gray-500 dark:text-gray-400 mb-6">
          Please login to book an appointment.
        </p>

        <Link
          to="/login"
          className="inline-block px-6 py-3 rounded-xl bg-blue-700 text-white hover:bg-blue-800 transition"
        >
          Login
        </Link>

      </div>
    </div>
  );
}

  return (
    <div className="max-w-2xl mx-auto py-20">

      <div className="bg-white dark:bg-gray-900 rounded-2xl shadow border dark:border-gray-700 p-8">

        <h1 className="text-3xl font-bold mb-2">
          Book Appointment
        </h1>

        <p className="text-gray-500 mb-8">
          Fill in the form below to request an appointment.
        </p>

        <form
          onSubmit={handleSubmit}
          className="space-y-6"
        >
          <div>
  <label className="font-medium mb-2 block">
    Patient
  </label>

  <select
    name="patientId"
    value={form.patientId}
    onChange={handleChange}
    className="w-full p-3 rounded-xl border dark:bg-gray-800 dark:border-gray-700"
    >
      <option value="">
        Select Patient
      </option>

      {patients.map((patient) => (
        <option
          key={patient.patientId}
          value={patient.patientId}
        >
          {patient.patientName}
        </option>
      ))}
      </select>
    </div>

          <div>
            <label className="font-medium mb-2 block">
              Doctor
            </label>

            <div className="relative">

              <Stethoscope
                className="absolute left-3 top-3 text-gray-400"
                size={18}
              />

              <select
                name="doctorId"
                value={form.doctorId}
                onChange={handleChange}
                className="w-full pl-10 p-3 rounded-xl border dark:bg-gray-800 dark:border-gray-700"
              >
                <option value="">
                  Select Doctor
                </option>

                {doctors.map((doctor) => (
                  <option
                    key={doctor.doctorId}
                    value={doctor.doctorId}
                  >
                    {doctor.doctorName} - {doctor.specialization}
                  </option>
                ))}
              </select>

            </div>
          </div>

          <div>
            <label className="font-medium mb-2 block">
              Appointment Date
            </label>

            <div className="relative">

              <CalendarDays
                className="absolute left-3 top-3 text-gray-400"
                size={18}
              />

              <input
                type="datetime-local"
                name="appointmentDate"
                value={form.appointmentDate}
                onChange={handleChange}
                className="w-full pl-10 p-3 rounded-xl border dark:bg-gray-800 dark:border-gray-700"
              />

            </div>
          </div>

          <div>
            <label className="font-medium mb-2 block">
              Reason
            </label>

            <div className="relative">

              <FileText
                className="absolute left-3 top-3 text-gray-400"
                size={18}
              />

              <textarea
                rows="4"
                name="reason"
                value={form.reason}
                onChange={handleChange}
                placeholder="Describe your symptoms or reason..."
                className="w-full pl-10 p-3 rounded-xl border dark:bg-gray-800 dark:border-gray-700 resize-none"
              />

            </div>
          </div>
          <div>
            <label className="font-medium mb-2 block">
              Payment Status
            </label>

            <select
              name="paymentStatus"
              value={form.paymentStatus}
              onChange={handleChange}
              className="w-full p-3 rounded-xl border dark:bg-gray-800 dark:border-gray-700"
            >
              <option value="Pending">Pending</option>
              <option value="Paid">Paid</option>
            </select>
          </div>
          <div>
          <label className="font-medium mb-2 block">
            Status
          </label>

          <select
            name="status"
            value={form.status}
            onChange={handleChange}
            className="w-full p-3 rounded-xl border dark:bg-gray-800 dark:border-gray-700"
          >
            <option value="Pending">Pending</option>
            <option value="Approved">Approved</option>
            <option value="Completed">Completed</option>
            <option value="Cancelled">Cancelled</option>
          </select>
        </div>

          <button
            type="submit"
            className="w-full bg-blue-700 hover:bg-blue-800 text-white py-3 rounded-xl font-semibold transition"
          >
            Book Appointment
          </button>

        </form>

      </div>

    </div>
  );
}

export default Booking;