public class test {
    public static void main(String[] args) {
        double w1=5.01;
        double weight=25.00;
        double w2=10.01;
        double w3=15.01;
        double w4=25.01;
        String w="5_kg";
        if(Double.compare(weight, w1)<0){
            w="5_kg";
            System.out.println(w);
        }else if (Double.compare(weight, w2)<0) {
            w="10_kg";
            System.out.println(w);
        }else if (Double.compare(weight, w3)<0) {
            w="15_kg";
            System.out.println(w);
        }else if (Double.compare(weight, w4)<0) {
            w="25_kg";
            System.out.println(w);
        }
        else{
            System.out.println("Greater then 25\n Special weight");

        }
    }
}
