package tests;

import base.BaseClass;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.testng.annotations.Test;
import utils.ResponseUtils;

import static org.testng.Assert.assertEquals;

public class RateLimitTest extends BaseClass {

    @Test
    public void rateLimitIs60() throws Exception {

        HttpGet request = new HttpGet(BASE_URL);

        CloseableHttpResponse response = client.execute(request);

        String limit = ResponseUtils.getHeader(response, "X-RateLimit-Limit");

        assertEquals(limit, "60");

        response.close();
    }
}