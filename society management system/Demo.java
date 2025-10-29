public class Demo{
    public static void main(String args[]){
        Plot p1=new Plot("123",Plot.Plottype.RES_5_Marla,40000,true,Plot.Shape.RECTANGLE,1230);
        System.out.println(p1);
        Block b1= new Block(" ",5);
        System.out.println(b1);
        p1.calArea(8,9);
        p1.calArea(3,4,5);
        p1.calArea(3,5,6,7);
        HousingSociety h1=new HousingSociety("LDA Avenue",3);
        

       // h1.blocks[0].bookplot("1-010");
        //System.out.println(h1);
        //h1.blocks[0].cancelbook("1-010");
        //System.out.println(h1);
System.out.println(h1.blocks[0].bookplot("1-001"));     // true (booked)
System.out.println(h1.blocks[0].bookplot("1-001"));     // false (already booked)
System.out.println(h1.blocks[0].cancelbook("1-001"));   // true (cancelled)
System.out.println(h1.blocks[0].cancelbook("1-001"));   // false (already available)
System.out.println(h1.blocks[0].cancelbook("9-999"));   // false (not found)
//h1.blocks[0].randombook();
System.out.println(h1);
System.out.println("total plots :"+h1.blocks[0].totalseat());
System.out.println("available plots :"+h1.blocks[0].availableplots());
h1.blocks[0].displaylayout();
Plot[] available=h1.blocks[0].listavailable(Plot.Plottype.RES_1_Kanal);
for(int i=0;i<available.length;i++){
 	System.out.println(available[i]);
    }


}
}