public class CacheTest {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);

        cache.add("first");
        cache.add("second");
        cache.add("third");
        System.out.println("все элекментыЖ " + cache);

        cache.add("fourth");
        System.out.println("после добавления 4: " + cache);
    }
}
