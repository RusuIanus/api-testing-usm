package tests;

import base.BaseClass;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.testng.annotations.Test;
import utils.ResponseUtils;

import static org.testng.Assert.assertTrue;

public class ServerHeaderTest extends BaseClass {

    @Test
    public void testServerHeader() throws Exception {

        HttpGet request = new HttpGet(BASE_URL);

        CloseableHttpResponse response = client.execute(request);

        String server = ResponseUtils.getHeader(response, "Server");

        assertTrue(server != null);
        assertTrue(server.length() > 0);

        response.close();
    }
}