public class CacheTest {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);

        cache.add("first");
        cache.add("second");
        cache.add("third");
        System.out.println("все элекментыЖ " + cache);

        cache.add("fourth");
        System.out.println("после добавления 4: " + cache);

        System.out.println("проверка на наличие ыусщтв: " + cache.exists("second"));

        cache.remove("second");
        System.out.println("убрал second?" + cache);

        cache.add("second");
        System.out.println("dthyek second " + cache);

        System.out.println("первый элемент " + cache.getFirst());

        System.out.println("последний элемент " + cache.getLast());

        System.out.println("1 элемент " + cache.getItemByIndex(1));
        System.out.println("0 элемент " + cache.getItemByIndex(0));
        System.out.println("5 элемент " + cache.getItemByIndex(5));
    }
}
