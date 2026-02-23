import java.util.*;
class permute {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of times 'a' appeats:");
        int a=sc.nextInt();
        System.out.println("Enter the number of times 'b' appeats:");
        int b=sc.nextInt();
        System.out.println("Enter the number of times 'c' appeats:");
        int c=sc.nextInt();
        String str="";
        for(int i=0;i<a;i++)
        {
            str+='1';
        }
        for(int i=0;i<b;i++)
        {
            str+='2';
        }
        for(int i=0;i<c;i++)
        {
            str+='3';
        }
        ArrayList<String> al=new ArrayList<>();
        permutate(str,"",al);
        System.out.println(al);
    }
    static void permutate(String str,String prefix,ArrayList<String> al)
    {
        if(str.length()==0)
        {
            al.add(prefix);
            return;
        }else{
        for(int i=0;i<str.length();i++)
        {
        String rem=str.substring(0,i)+str.substring(i+1);
            permutate(rem,prefix+str.charAt(i),al);
        }
            
        }
        
        
        
}
}