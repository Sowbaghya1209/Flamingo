package ai.bzanalytics.logistics.flamingo.configuration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {

    private String secret;
    private Expiration access;
    private Expiration refresh;


    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public Expiration getAccess() {
        return access;
    }

    public void setAccess(Expiration access) {
        this.access = access;
    }

    public Expiration getRefresh() {
        return refresh;
    }

    public void setRefresh(Expiration refresh) {
        this.refresh = refresh;
    }

    public static class Expiration {
        private long expiration;

        public long getExpiration() {
            return expiration;
        }

        public void setExpiration(long expiration) {
            this.expiration = expiration;
        }
    }
}
