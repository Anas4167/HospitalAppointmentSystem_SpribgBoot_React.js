import { useEffect, useState } from "react";
import {
    Search,
    Plus,
    Edit,
    Trash2,
    Mail,
    Phone,
    User
} from "lucide-react";

import Swal from "sweetalert2";

import PatientsServices from "../../Services/PatientsServices";


const Patients = () => {


    const [patients,setPatients] = useState([]);

    const [loading,setLoading] = useState(true);

    const [search,setSearch] = useState("");


// Load Patients

const loadPatients = async () => {

    setLoading(true);

    try {

        const response = await PatientsServices.getAllPatients();

        const mappedPatients = response.data.map(patient => ({

            patientId: patient.patientId,

            patientName: patient.patientName,

            email: patient.email,

            phone: patient.phone,

            gender: patient.gender,

            dateOfBirth: patient.dateOfBirth,

            address: patient.address

        }));

        console.log("Mapped Patients:", mappedPatients);

        setPatients(mappedPatients);

    }
    catch (error) {

        console.error(error);

        Swal.fire(
            "Error",
            error.response?.data?.message ||
            "Unable to load patients",
            "error"
        );

    }
    finally {

        setLoading(false);

    }

};


// Load when page opens
useEffect(()=>{

    loadPatients();

},[]);


    // Create Patient
const handleCreate  = () => {

    Swal.fire({

        title: "Add Patient",

        html: `
            <input id="patientName" class="swal2-input" placeholder="Patient Name"/>

            <input id="email" type="email" class="swal2-input" placeholder="Email"/>

            <input id="phone" class="swal2-input" placeholder="Phone"/>

            <select id="gender" class="swal2-select">
                <option value="">Select Gender</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
            </select>

            <input id="dateOfBirth" type="date" class="swal2-input"/>

            <input id="address" class="swal2-input" placeholder="Address"/>
        `,

        showCancelButton: true,

        confirmButtonText: "Create",

        preConfirm: () => {

            const patientName = document.getElementById("patientName").value.trim();
            const email = document.getElementById("email").value.trim();
            const phone = document.getElementById("phone").value.trim();
            const gender = document.getElementById("gender").value;
            const dateOfBirth = document.getElementById("dateOfBirth").value;
            const address = document.getElementById("address").value.trim();

            if (
                !patientName ||
                !email ||
                !phone ||
                !gender ||
                !dateOfBirth ||
                !address
            ) {
                Swal.showValidationMessage("All fields are required");
                return false;
            }

            return {

                patientName,

                email,

                phone,

                gender,

                dateOfBirth,

                address

            };

        }

    }).then(async (result) => {

        if (!result.isConfirmed) return;

        try {

            const response = await PatientsServices.createPatient(result.value);

            console.log(response);

            Swal.fire(
                "Success",
                response.data.message || "Patient created successfully",
                "success"
            );

            loadPatients();

        } catch (error) {

            console.error(error);

            Swal.fire(
                "Error",
                error.response?.data?.message || "Unable to create patient",
                "error"
            );

        }

    });

};

    // Edit Patient
const handleEdit = async (patient) => {

    const { value: formValues } = await Swal.fire({

        title: "Edit Patient",

        html: `
            <input
                id="patientName"
                class="swal2-input"
                value="${patient.patientName}"
                placeholder="Patient Name"
            />

            <input
                id="email"
                type="email"
                class="swal2-input"
                value="${patient.email}"
                placeholder="Email"
            />

            <input
                id="phone"
                class="swal2-input"
                value="${patient.phone}"
                placeholder="Phone"
            />

            <select
                id="gender"
                class="swal2-input"
            >
                <option value="Male" ${patient.gender === "Male" ? "selected" : ""}>Male</option>

                <option value="Female" ${patient.gender === "Female" ? "selected" : ""}>Female</option>
            </select>

            <input
                id="dateOfBirth"
                type="date"
                class="swal2-input"
                value="${patient.dateOfBirth}"
            />

            <input
                id="address"
                class="swal2-input"
                value="${patient.address}"
                placeholder="Address"
            />
        `,

        showCancelButton: true,

        confirmButtonText: "Update",

        preConfirm: () => ({

            patientId: patient.patientId,

            patientName: document.getElementById("patientName").value,

            email: document.getElementById("email").value,

            phone: document.getElementById("phone").value,

            gender: document.getElementById("gender").value,

            dateOfBirth: document.getElementById("dateOfBirth").value,

            address: document.getElementById("address").value

        })

    });

    if (!formValues) return;

    try {

        const response = await PatientsServices.updatePatient(
            patient.patientId,
            formValues
        );

        if (response.data) {

            Swal.fire(
                "Success",
                response.data.message || "Patient updated successfully",
                "success"
            );

            loadPatients();

        }

    } catch (error) {

        Swal.fire(
            "Error",
            error.response?.data?.message || "Unable to update patient",
            "error"
        );

    }

};

    // Delete
const handleDelete = async (patientId) => {

    const confirm = await Swal.fire({

        title: "Delete Patient?",

        text: "This action cannot be undone.",

        icon: "warning",

        showCancelButton: true,

        confirmButtonText: "Delete"

    });

    if (!confirm.isConfirmed) return;

    try {

        const response = await PatientsServices.deletePatient(patientId);

        await Swal.fire(
            "Deleted",
            response.data?.message || "Patient deleted successfully",
            "success"
        );

        await loadPatients();

    } catch (error) {

        console.error(error);

        Swal.fire(
            "Error",
            error.response?.data?.message || "Unable to delete patient",
            "error"
        );

    }

};


const filteredPatients = patients.filter((patient) => {

    const value = search.toLowerCase();

    return (

        patient.patientName?.toLowerCase().includes(value)

        ||

        patient.email?.toLowerCase().includes(value)

        ||

        patient.phone?.toLowerCase().includes(value)

    );

});

return (

<div className="space-y-6">


{/* Header */}

<div className="
flex
flex-col
sm:flex-row
justify-between
gap-4
">


<div>

<h1 className="
text-3xl
font-bold
text-gray-900
dark:text-white
">

Patients

</h1>


<p className="
text-gray-500
dark:text-gray-400
">

Manage hospital patients

</p>


</div>




<button

onClick={handleCreate}

className="
flex
items-center
gap-2
px-5
py-3
rounded-xl
bg-blue-700
text-white
hover:opacity-90

">

<Plus size={18}/>

Add Patient

</button>



</div>








{/* Search */}


<div className="
relative
">


<Search

className="
absolute
left-3
top-3
text-gray-400
"

/>


<input

value={search}

onChange={
e=>setSearch(e.target.value)
}


placeholder="Search patient..."


className="
w-full

pl-10
py-3

rounded-xl

border

bg-white

dark:bg-gray-900

dark:text-white

dark:border-gray-700

"

/>


</div>







{/* TABLE */}


<div className="
overflow-x-auto

rounded-2xl

bg-white

dark:bg-gray-900

border

dark:border-gray-700

">



<table className="
w-full
text-sm
">


<thead className="
bg-gray-100
dark:bg-gray-800
">

<tr>

<th className="p-4 text-left">
ID
</th>


<th className="p-4 text-left">
Name
</th>


<th className="p-4 text-left">
Gender
</th>


<th className="p-4 text-left">
Date Of Birth
</th>


<th className="p-4 text-left">
Email
</th>


<th className="p-4 text-left">
Phone
</th>


<th className="p-4 text-left">
Address
</th>


<th className="p-4">
Actions
</th>

</tr>

</thead>





<tbody>

{
loading ? (

<tr>
<td 
colSpan="8"
className="text-center p-10"
>
Loading...
</td>
</tr>


)

:


filteredPatients.map((patient)=>(


<tr

key={patient.patientId}

className="
border-t
dark:border-gray-700
hover:bg-gray-50
dark:hover:bg-gray-800
"


>


<td className="p-4">

#{patient.patientId}

</td>



<td className="p-4 flex items-center gap-3">


<div className="
w-10
h-10
rounded-full
bg-primary
text-white
flex
items-center
justify-center
">

<User size={18}/>

</div>


{patient.patientName}


</td>




<td className="p-4">

{patient.gender}

</td>




<td className="p-4">

{
new Date(
patient.dateOfBirth
)
.toLocaleDateString()
}

</td>





<td className="p-4 ">

<div className="flex gap-2">

<Mail size={20}/>

{patient.email}

</div>

</td>




<td className="p-4">

<div className="flex gap-2">

<Phone size={15}/>

{patient.phone}

</div>

</td>




<td className="p-4">

{patient.address}

</td>





<td className="p-4">

<div className="flex gap-2">


<button

onClick={()=>handleEdit(patient)}

className="
p-2
rounded-lg
bg-blue-500
text-white
">

<Edit size={16}/>

</button>




<button

onClick={()=>handleDelete(patient.patientId)}

className="
p-2
rounded-lg
bg-red-500
text-white
">

<Trash2 size={16}/>

</button>



</div>


</td>



</tr>


))


}


</tbody>



</table>



</div>





</div>

);


};


export default Patients;