package day12;

public class Box 
{
   double width, hight, depth;
   
   Box() //NO parameters
   {
	   width=1;
	   hight=2;
	   depth=3;
   }
   
   Box(double w,double h,double d)
   {
	   width=w;
	   hight=h;
	   depth=d;
   }
   
   Box(double len)
   {
	   width=hight=depth=len;
   }
   
   double volume()
   {
	   return(width*hight*depth);
   }
   
}
