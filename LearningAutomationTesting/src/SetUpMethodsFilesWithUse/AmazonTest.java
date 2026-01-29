package SetUpMethodsFilesWithUse;

import java.io.IOException;
import java.time.Duration;

public class AmazonTest {
    public static void main(String[] args) throws IOException {
        BaseClass base = new BaseClass();
        base.setupBrowser();

        AmazonPage amazon = new AmazonPage(base.driver);
        ProductPage product = new ProductPage(base.driver);

        // 1️⃣ Search & click
        amazon.searchProduct("iphone");
        amazon.clickFirstProduct();

        // 2️⃣ Switch to child window
        amazon.switchToChildWindow();

        // 3️⃣ Verify title & price
        product.verifyTitle("iPhone 16 Pro");
        product.getPrice();

        // 4️⃣ Total results & screenshot
        product.totalResultsCount();
        product.takeScreenshot();

        // 5️⃣ Close browser
        base.quitBrowser();
    }
}
