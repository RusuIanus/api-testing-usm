package tests;

import base.BaseClass;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.testng.annotations.Test;
import utils.ResponseUtils;

import static org.testng.Assert.assertTrue;

public class ETagTest extends BaseClass {

    @Test
    public void etagIsPresent() throws Exception {

        HttpGet request = new HttpGet(BASE_URL);

        CloseableHttpResponse response = client.execute(request);

        boolean present = ResponseUtils.headerIsPresent(response, "ETag");

        assertTrue(present);

        response.close();
    }
}