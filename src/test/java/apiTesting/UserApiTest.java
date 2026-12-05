package apiTesting;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.junit.jupiter.api.*;

import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UserApiTest {

    private Playwright playwright;
    private APIRequestContext request;
    private final Gson gson = new Gson();

    //Multi -threading support using ThreadLocal
    private static final ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();
    private static final ThreadLocal<APIRequestContext> requestThread = new ThreadLocal<>();

    public static void initContext(String baseUrl, Map<String, String> headers) {
        Playwright pw = Playwright.create();
        APIRequestContext ctx = pw.request().newContext(
            new APIRequest.NewContextOptions()
                .setBaseURL(baseUrl)
                .setExtraHTTPHeaders(headers)
        );
        playwrightThread.set(pw);
        requestThread.set(ctx);
    }
    public static APIRequestContext getRequest() {
        return requestThread.get();
    }

    public static void disposeContext() {
        if (requestThread.get() != null) {
            requestThread.get().dispose();
            requestThread.remove();
        }
        if (playwrightThread.get() != null) {
            playwrightThread.get().close();
            playwrightThread.remove();
        }
    }
    //til here .........................
    @BeforeClass
    void setup() {
        playwright = Playwright.create();

        // Set default headers for all requests
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        // headers.put("Authorization", "Bearer " + System.getenv("API_TOKEN"));
        //  .setBaseURL("https://jsonplaceholder.typicode.com")

        // Initialize the APIRequestContext with base URL
        request = playwright.request().newContext(
            new APIRequest.NewContextOptions()
                .setBaseURL("https://demoqa.com")
                .setExtraHTTPHeaders(headers)
        );
    }

    @AfterClass
    void teardown() {
        if (request != null) {
            request.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    // Add test methods from Step 3 here...
    
    @Test
    void shouldFetchListOfUsers() {
        APIResponse response = request.get("/users");

        // Validate status code
        assertEquals(200, response.status());
        System.out.println("Response: " + response.text());
        assertTrue(response.ok());

        // Parse JSON array and validate fields
        JsonArray users = gson.fromJson(response.text(), JsonArray.class);
        assertFalse(users.isEmpty());
        
        JsonObject firstUser = users.get(0).getAsJsonObject();
        assertTrue(firstUser.has("email"));
    }

    // 2. POST Request
    @Test
    void shouldCreateNewPost() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", "Playwright Java API");
        payload.put("body", "Automating REST endpoints in Java.");
        payload.put("userId", 1);

        APIResponse response = request.post("/posts",
            RequestOptions.create().setData(payload)
        );

        assertEquals(201, response.status());
        System.out.println("Response: " + response.text());

        JsonObject responseBody = gson.fromJson(response.text(), JsonObject.class);
        assertEquals("Playwright Java API", responseBody.get("title").getAsString());
        assertTrue(responseBody.has("id"));
    }

    // 3. PUT & DELETE Requests
    @Test
    void shouldUpdateAndDeletePost() {
        // Update
        Map<String, Object> updatePayload = new HashMap<>();
        updatePayload.put("id", 1);
        updatePayload.put("title", "Updated Java Title");
        updatePayload.put("body", "Updated content");
        updatePayload.put("userId", 1);

        APIResponse updateRes = request.put("/posts/1",
            RequestOptions.create().setData(updatePayload)
        );
        assertEquals(200, updateRes.status());
        
        JsonObject updatedBody = gson.fromJson(updateRes.text(), JsonObject.class);
        assertEquals("Updated Java Title", updatedBody.get("title").getAsString());

        // Delete
        APIResponse deleteRes = request.delete("/posts/1");
        assertEquals(200, deleteRes.status());
    }
    @Test
    void newdemoAPIPOST() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("userName", "testUser_586");
        payload.put("password", "Password@123");
      

        APIResponse response = request.post("/Account/v1/User",
            RequestOptions.create().setData(payload)
        );

        assertEquals(201, response.status());
        System.out.println("Response: " + response.text());
        
        JsonObject updatedBody = gson.fromJson(response.text(), JsonObject.class); 
        String userId = updatedBody.get("userID").getAsString();
        
        APIResponse tokenRes = request.post("/Account/v1/GenerateToken", 
        	    RequestOptions.create().setData(payload));
        	System.out.println("Token Response: " + tokenRes.text());
        	
        	userId ="testUser_596";
        APIResponse getResp = request.get("/Account/v1/User{"+userId+"}");
        assertEquals(200, getResp.status());
        System.out.println(getResp.status());
        System.out.println("Response: " + getResp.text());
        
        APIResponse getBook = request.get("/BookStore/v1/Books");
        assertEquals(200, getBook.status());
        System.out.println(getBook.status());
        System.out.println("Response: " + getBook.text());

       // JsonObject responseBody = gson.fromJson(response.text(), JsonObject.class);
       // assertEquals("Playwright Java API", responseBody.get("title").getAsString());
       // assertTrue(responseBody.has("id"));
    }
    
}
