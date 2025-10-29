import java.util.Random;

public class Block {

    int price_RES_5_Marla = 4000000;
    int price_RES_10_Marla = 7500000;
    int price_RES_1_Kanal = 14000000;
    int price_COMM_Shop = 3000000;
    int price_COMM_Office = 5000000;
    int price_Parking = 200000;

    String name;
    int rows = 5;
    Plot[][] plots;
    Park[] parks;
    Shop[] shops;

    Block(String name, int rows) {
        this.name = name;
        plots = new Plot[rows][];

        for (int i = 0; i < plots.length; i++) {
            plots[i] = new Plot[10 + i];
            Plot.Plottype rowtype = plottypeFor(i, rows);
            int rowprice = priceFor(rowtype);

            for (int j = 0; j < plots[i].length; j++) {

                String id = String.format("%d-%03d", i + 1, j + 1);
                Plot.Plottype currenttype;
                int currentprice;

                if ((j + 1) == 5) {
                    currenttype = Plot.Plottype.Parking;
                    currentprice = price_Parking;
                    plots[i][j] = new Plot(id, currenttype, currentprice, true, Plot.Shape.RECTANGLE,1122);
                }

               else if (i < 3 && (j + 1) % 4 == 0) {
    		currenttype = rowtype;
    		currentprice = rowprice;
    		double width1 = 30, width2 = 20, depth = 40;
    		double area = (width1 * depth) + (width2 * depth);
    		plots[i][j] = new Cornerplot(id, currenttype, currentprice, true, Plot.Shape.RECTANGLE,
                area, width1, width2, depth);
}


                else {
                    currenttype = rowtype;
                    currentprice = rowprice;
                    plots[i][j] = new Plot(id, currenttype, currentprice, true, Plot.Shape.RECTANGLE,1122);
                }
            }
        }

        parks = new Park[2];
        parks[0] = new Park("park1", Plot.Shape.RECTANGLE, 30, 23);
        parks[1] = new Park("park2", Plot.Shape.RECTANGLE, 34, 20);

        
        shops = new Shop[3];
        shops[0] = new Shop("shop1", 3000000, 21, 20);
        shops[1] = new Shop("shop2", 3000000, 22, 23);
        shops[2] = new Shop("shop3", 3000000, 24, 19);
    }

    

    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append(name);

        for (int i = 0; i < plots.length; i++) {
            for (int j = 0; j < plots[i].length; j++) {
                str.append("\n").append(plots[i][j].toString());
            }
        }

        for (Park park : parks) {
            str.append("\n").append(park.toString());
        }

        for (Shop shop : shops) {
            str.append("\n").append(shop.toString());
        }

        return str.toString();
    }

    public Plot.Plottype plottypeFor(int r, int rows) {
        if (r == rows - 1)
            return Plot.Plottype.COMM_Office;
        else if (r == rows - 2)
            return Plot.Plottype.COMM_Shop;
        else if (r == rows - 3)
            return Plot.Plottype.RES_1_Kanal;
        else if (r == rows - 4)
            return Plot.Plottype.RES_10_Marla;
        else
            return Plot.Plottype.RES_5_Marla;
    }

    public int priceFor(Plot.Plottype t) {
        switch (t) {
            case RES_5_Marla:
                return price_RES_5_Marla;
            case RES_10_Marla:
                return price_RES_10_Marla;
            case RES_1_Kanal:
                return price_RES_1_Kanal;
            case COMM_Shop:
                return price_COMM_Shop;
            case COMM_Office:
                return price_COMM_Office;
            default:
                return 0;
        }
    }


    public boolean book(int i, int j) {
        if (plots[i][j].available()) {
            plots[i][j].booking();
            return true;
        }
        return false;
    }

    public boolean bookplot(String id) {
        for (int i = 0; i < plots.length; i++) {
            for (int j = 0; j < plots[i].length; j++) {
                if (id.equals(plots[i][j].getid())) {
                    return plots[i][j].booking();
                }
            }
        }
        return false;
    }

    public boolean cancelbook(String id) {
        for (int i = 0; i < plots.length; i++) {
            for (int j = 0; j < plots[i].length; j++) {
                if (id.equals(plots[i][j].getid())) {
                    return plots[i][j].cancelling();
                }
            }
        }
        return false;
    }

    public void randombook() {
        Random rand = new Random();
        int bookcount = 0;
        while (bookcount < 20) {
            int i = rand.nextInt(plots.length);
            int j = rand.nextInt(plots[i].length);
            Plot plot = plots[i][j];
            if (plot.available) {
                plot.available = false;
                bookcount++;
                System.out.println("booked: " + plot.Id);
            }
        }
        System.out.println("Total booked: " + bookcount);
    }

    public int totalseat() {
        int count = 0;
        for (Plot[] row : plots) {
            count += row.length;
        }
        return count;
    }

    public int availableplots() {
        int count = 0;
        for (Plot[] row : plots) {
            for (Plot p : row) {
                if (p.available) {
                    count++;
                }
            }
        }
        return count;
    }

    public void displaylayout() {
        System.out.println("Layout of " + name);
        for (int i = 0; i < plots.length; i++) {
            System.out.print("Row " + (i + 1) + ": ");
            for (int j = 0; j < plots[i].length; j++) {
                String marker = plots[i][j].available ? "[A]" : "[X]";
                System.out.print(plots[i][j].getid() + marker + " ");
            }
            System.out.println();
        }
    }

    public Plot[] listavailable(Plot.Plottype t) {
        int count = 0;
        for (Plot[] row : plots) {
            for (Plot p : row) {
                if (p.getplot() == t && p.available()) {
                    count++;
                }
            }
        }

        Plot[] result = new Plot[count];
        int index = 0;
        for (Plot[] row : plots) {
            for (Plot p : row) {
                if (p.getplot() == t && p.available()) {
                    result[index++] = p;
                }
            }
        }
        return result;
    }
}
