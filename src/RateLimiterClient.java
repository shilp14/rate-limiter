public class RateLimiterClient {

    private RatelimiterConfig ratelimiterConfig;

    public RateLimiterClient(){
        ratelimiterConfig = new RatelimiterConfig();
    }

     public  void configure(String api, int limit, long refillRateInS){
        ratelimiterConfig.config(api, limit, refillRateInS);
     }

     public  boolean  allow(String api, String userId){
         Configuration configuration = ratelimiterConfig.getApiConfiguration(api);
         if(configuration == null)
             throw new IllegalArgumentException("api not configured");
         IRateLimiter rateLimiter = RateLimiterFactory.getRateLimiter(api, configuration);
         return rateLimiter.allow(userId);
     }



}
