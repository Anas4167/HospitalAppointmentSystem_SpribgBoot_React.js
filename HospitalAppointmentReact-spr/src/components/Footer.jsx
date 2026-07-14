const Footer = () => {


return (

<footer className="border-t border-border bg-background px-6 py-10">


<div className="grid gap-8 md:grid-cols-3">


<div>

<h2 className="text-2xl font-bold text-primary">
HospitalCare
</h2>

<p className="mt-3 text-muted-foreground">
Providing quality healthcare services
for everyone.
</p>

</div>




<div>

<h3 className="font-bold">
Contact
</h3>

<p className="mt-3 text-muted-foreground">
📍 Mogadishu, Somalia
</p>

<p className="text-muted-foreground">
📞 +252 61XXXXXXX
</p>

<p className="text-muted-foreground">
✉ info@hospitalcare.com
</p>


</div>




<div>

<h3 className="font-bold">
Working Hours
</h3>


<p className="mt-3 text-muted-foreground">
Monday - Friday
</p>

<p className="text-muted-foreground">
8:00 AM - 8:00 PM
</p>

<p className="text-muted-foreground">
Emergency: 24/7
</p>


</div>


</div>



<div className="mt-8 border-t border-border pt-5 text-center text-sm text-muted-foreground">

© 2026 HospitalCare. All rights reserved.

</div>


</footer>

)

}


export default Footer;