import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;

import javax.swing.plaf.TableHeaderUI;
import java.awt.*;
import java.lang.annotation.Target;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.*;
import java.util.List;

public class App {

    private AndroidDriver driver;
    private static final String packageName ="com.example.ams";

    public App() throws MalformedURLException {
        UiAutomator2Options options=new UiAutomator2Options();
        options.setCapability("appium:ignoreHiddenApiPolicyError",true);//for real device
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
        System.out.println("Connected");
    }

    public void uninstallApp(){
        if(driver.isAppInstalled(packageName)){
            driver.removeApp(packageName);
            System.out.println("After Uninstall");
        }else {
            System.out.println("No app is install");
        }
    }

    public void installApp(){
        try{
            driver.installApp("/Users/winwinphyu/Downloads/app-release.apk");
            Thread.sleep(3000);

        }catch (Exception e){
            System.out.println("Could not install error : " +e.getMessage());
        }
        System.out.println("App install Success");
    }

    public void lanuch(){
        driver.activateApp(packageName);
        System.out.println("App Open Success");
    }

    public void loginPage() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Login")).click();
        Thread.sleep(2000);
        WebElement userName = driver.findElement(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"));
        WebElement password = driver.findElement(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"));
        List<List<String>> users = new ArrayList<>();
        users.add(List.of("User 1","",""));//0,1,2
        users.add(List.of("User 2","user2",""));
        users.add(List.of("User 3","","pwd"));
        users.add(List.of("User 4","Aung","123"));
        for (List<String> userList:users){
            System.out.println(userList.get(0)+" => is logged in");
            userName.click();
            userName.clear();
            userName.sendKeys(userList.get(1));

            password.click();
            password.clear();
            password.sendKeys(userList.get(2));

            driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Login\"]")).click();
            List<WebElement>  els=driver.findElements(AppiumBy.xpath("//android.view.View"));
            if (!Objects.equals(userList.get(0),"User4")){
                if (userList.get(1).equals("") && userList.get(2).equals("")){
                    System.out.println("Text " + els.get(6).getDomAttribute("content-desc"));
                    System.out.println("Text " + els.get(7).getDomAttribute("content-desc"));
                } else if (userList.get(1).equals("") || userList.get(2).equals("")) {
                    System.out.println("Text " + els.get(6).getDomAttribute("content-desc"));
                }
            }
            System.out.println("=".repeat(30));
        }
        Thread.sleep(2000);
        backToHome();
    }

    public void dateAndTime() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Date & Time")).click();
        Thread.sleep(2000);
        driver.findElement(AppiumBy.accessibilityId("Select Date")).click();
        //Date edit icon
        driver.findElement(AppiumBy.xpath("//android.view.View/android.view.View/android.widget.Button")).click();
        //date edit text
        WebElement dateEdit = driver.findElement(AppiumBy.xpath("//android.widget.EditText"));
        dateEdit.click();
        dateEdit.clear();
        dateEdit.sendKeys("08/20/2025");
        Thread.sleep(2000);
        driver.findElement(AppiumBy.accessibilityId("OK")).click();

        List<WebElement> els=driver.findElements(AppiumBy.xpath("//android.view.View"));
        System.out.println(els.get(7).getDomAttribute("content-desc"));

        //time
        driver.findElement(AppiumBy.accessibilityId("Select Time")).click();

        //keybordicon
        driver.findElement(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.Button[1]")).click();

        //time edits
        List<WebElement> timeEdits = driver.findElements(AppiumBy.xpath("//android.widget.EditText"));
        timeEdits.get(0).click();
        timeEdits.get(0).clear();
        timeEdits.get(0).sendKeys("5");
        timeEdits.get(1).click();
        timeEdits.get(1).clear();
        timeEdits.get(1).sendKeys("15");
        Thread.sleep(2000);
        driver.findElement(AppiumBy.accessibilityId("AM")).click();
        Thread.sleep(2000);
        driver.findElement(AppiumBy.accessibilityId("OK")).click();
        List<WebElement> els1 = driver.findElements(AppiumBy.xpath("//android.view.View"));
        System.out.println(els1.get(8).getDomAttribute("content-desc"));

        backToHome();
    }

    public void radioTest() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Radio")).click();
        Thread.sleep(2000);
        //basic radio group
        for (int i=1;i<=3;i++){
            driver.findElement(AppiumBy.accessibilityId("Option "+i)).click();
            Thread.sleep(2000);
        }
        // Advanced Radio group
        List<String> advanceRadioGroup = List.of("Main Option A","Main Option B (with nested options)","Main Option C");
        for (String radio : advanceRadioGroup){
            driver.findElement(AppiumBy.accessibilityId(radio)).click();
            if (radio.contains("Main Option B")){
                driver.findElement(AppiumBy.accessibilityId("Nested Option B1")).click();
                driver.findElement(AppiumBy.accessibilityId("Nested Option B2")).click();
            }
            Thread.sleep(2000);
        }

        //3.Multiple Radio Groups
        //Scroll ဆွဲတာ
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).setAsVerticalList().scrollIntoView(new UiSelector().text(\"Option B3\"))"));

        Thread.sleep(1000);
        List<String> multipleRadios = List.of("Option A1","Option A2","Option B1","Option B2","Option B3");
        for (String radio1 : multipleRadios){
            driver.findElement(AppiumBy.accessibilityId(radio1)).click();
            Thread.sleep(1000);
        }
        backToHome();
    }

    public void checkboxTest() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Checkbox")).click();
        Thread.sleep(1000);

        List<WebElement> check = driver.findElements(AppiumBy.xpath("//android.widget.CheckBox"));
        System.out.println(check.size());
        for (WebElement e : check){
            e.click();
            Thread.sleep(1000);
        }

        driver.findElement(AppiumBy.accessibilityId("Show Selected Values")).click();
        List<WebElement> els = driver.findElements(AppiumBy.xpath("//android.view.View"));
//        for (int i=0;i<els.size();i++){
//            System.out.println(i + " => " + els.get(i).getDomAttribute("content-desc"));
//        }
        System.out.println(5 +" => " + els.get(5).getDomAttribute("content-desc"));
        System.out.println(6 +" => " + els.get(6).getDomAttribute("content-desc"));
        Thread.sleep(1000);
        driver.findElement(AppiumBy.accessibilityId("OK")).click();
        Thread.sleep(2000);
        backToHome();
    }

    public void selectBox() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Select Box Demo")).click();
        Thread.sleep(1000);

        //choice
        driver.findElement(AppiumBy.accessibilityId("Select a fruit")).click();
        Thread.sleep(1000);

        driver.findElement(AppiumBy.accessibilityId("Mango")).click();
        List<WebElement> results = driver.findElements(AppiumBy.xpath("//android.view.View"));
        System.out.println(results.get(8).getDomAttribute("content-desc"));

        //Search
        WebElement searchEdit = driver.findElement(AppiumBy.xpath("//android.widget.EditText"));
        searchEdit.click();
        searchEdit.sendKeys("JP");
        Thread.sleep(1000);

        //click
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"\uD83C\uDDEF\uD83C\uDDF5\n" + "Japan\n" + "JP\")")).click();
        results = driver.findElements(AppiumBy.xpath("//android.view.View"));
        System.out.println(results.get(13).getDomAttribute("content-desc"));

        //Select your interests
        driver.findElement(AppiumBy.accessibilityId("Select your interests")).click();
        String[] clickItem = {"Flutter","Firebase","Backend","DevOps"};
        for (String item: clickItem){
            driver.findElement(AppiumBy.accessibilityId(item)).click();
            Thread.sleep(1000);
        }

        driver.findElement(AppiumBy.accessibilityId("Confirm")).click();
        Thread.sleep(1000);
        System.out.println("Select Box Successful");
        backToHome();

    }

    public void table() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Table")).click();
        Thread.sleep(1000);

        //click + btn
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(11)")).click();

        WebElement editText = driver.findElement(AppiumBy.className("android.widget.EditText"));
        editText.click();
        editText.clear();
        editText.sendKeys("ပန်းသီး");
        driver.findElement(AppiumBy.accessibilityId("Add")).click();
        Thread.sleep(2000);

        // update btn
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(1)")).click();
        WebElement editText1 = driver.findElement(AppiumBy.className("android.widget.EditText"));
        editText1.click();
        editText1.clear();
        editText1.sendKeys("လိမ္မော်သီး");
        Thread.sleep(2000);

        //update btn
        driver.findElement(AppiumBy.accessibilityId("Update")).click();
        Thread.sleep(1000);

        //Delete
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(12)")).click();
        Thread.sleep(1000);

        driver.findElement(AppiumBy.accessibilityId("Delete")).click();
        Thread.sleep(1000);
        System.out.println("Insert , Update , Delete Table Successful");
        backToHome();
    }

    public void rowTable() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Row Table")).click();
        Thread.sleep(2000);

        //new
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(2)")).click();
        Thread.sleep(2000);
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).setAsHorizontalList().scrollIntoView(new UiSelector().text(\"Stock\"))"));
        Thread.sleep(1000);

        //edit
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(2)")).click();
        Thread.sleep(2000);

        //delete
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(3)")).click();
        Thread.sleep(2000);

        System.out.println("Row Table Successful");
        backToHome();

    }

    public void sliderAndSwitch() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Slider & Switch ")).click();
        Thread.sleep(2000);
        List<WebElement> seekbars = driver.findElements(AppiumBy.xpath("//android.widget.SeekBar"));
        WebElement seekbar1 = seekbars.get(0);
        adjustSeekBar(seekbar1,1,0.8,1);
        WebElement seekbars2 = seekbars.get(1);
        adjustSeekBar(seekbars2,1,0.1,1);
        WebElement seekbars3 = seekbars.get(3);
        adjustSeekBar(seekbars3,1,0.7,1);
        WebElement seekbars4 = seekbars.get(1);
        adjustSeekBar(seekbars4,1,0.5,1);
        WebElement seekbars5 = seekbars.get(1);
        adjustSeekBar(seekbars5,1,0.3,1);
        WebElement seekbars6 = seekbars.get(1);
        adjustSeekBar(seekbars6,1,0.65,2);

        Thread.sleep(1000);

        scrollScreen(driver.findElement(AppiumBy.xpath("//android.widget.ScrollView")));
        Thread.sleep(1000);
        List<WebElement> seekbars1 = driver.findElements(AppiumBy.xpath("//android.widget.SeekBar"));
        WebElement seekbar7 = seekbars1.get(6);//5
        adjustSeekBar(seekbar7,1,0.6,1);


    }
    void adjustSeekBar(WebElement slider,double targetPercentage,double swipePercent,int type){
        var rect = slider.getRect();//width,height,x,y
        String currentValue = getSeekbarValue(slider);
        System.out.println("Before ------------");
        System.out.printf("Target Percentage %.1f%%\n",targetPercentage*100);
        System.out.printf("Swipe Percentage %s\n",(swipePercent*100));
        System.out.printf("Current Value %s\n",currentValue);
        System.out.printf("X= %s , Y= %s , Width= %s , Height= %s",rect.x,rect.y,rect.width,rect.height);

        String direction="";
        if (type==1) // horizontal
            direction = targetPercentage>0.5?"right":"left";
        else if (type==2) // vertical
            direction = targetPercentage>0.5?"up":"down";

        driver.executeScript("mobile:swipeGesture",
                Map.of(
                        "elementId",((RemoteWebElement)slider).getId(),
                        "direction",direction,
                        "percent",swipePercent,
                        "speed",2000
                )
        );
        String currentValues1 = getSeekbarValue(slider);
        System.out.println("\nAfter --------");
        System.out.printf("Target Percentage %.1f%%\n" , targetPercentage*100);
        System.out.printf("Swipe Percentage %s\n" ,(swipePercent*100));
        System.out.printf("Current Vaule %s\n ", currentValues1);
        System.out.printf("X= %s , Y= %s, Width= %s, Height= %s\n",rect.x,rect.y,rect.width,rect.height);

        System.out.println("*".repeat(40));
    }

    String getSeekbarValue(WebElement seekbar){
        String value = seekbar.getAttribute("content-desc");
        if (value ==null) value = seekbar.getAttribute("text");
        if (value ==null) value = seekbar.getAttribute("value");
        return value != null?value:"No Value";
    }

    void scrollScreen(WebElement scrollView){
        var windowSize = scrollView.getSize();
        int startX = windowSize.getHeight()/2;
        int startY = (int) (windowSize.getHeight()*0.8);
        int endY = (int) (windowSize.getHeight()*0.2);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swip = new Sequence(finger,1)
                .addAction(finger.createPointerMove(Duration.ZERO,PointerInput.Origin.viewport(),startX,startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(800),PointerInput.Origin.viewport(),startX,endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(swip));
    }

    void signature() throws InterruptedException {
        System.out.println("Signature Start");
        Thread.sleep(2000);
        driver.findElement(AppiumBy.accessibilityId("Signature Pad")).click();
        System.out.println("here");
        Thread.sleep(2000);
        driver.findElement(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View[3]")).click();
        //choose pen type
        driver.findElement(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.Button[2]")).click();
        //size- seekbar
        WebElement seekbar = driver.findElement(AppiumBy.xpath("//android.widget.SeekBar"));
        adjustSeekBar(seekbar,1,0.8,1);
        Thread.sleep(2000);

        //draw
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
        Sequence draw = new Sequence(finger,1);
        int x = 300;
        int y = 600;
        draw.addAction(finger.createPointerMove(Duration.ZERO,PointerInput.Origin.viewport(),x,y));
        draw.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        draw.addAction(finger.createPointerMove(Duration.ofMillis(100),PointerInput.Origin.viewport(),x+50,y-50));
        draw.addAction(finger.createPointerMove(Duration.ofMillis(100),PointerInput.Origin.viewport(),x+100,y));
        draw.addAction(finger.createPointerMove(Duration.ofMillis(100),PointerInput.Origin.viewport(),x+150,y-50));
        draw.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(draw));
    }

    void registerForm() throws InterruptedException {
        driver.findElement(AppiumBy.accessibilityId("Registration Form")).click();
        Map<Integer,String> fields = new LinkedHashMap<>();
        fields.put(1,"Soe");
        fields.put(2,"testing123@gmail.com");
        fields.put(3,"0934443242432");
        fields.put(4,"Yangon");
        for (Integer key:fields.keySet()){
            driver.findElement(AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText["+key+"]")).sendKeys(fields.get(key));
            System.out.println("After send Keys");
            Thread.sleep(1000);
        }
    }

    public void backToHome(){
        driver.findElement(AppiumBy.accessibilityId("Back")).click();
    }

    public void main() throws InterruptedException {
//        uninstallApp();
//        installApp();
//        lanuch();
//        loginPage();
//        dateAndTime();
//        radioTest();
//        checkboxTest();
//        selectBox();
//        table();
//            rowTable();
//       sliderAndSwitch();
//        signature();
        registerForm();
    }

    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        App a = new App();
        a.main();
    }

}
