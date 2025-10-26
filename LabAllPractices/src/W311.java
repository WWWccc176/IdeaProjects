public class W311 {
    public static void main(String[] args) {
        double temperature = 25;
        boolean isRaining = false;
        System.out.println(GoShopping(temperature, isRaining));
    }
    public static String GoShopping(double temperature,boolean isRaining){
        if(temperature>=20){
            if(!isRaining){
                return "Go shopping";
            }
            else{
                return "Go to beach";
            }
        }
        else{
            return "Stay at home";
        }
    }
}
