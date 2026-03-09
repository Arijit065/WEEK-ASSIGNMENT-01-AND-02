import java.util.*;

class DNSCache{

    static HashMap<String,String> cache = new HashMap<>();

    static String resolve(String domain){

        if(cache.containsKey(domain)){
            return "Cache HIT " + cache.get(domain);
        }

        String ip = "172.217.14." + new Random().nextInt(100);
        cache.put(domain,ip);

        return "Cache MISS " + ip;
    }

    public static void main(String[] args){

        System.out.println(resolve("google.com"));
        System.out.println(resolve("google.com"));
    }
}