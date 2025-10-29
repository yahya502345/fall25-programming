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
  double area;
  
  Plot(String Id,Plottype type,double price,boolean available, Shape shape, double area){
    this.Id=Id;
    this.price=price;
    this.type=type;
    this.available=available;
    this.shape=shape;
this.area=area;
  }
  public String toString(){
    return String.format("%s %s %.2f %b %s %.2f",Id,type,price,available,shape,area);
  }
  public  void calArea( int width, int depth){
    int area=0;
    if(shape==Shape.RECTANGLE)
      area=width*depth;
    System.out.println("area of rectangle: "+area);
  }

  public void calArea(int front, int back, int depth){
    int area =0;
    if(shape==Shape.TRAPEZOID){
      area = ((front + back) / 2) * depth;}
    System.out.println("area of trapezoid: "+area);
  }
  public void calArea(int w1, int w2, int d1, int d2){
    int area=0;
    if(shape==Shape.L_SHAPE){
      area=(w1*d1)+(w2*d2);}
    System.out.println("area of L shape: "+area);
  }

  public String getid(){
    return Id;
  }
  public boolean available(){
    return available;
  }
  public boolean booking(){
    available=false;
    return true;
  }
public boolean cancelling(){
    available=true;
    return true;
  }
public Plottype getplot(){

return this.type;

}

}
