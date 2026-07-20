import { useState } from "react";

import {
  User,
  Mail,
  Phone,
  MapPin,
  MessageSquare
} from "lucide-react";

import Swal from "sweetalert2";

import ContactServices from "../../Services/Contacts";


function ContactsForm() {


  const initialForm = {

    name: "",
    email: "",
    address: "",
    phoneNumber: "",
    question: ""

  };


  const [form, setForm] = useState(initialForm);



  const handleChange = (e) => {

    setForm({

      ...form,

      [e.target.name]: e.target.value

    });

  };




  const handleSubmit = async (e) => {

    e.preventDefault();



    if (
      !form.name.trim() ||
      !form.email.trim() ||
      !form.address.trim() ||
      !form.phoneNumber.trim() ||
      !form.question.trim()
    ) {


      Swal.fire(
        "Validation Error",
        "Please fill all fields.",
        "warning"
      );


      return;

    }



    try {


      const response =
        await ContactServices.createContact(form);



      console.log(
        "CREATE CONTACT RESPONSE:",
        response.data
      );



      if(response.data.status){


        Swal.fire(
          "Success",
          response.data.message ||
          "Your message has been sent successfully.",
          "success"
        );


        setForm(initialForm);


      }
      else{


        Swal.fire(
          "Error",
          response.data.message ||
          "Failed to send message.",
          "error"
        );


      }




    } catch(error){


      console.error(
        "CONTACT CREATE ERROR:",
        error.response
      );


      Swal.fire(

        "Error",

        error.response?.data?.message ||
        "Unable to send message.",

        "error"

      );


    }

  };



  return (

    <div className="max-w-2xl mx-auto py-20">


      <div
        className="
        bg-white
        dark:bg-gray-900
        rounded-2xl
        shadow
        border
        dark:border-gray-700
        p-8
        "
      >


        <h1 className="text-3xl font-bold mb-2">
          Contact Us
        </h1>


        <p className="text-gray-500 mb-8">
          Have a question? Send us a message and we will get back to you.
        </p>




        <form
          onSubmit={handleSubmit}
          className="space-y-6"
        >



          {/* Name */}

          <InputField
            icon={<User size={18}/>}
            label="Full Name"
            name="name"
            value={form.name}
            onChange={handleChange}
            placeholder="Enter your name"
          />



          {/* Email */}

          <InputField
            icon={<Mail size={18}/>}
            label="Email"
            name="email"
            type="email"
            value={form.email}
            onChange={handleChange}
            placeholder="Enter your email"
          />



          {/* Phone */}

          <InputField
            icon={<Phone size={18}/>}
            label="Phone Number"
            name="phoneNumber"
            value={form.phoneNumber}
            onChange={handleChange}
            placeholder="Enter phone number"
          />



          {/* Address */}

          <InputField
            icon={<MapPin size={18}/>}
            label="Address"
            name="address"
            value={form.address}
            onChange={handleChange}
            placeholder="Enter your address"
          />




          {/* Question */}

          <div>

            <label className="font-medium mb-2 block">
              Message
            </label>


            <div className="relative">

              <MessageSquare
                className="absolute left-3 top-3 text-gray-400"
                size={18}
              />


              <textarea

                rows="5"

                name="question"

                value={form.question}

                onChange={handleChange}

                placeholder="Write your question..."

                className="
                w-full
                pl-10
                p-3
                rounded-xl
                border
                dark:bg-gray-800
                dark:border-gray-700
                resize-none
                "

              />


            </div>

          </div>




          <button

            type="submit"

            className="
            w-full
            bg-blue-700
            hover:bg-blue-800
            text-white
            py-3
            rounded-xl
            font-semibold
            transition
            "

          >

            Send Message

          </button>



        </form>



      </div>


    </div>

  );

}




// Reusable Input

function InputField({
  icon,
  label,
  name,
  type="text",
  value,
  onChange,
  placeholder
}) {


return (

<div>

<label className="font-medium mb-2 block">
{label}
</label>


<div className="relative">


{icon}


<input

type={type}

name={name}

value={value}

onChange={onChange}

placeholder={placeholder}

className="
w-full
pl-10
p-3
rounded-xl
border
dark:bg-gray-800
dark:border-gray-700
"

/>


</div>


</div>

);


}



export default ContactsForm;