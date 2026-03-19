package base;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    protected CloseableHttpClient client;
    protected final String BASE_URL = "https://api.github.com";

    @BeforeMethod
    public void setup() {
        client = HttpClients.createDefault();
    }

    @AfterMethod
    public void teardown() throws Exception {
        client.close();
    }
}
