public class Configuration {

   private  String api;
   private  RateLimiterAlgorithm algorithm;
    private int limit;
    private long refillRateInS;


    public Configuration(String api, int limit, long refillRateInS){
        this.api = api;
        this.limit = limit;
        algorithm = RateLimiterAlgorithm.TOKEN_BUCKET;
        this.refillRateInS = refillRateInS;
    }

    public void setAlgorithm(RateLimiterAlgorithm rateLimiterAlgorithm){
        this.algorithm = rateLimiterAlgorithm;
    }

    public int getLimit(){
        return this.limit;
    }

    public  RateLimiterAlgorithm getAlgorithm(){
        return algorithm;
    }
    public long getRefillRate(){
        return  refillRateInS;
    }


}

enum RateLimiterAlgorithm{
    TOKEN_BUCKET,
    SLIDING_WINDOW,
    FIXED_WINDOW

}
