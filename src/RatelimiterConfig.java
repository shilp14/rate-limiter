import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RatelimiterConfig {

    private final Map<String, Configuration> limitConfigMap;
    public RatelimiterConfig(){
        limitConfigMap = new ConcurrentHashMap<>();

    }

     public void config(String api, int limit, long refillRateInS){
        limitConfigMap.put(api, new Configuration(api, limit, refillRateInS ));
     }

     public Configuration getApiConfiguration(String api){
        return limitConfigMap.get(api);
     }


}
