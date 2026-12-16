public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("hello");
        System.out.println(sb);
        sb.insert(2,"XX");
        System.out.println(sb);
        sb.append("world");
        System.out.println(sb);
        sb.delete(2,4);
        System.out.println(sb);
        sb.replace(5,10, "World");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.length());
        System.out.println(sb.charAt(3));
        System.out.println(sb.capacity());
        sb.reverse();
        System.out.println(sb);
        sb.setCharAt(1, 'a');
        System.out.println(sb);
    }
}
