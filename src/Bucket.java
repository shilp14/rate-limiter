import java.util.concurrent.ExecutorService;

public class Bucket {

    private long refillRateInS;
    private long capacity;
    private long tokens;
    private long lastRefillTimestamp;

    public Bucket(long refillRateInS, long capacity){
        this.capacity = capacity;
        this.refillRateInS = refillRateInS;
        this.tokens = capacity;
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    private void refill(){
        long currentTimestamp = System.currentTimeMillis();
        long elapsedTime = (currentTimestamp - lastRefillTimestamp)/1000;
        long tokensToAdd = elapsedTime * refillRateInS;
        if(tokensToAdd>0) {
            tokens = Math.min(capacity, tokens + tokensToAdd);
            lastRefillTimestamp = currentTimestamp;
        }
    }

    public synchronized boolean allow(){
        refill();
        if(tokens > 0){
            tokens --;
            return true;
        }
        return  false;
    }



}
