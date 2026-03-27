package testdata;

public class ProfileData {

    public static Object[][] getProfileDataByRole(String role) {

        switch (role.toLowerCase()) {

            case "admin":
                return new Object[][] {
                    {"admin", "123", "Admin", "User", "9999999999", "QA Lead", "IT"}
                };

            case "manager":
                return new Object[][] {
                    {"suneel", "123", "Manager", "User", "8888888888", "Manager", "HR"}
                };

            case "teamlead":
                return new Object[][] {
                    {"raja", "123", "TL", "User", "7777777777", "Team Lead", "Development"}
                };

            case "user":
                return new Object[][] {
                    {"vaibhav", "123", "Normal", "User", "6666666666", "Employee", "Support"}
                };

            default:
                throw new IllegalArgumentException("Invalid role: " + role);
        }
    }

    public static Object[][] getNegativeProfileDataByRole(String role) {

        Object[][] commonNegativeData;

        switch (role.toLowerCase()) {

            case "admin":
                commonNegativeData = new Object[][] {
                    {"admin", "123", "", "User", "9999999999", "QA", "IT"},              
                    {"admin", "123", "Admin@", "User", "9999999999", "QA", "IT"},       
                    {"admin", "123", "Admin", "User", "123", "QA", "IT"},               
                    {"admin", "123", "   ", "User", "9999999999", "QA", "IT"},          

                    {"admin", "123", null, "User", "9999999999", "QA", "IT"},           
                    {"admin", "123", "12345", "User", "9999999999", "QA", "IT"},        
                    {"admin", "123", "VeryLongNameeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee", "User", "9999999999", "QA", "IT"}, 

                    {"admin", "123", "Admin", "User", "abcdefghij", "QA", "IT"},        
                    {"admin", "123", "Admin", "User", "99999", "QA", "IT"},             
                    {"admin", "123", "Admin", "User", "999999999999999", "QA", "IT"},   

                    {"admin", "123", "Admin", "User", "9999999999", "", "IT"},          
                    {"admin", "123", "Admin", "User", "9999999999", "QA", ""},          

                    {"admin", "123", "Admin<script>", "User", "9999999999", "QA", "IT"}, 
                    {"admin", "123", "' OR 1=1 --", "User", "9999999999", "QA", "IT"}    
                };
                break;

            case "manager":
                commonNegativeData = new Object[][] {
                    {"suneel", "123", "", "User", "8888888888", "Manager", "HR"},
                    {"suneel", "123", "Manager@", "User", "8888888888", "Manager", "HR"},
                    {"suneel", "123", "Manager", "User", "123", "Manager", "HR"},
                    {"suneel", "123", "   ", "User", "8888888888", "Manager", "HR"},

                    {"suneel", "123", null, "User", "8888888888", "Manager", "HR"},
                    {"suneel", "123", "12345", "User", "8888888888", "Manager", "HR"},
                    {"suneel", "123", "VeryLongNameeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee", "User", "8888888888", "Manager", "HR"},

                    {"suneel", "123", "Manager", "User", "abcdefghij", "Manager", "HR"},
                    {"suneel", "123", "Manager", "User", "99999", "Manager", "HR"},
                    {"suneel", "123", "Manager", "User", "999999999999999", "Manager", "HR"},

                    {"suneel", "123", "Manager", "User", "8888888888", "", "HR"},
                    {"suneel", "123", "Manager", "User", "8888888888", "Manager", ""},

                    {"suneel", "123", "Manager<script>", "User", "8888888888", "Manager", "HR"},
                    {"suneel", "123", "' OR 1=1 --", "User", "8888888888", "Manager", "HR"}
                };
                break;

            case "teamlead":
                commonNegativeData = new Object[][] {
                    {"raja", "123", "", "User", "7777777777", "TL", "Dev"},
                    {"raja", "123", "TL@", "User", "7777777777", "TL", "Dev"},
                    {"raja", "123", "TL", "User", "123", "TL", "Dev"},
                    {"raja", "123", "   ", "User", "7777777777", "TL", "Dev"},

                    {"raja", "123", null, "User", "7777777777", "TL", "Dev"},
                    {"raja", "123", "12345", "User", "7777777777", "TL", "Dev"},
                    {"raja", "123", "VeryLongNameeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee", "User", "7777777777", "TL", "Dev"},

                    {"raja", "123", "TL", "User", "abcdefghij", "TL", "Dev"},
                    {"raja", "123", "TL", "User", "99999", "TL", "Dev"},
                    {"raja", "123", "TL", "User", "999999999999999", "TL", "Dev"},

                    {"raja", "123", "TL", "User", "7777777777", "", "Dev"},
                    {"raja", "123", "TL", "User", "7777777777", "TL", ""},

                    {"raja", "123", "TL<script>", "User", "7777777777", "TL", "Dev"},
                    {"raja", "123", "' OR 1=1 --", "User", "7777777777", "TL", "Dev"}
                };
                break;

            case "user":
                commonNegativeData = new Object[][] {
                    {"vaibhav", "123", "", "User", "6666666666", "Emp", "Support"},
                    {"vaibhav", "123", "User@", "User", "6666666666", "Emp", "Support"},
                    {"vaibhav", "123", "User", "User", "123", "Emp", "Support"},
                    {"vaibhav", "123", "   ", "User", "6666666666", "Emp", "Support"},

                    {"vaibhav", "123", null, "User", "6666666666", "Emp", "Support"},
                    {"vaibhav", "123", "12345", "User", "6666666666", "Emp", "Support"},
                    {"vaibhav", "123", "VeryLongNameeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee", "User", "6666666666", "Emp", "Support"},

                    {"vaibhav", "123", "User", "User", "abcdefghij", "Emp", "Support"},
                    {"vaibhav", "123", "User", "User", "99999", "Emp", "Support"},
                    {"vaibhav", "123", "User", "User", "999999999999999", "Emp", "Support"},

                    {"vaibhav", "123", "User", "User", "6666666666", "", "Support"},
                    {"vaibhav", "123", "User", "User", "6666666666", "Emp", ""},

                    {"vaibhav", "123", "User<script>", "User", "6666666666", "Emp", "Support"},
                    {"vaibhav", "123", "' OR 1=1 --", "User", "6666666666", "Emp", "Support"}
                };
                break;

            default:
                throw new IllegalArgumentException("Invalid role: " + role);
        }

        return commonNegativeData;
    
}
}