import {
  HeartPulse,
  Brain,
  Baby,
  Bone,
  Smile,
  Microscope,
  Ambulance,
} from "lucide-react";


const Services = () => {


const services=[
{
icon:<HeartPulse/>,
name:"Cardiology",
desc:"Diagnosis and treatment of heart diseases."
},
{
icon:<Brain/>,
name:"Neurology",
desc:"Care for brain and nervous system conditions."
},
{
icon:<Baby/>,
name:"Pediatrics",
desc:"Healthcare services for children."
},
{
icon:<Bone/>,
name:"Orthopedics",
desc:"Treatment of bones and joints."
},
{
icon:<Smile/>,
name:"Dental Care",
desc:"Complete dental services."
},
{
icon:<Microscope/>,
name:"Laboratory",
desc:"Advanced medical testing."
},
{
icon:<Ambulance/>,
name:"Emergency",
desc:"24/7 emergency medical support."
},
];


return (

<div className="min-h-screen bg-background px-6 py-20 lg:px-20">


<h1 className="text-center text-4xl font-bold">
Our <span className="text-primary">Services</span>
</h1>


<p className="mx-auto mt-4 max-w-2xl text-center text-muted-foreground">
Professional healthcare services provided by qualified specialists.
</p>



<div className="mt-12 grid gap-6 md:grid-cols-3">


{
services.map((service)=>(

<div
key={service.name}
className="rounded-2xl border border-border bg-card p-6 shadow transition hover:scale-105"
>


<div className="text-primary">
{service.icon}
</div>


<h3 className="mt-4 text-xl font-bold">
{service.name}
</h3>


<p className="mt-2 text-muted-foreground">
{service.desc}
</p>


</div>

))
}


</div>


</div>

)

}


export default Services;