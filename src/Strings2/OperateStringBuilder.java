package Strings2;
//30. StringBuilder Operations
//Create a program that performs the following operations sequentially.
//Operation	Expected result
//Initialize	Java
//Append	Java Programming
//Insert	Java 21 Programming
//Replace	Java 17 Programming
//Delete	Java Programming
//Reverse	gnimmargorP avaJ
//Also print the length and capacity after each operation. Repeat using StringBuffer.
public class OperateStringBuilder {
    static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        System.out.println(sb + " " + sb.length() + " " + sb.capacity());

        sb.append(" Programming");
        System.out.println(sb + " " + sb.length() + " " + sb.capacity());

        sb.insert(5,"21 ");
        System.out.println(sb + " " + sb.length() + " " + sb.capacity());

        sb.replace(5,7,"17");
        System.out.println(sb + " " + sb.length() + " " + sb.capacity());

        sb.delete(5,8);
        System.out.println(sb + " " + sb.length() + " " + sb.capacity());

        sb.reverse();
        System.out.println(sb + " " + sb.length() + " " + sb.capacity());

        System.out.println();
        //StringBuffer :
        StringBuffer sf = new StringBuffer("Java");
        System.out.println(sf + " " + sf.length() + " " + sf.capacity());

        sf.append(" Programming");
        System.out.println(sf + " " + sf.length() + " " + sf.capacity());

        sf.insert(5,"21 ");
        System.out.println(sf + " " + sf.length() + " " + sf.capacity());

        sf.replace(5,7,"17");
        System.out.println(sf + " " + sf.length() + " " + sf.capacity());

        sf.delete(5,8);
        System.out.println(sf + " " + sf.length() + " " + sf.capacity());

        sf.reverse();
        System.out.println(sf + " " + sf.length() + " " + sf.capacity());
    }
}
