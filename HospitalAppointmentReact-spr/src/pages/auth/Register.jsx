import { useState } from "react";
import { useNavigate } from "react-router-dom";
import Swal from "sweetalert2";
import useAuth from "../../hooks/useAuth";

const Register = () => {
  const navigate = useNavigate();
  const { register } = useAuth();

  const [form, setForm] = useState({
    userName: "",
    email: "",
    password: "",
    role: "PATIENT",
  });

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await register(form);

      await Swal.fire(
        "Success",
        "Registration successful.",
        "success"
      );

      navigate("/login");
    } catch (error) {
      console.error(error);

      Swal.fire(
        "Error",
        error.response?.data?.message || "Registration failed.",
        "error"
      );
    }
  };

  return (
    <div className="flex min-h-screen items-center justify-center bg-background px-6">
      <div className="w-full max-w-md rounded-3xl border bg-card p-8 shadow">

        <h1 className="text-3xl font-bold text-center">
          Create Account
        </h1>

        <form
          onSubmit={handleSubmit}
          className="mt-6 space-y-4"
        >

          <input
            name="userName"
            placeholder="Full Name"
            value={form.userName}
            onChange={handleChange}
            className="w-full rounded-xl border p-3"
            required
          />

          <input
            name="email"
            type="email"
            placeholder="Email"
            value={form.email}
            onChange={handleChange}
            className="w-full rounded-xl border p-3"
            required
          />

          <input
            name="password"
            type="password"
            placeholder="Password"
            value={form.password}
            onChange={handleChange}
            className="w-full rounded-xl border p-3"
            required
          />

          <select
            name="role"
            value={form.role}
            onChange={handleChange}
            className="w-full rounded-xl border p-3"
          >
            <option value="PATIENT">Patient</option>
            <option value="DOCTOR">Doctor</option>
            <option value="ADMIN">Admin</option>
          </select>

          <button
            type="submit"
            className="w-full rounded-xl bg-blue-600 text-white py-3 hover:bg-blue-700 transition"
          >
            Register
          </button>

          <div className="text-center">
            <span>Already have an account? </span>

            <button
              type="button"
              onClick={() => navigate("/login")}
              className="text-blue-600 hover:underline"
            >
              Login
            </button>
          </div>

        </form>

      </div>
    </div>
  );
};

export default Register;