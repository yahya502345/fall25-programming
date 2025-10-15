public class Plot{
String Id;
public enum Plottype{
RES_5_Marla,
RES_10_Marla,
RES_1_Kanal,
COMM_Shop,
COMM_Office,
Parking;
}
public enum Shape{
RECTANGLE,TRAPEZOID,L_SHAPE ;


}
Shape shape;
double price;
boolean available;
Plottype type;
Plot(String Id,Plottype type,double price,boolean available, Shape shape){
this.Id=Id;
this.price=price;
this.type=type;
this.available=available;
this.shape=shape;
}
public String toString(){
return String.format("%s %s %.2f %b %s",Id,type,price,available,shape);}
}
public  void calArea(){

}
}