import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class TokenBucketRateLimiter implements IRateLimiter {

    private Map<String, Bucket> rateLimiterUserMap;
    private long refillRateInS;
    private long capacity;
     public TokenBucketRateLimiter(long refillRateInS, long capacity){
         rateLimiterUserMap = new ConcurrentHashMap<>();
         this.refillRateInS = refillRateInS;
         this.capacity = capacity;
     }

     public boolean allow(String userId){

             Bucket bucket = rateLimiterUserMap.computeIfAbsent(userId, k -> new Bucket(refillRateInS, capacity));
             return bucket.allow();

     }

}
