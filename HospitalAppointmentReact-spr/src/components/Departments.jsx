const Departments = () => {

  const departments = [
    "Cardiology",
    "Neurology",
    "Pediatrics",
    "Orthopedics",
    "Dental Care",
    "Dermatology",
  ];


  return (
    <section className="bg-muted px-6 py-16 lg:px-20">

      <h2 className="mb-10 text-center text-3xl font-bold">
        Our Departments
      </h2>


      <div className="grid gap-6 md:grid-cols-3">

        {departments.map((department) => (

          <div
            key={department}
            className="rounded-2xl bg-card p-6 shadow transition hover:-translate-y-1 hover:shadow-xl"
          >

            <h3 className="text-xl font-bold text-primary">
              {department}
            </h3>


            <p className="mt-3 text-sm text-muted-foreground">
              Professional healthcare services provided by
              experienced specialists.
            </p>


          </div>

        ))}

      </div>

    </section>
  );
};


export default Departments;