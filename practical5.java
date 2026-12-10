class StringBoxing {
    public static void main(String[] args) {

        String str = "Zeal";

        System.out.println("String: " + str);
        System.out.println("Length: " + str.length());
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        int num = 10;
        Integer obj = num;

        System.out.println("Boxing: " + obj);

        // Unboxing
        Integer value = 20;
        int n = value;

        System.out.println("Unboxing: " + n);
    }
}
