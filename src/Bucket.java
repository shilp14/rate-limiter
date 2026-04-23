import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

public class Bucket {

    private long refillRateInS;
    private long capacity;
    private AtomicLong tokens;
    private long lastRefillTimestamp;

    public Bucket(long refillRateInS, long capacity){
        this.capacity = capacity;
        this.refillRateInS = refillRateInS;
        this.tokens = new AtomicLong(capacity);
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    private void refill(){
        long currentTimestamp = System.currentTimeMillis();
        long elapsedTime = (currentTimestamp - lastRefillTimestamp)/1000;
        long tokensToAdd = elapsedTime * refillRateInS;
        if(tokensToAdd>0) {
            long newTokens = Math.min(capacity, tokens.get() + tokensToAdd);
            tokens.set(newTokens);
            lastRefillTimestamp = currentTimestamp;
        }
    }

    public  boolean allow() {
        refill();
        while (true) {
            long currentToken = tokens.get();
            if (currentToken <= 0)
                return false;
            if (tokens.compareAndSet(currentToken, currentToken - 1)) {
                return true;
            }
        }


    }
}
