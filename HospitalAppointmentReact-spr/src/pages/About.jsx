import {
  Target,
  Eye,
  Award,
  Users,
  Building2,
  HeartPulse,
} from "lucide-react";

const About = () => {
  return (
    <div className="min-h-screen bg-background text-foreground">

      {/* Hero */}
      <section className="px-6 py-20 text-center lg:px-20">

        <h1 className="text-4xl font-bold md:text-6xl">
          About{" "}
          <span className="text-primary">
            HospitalCare
          </span>
        </h1>

        <p className="mx-auto mt-5 max-w-3xl text-lg text-muted-foreground">
          We provide reliable and affordable healthcare services
          with experienced doctors and modern medical technology.
        </p>

      </section>


      {/* Story */}
      <section className="grid gap-10 px-6 py-16 md:grid-cols-2 lg:px-20">

        <div>

          <h2 className="text-3xl font-bold">
            Our Story
          </h2>

          <p className="mt-5 text-muted-foreground">
            HospitalCare was created to provide high-quality
            healthcare services for our community. Our hospital
            combines experienced medical professionals with
            modern technology to deliver excellent patient care.
          </p>

        </div>


        <div className="rounded-3xl bg-primary p-10 text-white">

          <HeartPulse className="h-12 w-12" />

          <h3 className="mt-5 text-2xl font-bold">
            Healthcare You Can Trust
          </h3>

          <p className="mt-3">
            Your health, safety, and comfort are always our
            highest priorities.
          </p>

        </div>

      </section>


      {/* Mission Vision */}
      <section className="grid gap-6 px-6 py-16 md:grid-cols-2 lg:px-20">

        <div className="rounded-2xl border border-border bg-card p-8">

          <Target className="text-primary" />

          <h3 className="mt-4 text-2xl font-bold">
            Our Mission
          </h3>

          <p className="mt-3 text-muted-foreground">
            To provide accessible, affordable, and professional
            healthcare services for every patient.
          </p>

        </div>


        <div className="rounded-2xl border border-border bg-card p-8">

          <Eye className="text-primary" />

          <h3 className="mt-4 text-2xl font-bold">
            Our Vision
          </h3>

          <p className="mt-3 text-muted-foreground">
            To become the most trusted healthcare provider
            through innovation and excellent care.
          </p>

        </div>

      </section>


      {/* Statistics */}
      <section className="bg-muted px-6 py-16 lg:px-20">

        <div className="grid gap-6 md:grid-cols-4">


          <Stat
            icon={<Users />}
            number="100+"
            title="Doctors"
          />

          <Stat
            icon={<Building2 />}
            number="20+"
            title="Departments"
          />

          <Stat
            icon={<HeartPulse />}
            number="10K+"
            title="Patients"
          />

          <Stat
            icon={<Award />}
            number="15+"
            title="Years Experience"
          />


        </div>

      </section>

    </div>
  );
};


const Stat = ({icon, number, title}) => {

return (

<div className="rounded-2xl bg-card p-6 text-center shadow">

<div className="flex justify-center text-primary">
{icon}
</div>

<h3 className="mt-3 text-3xl font-bold">
{number}
</h3>

<p className="text-muted-foreground">
{title}
</p>

</div>

)

}


export default About;