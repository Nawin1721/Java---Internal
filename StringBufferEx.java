public class StringBufferEx {
    public static void main(String args[]) {
        StringBuffer myobj = new StringBuffer("Programming");
        System.out.println("The String is : " + myobj);
        myobj.delete(3, 7);
        System.out.println("The String After Delete String is : " + myobj);
        myobj.deleteCharAt(2);
        System.out.println("The String After Delete one String is : " + myobj);
    }
}