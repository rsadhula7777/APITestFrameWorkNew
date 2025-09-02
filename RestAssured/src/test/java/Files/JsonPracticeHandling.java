package Files;

import io.restassured.path.json.JsonPath;

public class JsonPracticeHandling {

    public static void main(String[] args) {

        JsonPath js = new JsonPath(AddPlaceTestData.getPayloadJson());
        System.out.println(AddPlaceTestData.getPayloadJson());
//Print courses size
        int count = js.getInt("courses.size()");
        System.out.println(count);
//Print purchase amount
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println(purchaseAmount);
//Print Title of first course
        String titleFirstCourse = js.get("courses[0].title");
        System.out.println(titleFirstCourse);
        //Print all course titles & respective prices
        for (int i = 0; i < count; i++) {
            String courseTitles = js.get("courses[" + i + "].title");
            System.out.println(courseTitles);
            System.out.println(js.get("courses[" + i + "].price").toString());
        }
        //Print number of copies of RPA
        System.out.println("Copies of RPA");
        for (int i = 0; i < count; i++) {
            String courseTitles = js.get("courses[" + i + "].title");
            if(courseTitles.equalsIgnoreCase("RPA")){
                System.out.println(js.get("courses[" + i + "].copies").toString());
                break;
            }

        }
    }
}
