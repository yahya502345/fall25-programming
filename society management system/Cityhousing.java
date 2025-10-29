public class Cityhousing{

    String name;
    int number;
    HousingSociety society[];
    Cityhousing (String name, int number){
        this.name=name;

        society=new HousingSociety[number];

        for(int i=0;i<society.length;i++){
            society[i]=new HousingSociety("block"+i,3);
        }
    }

    public String toString(){
        StringBuilder str=new StringBuilder();
        str.append(name); 
        for(int i=0;i<society.length;i++)
            str.append("\n"+society[i].toString());

        return str.toString();
    }
}