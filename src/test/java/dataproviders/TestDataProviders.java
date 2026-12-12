package dataproviders;

import org.testng.annotations.DataProvider;
import utils.JsonDataReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class TestDataProviders {

    @DataProvider(name = "loginData", parallel = true)
    public Object[][] provideLoginData() throws IOException {
        List<HashMap<String, String>> dataList = 
            JsonDataReader.getJsonData("C:\\Users\\hari\\git\\playwright_TestNG1\\src\\test\\java\\resources\\testdata\\loginData.json");

        Object[][] dataArray = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            dataArray[i][0] = dataList.get(i);
        }
        return dataArray;
    }
}

