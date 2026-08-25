package ga.aninf.ebank.util;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@ConfigurationProperties(prefix = "cors")
@Component
public class CorsProperties {

    private String[] allowedOrigins;
    private String[] allowedHeaders;
    private String[] exposedHeaders;
    private int maxAge;

public String[] getAllowedOrigins() {
    return allowedOrigins;
}
public void setAllowedOrigins(String[] allowedOrigins) {
    this.allowedOrigins = allowedOrigins;
}
public String[] getAllowedHeaders() {
    return allowedHeaders;
}
public void setAllowedHeaders(String[] allowedHeaders) {
    this.allowedHeaders = allowedHeaders;
}
public String[] getExposedHeaders() {
    return exposedHeaders;
}
public void setExposedHeaders(String[] exposedHeaders) {
    this.exposedHeaders = exposedHeaders;
}
public int getMaxAge() {
    return maxAge;
}
public void setMaxAge(int maxAge) {
    this.maxAge = maxAge;
}



}
