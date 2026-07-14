import { useState } from "react";
import { useNavigate } from "react-router-dom";
import useAuth from "../../hooks/useAuth";


const Register =()=>{


const navigate=useNavigate();


const {register}=useAuth();




const [form,setForm]=useState({

    userName:"",
    email:"",
    passwordHash:"",
    role:"Patient"

});





const handleChange=(e)=>{


setForm({

...form,

[e.target.name]:e.target.value

});


};





const handleSubmit=async(e)=>{


e.preventDefault();


try{


await register(form);


navigate("/login");


}
catch(error){

console.log(error);

}


};





return (

<div className="flex min-h-screen items-center justify-center">


<div className="w-full max-w-md rounded-3xl border p-8">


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

/>




<input

name="email"

type="email"

placeholder="Email"

value={form.email}

onChange={handleChange}

className="w-full rounded-xl border p-3"

/>




<input

name="passwordHash"

type="password"

placeholder="Password"

value={form.passwordHash}

onChange={handleChange}

className="w-full rounded-xl border p-3"

/>





<select

name="role"

value={form.role}

onChange={handleChange}

className="w-full rounded-xl border p-3"

>


<option value="Patient">
Patient
</option>


<option value="Admin">
Admin
</option>
<option value="Admin">
Doctor
</option>


</select>




<button

className="w-full rounded-xl bg-primary py-3"

>

Register

</button>



</form>


</div>


</div>

);


};


export default Register;