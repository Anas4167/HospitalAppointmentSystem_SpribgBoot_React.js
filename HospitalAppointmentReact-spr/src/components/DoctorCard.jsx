import { Star } from "lucide-react";


const Doctors = () => {


  const doctors = [
    {
      name: "Dr. Ahmed Hassan",
      specialty: "Cardiologist",
    },
    {
      name: "Dr. Sara Ali",
      specialty: "Pediatrician",
    },
    {
      name: "Dr. Mohamed Noor",
      specialty: "Neurologist",
    },
  ];



  return (

    <section className="px-6 py-16 lg:px-20">


      <h2 className="mb-10 text-center text-3xl font-bold">
        Our Doctors
      </h2>



      <div className="grid gap-6 md:grid-cols-3">


        {doctors.map((doctor)=>(


          <div
          key={doctor.name}
          className="rounded-2xl border border-border bg-card p-6 text-center shadow"
          >


            <div className="mx-auto flex h-24 w-24 items-center justify-center rounded-full bg-primary text-4xl text-white">
              👨‍⚕️
            </div>



            <h3 className="mt-5 text-xl font-bold">
              {doctor.name}
            </h3>



            <p className="text-muted-foreground">
              {doctor.specialty}
            </p>



            <div className="mt-3 flex justify-center">

              {[1,2,3,4,5].map((star)=>(
                <Star
                  key={star}
                  className="h-4 w-4 fill-yellow-400 text-yellow-400"
                />
              ))}

            </div>


          </div>


        ))}


      </div>


    </section>

  );
};


export default Doctors;