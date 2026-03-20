import org.testng.annotations.Test;

import java.io.IOException;

public class TestDataFetch extends UtiliesClass {

    @Test
    public void testDataFet() throws IOException {
        String path = "C:\\Users\\putul.pal\\IdeaProjects\\Selenium_Practise_project\\target\\TestData.xlsx";
        String userName= UtiliesClass.getExcelData(path,"Sheet1",1,0);
        String password= UtiliesClass.getExcelData(path,"Sheet1",1,1);

        System.out.println(userName);
        System.out.println(password);
    }
}
