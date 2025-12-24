
import model.LevelCacheData;
import model.ReadResp;
import model.WriteResp;
import policy.LRUEvictionPolicy;
import provider.CacheProvider;
import provider.DefaultLevelCache;
import provider.NullEffectLevelCache;
import service.CacheService;
import storage.InMemoryStorage;

class TestUtil {

    public static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(
                    "Expected " + expected + " but got " + actual
            );
        }
        System.out.println("Assertion Passed: " + expected + " == " + actual);
    }

    public static void assertEquals(double expected, double actual) {
        if (Double.compare(expected, actual) != 0) {
            throw new AssertionError(
                    "Expected " + expected + " but got " + actual
            );
        }
        System.out.println("Assertion Passed: " + expected + " == " + actual);
    }

    public static void assertEquals(String expected, String actual) {
        if (expected == null && actual == null) {
            return;
        }
        if (expected == null || !expected.equals(actual)) {
            throw new AssertionError(
                    "Expected " + expected + " but got " + actual
            );
        }
        System.out.println("Assertion Passed: " + expected + " == " + actual);
    }

}

public class App {

    public void testLevelCache() {
        CacheProvider<String, String> c1 = createCache(10);
        CacheProvider<String, String> c2 = createCache(20);

        LevelCacheData cl1 = new LevelCacheData(1, 3);
        LevelCacheData cl2 = new LevelCacheData(2, 4);

        DefaultLevelCache<String, String> l2Cache = new DefaultLevelCache<>(cl2, c2, new NullEffectLevelCache<>());
        DefaultLevelCache<String, String> l1Cache = new DefaultLevelCache<>(cl1, c1, l2Cache);

        CacheService<String, String> cacheService = new CacheService<>(l1Cache, 5);

        WriteResp w1 = cacheService.set("k1", "v1");
        WriteResp w2 = cacheService.set("k2", "v2");

        TestUtil.assertEquals(10, w1.getTimeTaken());
        TestUtil.assertEquals(10, w2.getTimeTaken());

        ReadResp<String> r1 = cacheService.get("k1");
        TestUtil.assertEquals("v1", r1.getValue());
        TestUtil.assertEquals(1, r1.getTotalTime());

        ReadResp<String> r2 = cacheService.get("k2");
        TestUtil.assertEquals("v2", r2.getValue());
        TestUtil.assertEquals(1, r2.getTotalTime());

        // Explicitly remove key from l1 for testing.
        c1.set("k1", null);

        ReadResp<String> r1AfterRemovalFromL1 = cacheService.get("k1");
        TestUtil.assertEquals("v1", r1AfterRemovalFromL1.getValue());
        TestUtil.assertEquals(6, r1AfterRemovalFromL1.getTotalTime());

        ReadResp<String> reRead = cacheService.get("k1");
        TestUtil.assertEquals("v1", reRead.getValue());
        TestUtil.assertEquals(1, reRead.getTotalTime());

        WriteResp reWritingValue = cacheService.set("k1", "v1");
        TestUtil.assertEquals(3, reWritingValue.getTimeTaken());
    }

    private CacheProvider<String, String> createCache(int capacity) {
        return new CacheProvider<>(
                new LRUEvictionPolicy<>(),
                new InMemoryStorage<>(capacity));
    }

    public static void main(String[] args) {
        App app = new App();
        app.testLevelCache();
        System.out.println("All Tests Passed");
    }
}
