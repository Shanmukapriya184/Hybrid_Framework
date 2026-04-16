
package Base;

import Utils.ExcelUtils;
import org.testng.annotations.DataProvider;
import java.util.Map;

public class ExcelDataProvider {

    @DataProvider(name = "data")
    public Object[][] getTestData() throws Exception {
        return ExcelUtils.getData("resources/testdata.xlsx","LoginData");
    }
}
