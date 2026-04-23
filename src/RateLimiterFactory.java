import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RateLimiterFactory {
   private static  Map<String, IRateLimiter> limiterCache = new ConcurrentHashMap<>();

   public RateLimiterFactory(){

   }

    public  static IRateLimiter getRateLimiter(String api, Configuration configuration){


        RateLimiterAlgorithm rateLimiterAlgorithm = configuration.getAlgorithm();
      return limiterCache.computeIfAbsent(api, k -> getIRateLimiter(configuration, rateLimiterAlgorithm);

    }

    private static IRateLimiter getIRateLimiter(Configuration configuration, RateLimiterAlgorithm rateLimiterAlgorithm) {
        IRateLimiter iRateLimiter;
        switch (rateLimiterAlgorithm){


            case TOKEN_BUCKET -> {
                iRateLimiter = new TokenBucketRateLimiter(configuration.getRefillRate(), configuration.getLimit());
            }

            default -> {
                throw new RuntimeException("algorithm not supported");
            }


        }
        return iRateLimiter;
    }
}
