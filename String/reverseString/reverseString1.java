package String.reverseString;

class reverseString{


    static String reverseString(String s){
        int n = s.length();
        String r="";
        char c;

        for(int i=0;i<n;i++){
          c= s.charAt(i);
          r= c+ r;

          
        }
        return r;
    }
    public static void main(String[] args) {
        String s= "Shahid";
        String result =reverseString(s);
        System.err.println(result);
    }
}