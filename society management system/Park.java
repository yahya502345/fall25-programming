public class Park{

    String Id;
    Plot.Shape shape;
    int width;
    int height;
    int area;
    Park(String Id,Plot.Shape shape, int width,int height){
        this.Id=Id;
        this.shape=shape;
        this.width=width;
        this.height=height;
        this.area=width*height;
    }
    public double calArea(){
        return width*height;
    }
    public String toString(){
        return String.format("%s %s area:%d",Id,shape,area);
    }
}