package tests;

import base.BaseClass;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class ContentTypeTest extends BaseClass {

    @Test
    public void testContentTypeJSON() throws Exception {

        HttpGet request = new HttpGet(BASE_URL);

        CloseableHttpResponse response = client.execute(request);

        String contentType = response.getEntity().getContentType();

        assertTrue(contentType.contains("application/json"));

        response.close();
    }
}