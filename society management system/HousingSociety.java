public class HousingSociety{

    String name;
    int number;
    Block blocks[];
    HousingSociety(String name, int number){
        this.name=name;

        blocks=new Block[number];

        for(int i=0;i<blocks.length;i++){
            blocks[i]=new Block("block"+i,3);
        }
    }

    public String toString(){
        StringBuilder str=new StringBuilder();
        str.append(name); 
        for(int i=0;i<blocks.length;i++)
            str.append("\n"+blocks[i].toString());

        return str.toString();
    }
}