public class Shop{

    String Id;
    int price=3000000;
    int area;
    int breadth;
    int height;
    Shop(String Id, int price ,int breadth, int height){
        this.Id=Id;
        this.price=price;
        this.breadth=breadth;
        this.area=breadth*height;
    }
    public String toString(){
        return String.format("%s price:%d Area:%d",Id,price,area);
    }
}