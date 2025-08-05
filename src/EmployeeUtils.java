public class EmployeeUtils {
    public static boolean validated(String num){
         if(num.length()!=5){
             return false;
         }
         for(int i=0;i<num.length();i++){
             if(!Character.isDigit(num.charAt(i))){
                 return false;
             }
         }
        return true;
    }
}


