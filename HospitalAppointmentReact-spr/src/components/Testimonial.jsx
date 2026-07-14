import { Star } from "lucide-react";


const Testimonials = () => {


const reviews=[
{
name:"Mohamed Ali",
text:"Excellent doctors and professional service."
},
{
name:"Aisha Ahmed",
text:"The appointment process was very easy."
},
{
name:"Abdi Hassan",
text:"Modern hospital with friendly staff."
}
];


return (

<section className="bg-muted px-6 py-16 lg:px-20">


<h2 className="mb-10 text-center text-3xl font-bold">
Patient Reviews
</h2>



<div className="grid gap-6 md:grid-cols-3">


{
reviews.map((review)=>(


<div
key={review.name}
className="rounded-2xl bg-card p-6 shadow"
>


<div className="mb-4 flex text-yellow-400">

{
[1,2,3,4,5].map((item)=>(
<Star
key={item}
className="h-4 w-4 fill-current"
/>
))
}

</div>



<p className="text-muted-foreground">
"{review.text}"
</p>



<h4 className="mt-4 font-bold">
- {review.name}
</h4>



</div>


))
}


</div>


</section>

)

}


export default Testimonials;