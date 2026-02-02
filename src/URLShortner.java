import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.TreeMap;

public class URLShortner {
    Map<String, String> shorturlmap = new TreeMap<>();


    static void main() {

        String base64String = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String givenLongUrl= "https://gist.github.com/jaytaylor/a11fadf61a869ade0dfe568606b216c8#file-base64-url-shortener-poc-cpp";
        URLShortner urlShortner = new URLShortner();
        String shortUrl = urlShortner.makeShortUrl(givenLongUrl, base64String);

        System.out.println("Short Url : https://tiny.com/" + shortUrl);


        String longUrl = urlShortner.getLongUrl(shortUrl, base64String);

        System.out.println("Long Url : " + longUrl);

    }

    public String makeShortUrl(String longUrl, String base64String ){

        int num = (int) (Math.random()*(999999-100000+100000)+100000);
        int key = num;
        StringBuilder shortUrl = new StringBuilder();
        while(num > 0 ){
            int rem = num % 62;
            shortUrl.append(base64String.charAt(rem));
            num = num/62;

        }
        this.shorturlmap.put(key+"", longUrl);
        return shortUrl.reverse().toString();

    }

        public String getLongUrl(String shortUrl, String base64String){
            BigInteger decoded = BigInteger.ZERO;
            for (int i = 0; i < shortUrl.length(); i++) {
                decoded = decoded.multiply(BigInteger.valueOf(62))
                        .add(BigInteger.valueOf(base64String.indexOf(shortUrl.charAt(i))));
            }
            return this.shorturlmap.get(decoded + "");
        }


}
