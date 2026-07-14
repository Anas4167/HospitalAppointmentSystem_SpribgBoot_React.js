import {
 Stethoscope,
 Clock,
 HeartPulse,
 Hospital
} from "lucide-react";


const Features =()=>{


const data=[
{
icon:<Stethoscope/>,
title:"Expert Doctors",
text:"Qualified specialists providing excellent care."
},
{
icon:<Clock/>,
title:"24/7 Support",
text:"Healthcare support whenever you need."
},
{
icon:<HeartPulse/>,
title:"Patient Care",
text:"Your health is our priority."
},
{
icon:<Hospital/>,
title:"Modern Hospital",
text:"Advanced medical technology."
}
]


return(

<section className="px-6 py-16 lg:px-20">


<h2 className="mb-10 text-center text-3xl font-bold">
Why Choose Us?
</h2>


<div className="grid gap-6 md:grid-cols-4">

{
data.map((item)=>(
<div
key={item.title}
className="rounded-2xl border border-border bg-card p-6 shadow transition hover:scale-105"
>


<div className="mb-4 text-primary">
{item.icon}
</div>


<h3 className="font-bold">
{item.title}
</h3>


<p className="mt-2 text-sm text-muted-foreground">
{item.text}
</p>


</div>
))
}


</div>


</section>

)

}


export default Features;