package tests;

import base.BaseClass;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class Get200Test extends BaseClass {

    @Test
    public void testBaseEndpointReturns200() throws Exception {

        HttpGet request = new HttpGet(BASE_URL);

        CloseableHttpResponse response = client.execute(request);

        int status = response.getCode();

        assertEquals(status, 200);

        response.close();
    }
}