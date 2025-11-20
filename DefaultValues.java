public class DefaultValues{
    
    byte meByte;
    short meShort;
    int meInt;
    long meLong;
    float meFloat;
    double meDouble;
    char meChar;
    boolean meBoolean;
    
    public static void main(String[] args){
        
        DefaultValues values = new DefaultValues();
        
        System.out.println(values.meByte);
        System.out.println(values.meShort);
        System.out.println(values.meInt);
        System.out.println(values.meLong);
        System.out.println(values.meFloat);
        System.out.println(values.meDouble);
        System.out.println(values.meChar);
        System.out.println(values.meBoolean);
    }
}