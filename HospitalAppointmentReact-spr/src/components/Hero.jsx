import { ArrowRight } from "lucide-react";
import { useNavigate } from "react-router-dom";


const Hero = () => {

const navigate = useNavigate();


return (

<section className="grid items-center gap-10 px-6 py-20 md:grid-cols-2 lg:px-20">


<div>

<h1 className="text-4xl font-bold leading-tight md:text-6xl">

Your Health,
<span className="text-primary">
 Our Priority
</span>

</h1>


<p className="mt-5 text-lg text-muted-foreground">
Book appointments with trusted doctors
and receive professional healthcare services.
</p>



<div className="mt-8 flex gap-4">


<button
onClick={()=>navigate("/booking")}
className="flex items-center gap-2 border border-border rounded-xl bg-primary px-6 py-3  hover:opacity-90"
>
Book Appointment
<ArrowRight/>
</button>


<button
onClick={()=>navigate("/about")}
className="rounded-xl border border-border px-6 py-3 hover:bg-accent"
>
Learn More
</button>


</div>

</div>



<img
src="https://images.unsplash.com/photo-1584982751601-97dcc096659c"
alt="doctor"
className="rounded-3xl shadow-xl"
/>


</section>

)

}


export default Hero;