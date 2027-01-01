 class Demo{
    int add(int a,int b){
        int sum =a+b;
        return sum;
    }
}

public class Practice{
    public static void main (String[] args){
        Demo a = new Demo();
       int sum= a.add(7,3);
       System.out.print(sum);

    }
}