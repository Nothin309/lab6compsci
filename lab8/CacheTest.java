public class CacheTest {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);

        cache.add("1");
        cache.add("2");
        cache.add("3");
        System.out.println("все элекментыЖ " + cache);

        cache.add("4");
        System.out.println("после добавления 4: " + cache);
    }
}
