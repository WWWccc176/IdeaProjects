public class SanYuanFu {
    public static void main(String[] args) {
        System.out.println(whatis(34,-1));
    }
    public static int whatis(int x,int y){

        // 不推荐的复杂嵌套
        //int result = (x > 0) ? (y > 0 ? 1 : -1) : (y < 0 ? -2 : 0);
        //return result;


        // 使用 if-else 更清晰
        int result1;
        if (x > 0) {
            if (y > 0) {
                result1 = 1;
            } else {
                result1 = -1;
            }
        } else {
            if (y < 0) {
                result1 = -2;
            } else {
                result1 = 0;
            }
        }
        return result1;

    }
}


