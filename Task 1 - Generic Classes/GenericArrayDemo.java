public class GenericArrayDemo {
    public static void main(String[] args) throws Exception {
        OMasyvas<String> values = new OMasyvas<>(3);
        values.set(0, "value1");
        values.set(1, "value2");
        values.set(2, "value3");

        System.out.println(values);
        System.out.println("Element at index 1: " + values.get(1));
    }
}
