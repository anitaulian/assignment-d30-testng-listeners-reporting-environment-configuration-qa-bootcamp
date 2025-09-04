Dear Mentor,

Berikut hasil Assignment Day 29 - TestNG Test Runner, Assertions, Data-Driven Testing.

### **1. Test Grouping & testng.xml**
* Cek ProductFeatureTest : src>test>java>tests>ProductFeatureTest
* Cek suites file testng.xml : src>test>java>resources>suites>testng.xml
* Run Terminal (Windows) : ./gradlew clean test -Psuite="testng.xml"
* Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=testng.xml
* Cek Hasil Test (Reports) disini : build>reports>tests>test>index.html

### **2. Hard & Soft Assertions**
* Cek HomePageValidationTest : src>test>java>tests>HomePageValidationTest
* Cek suites file hardsoft.xml : src>test>java>resources>suites>hardsoft.xml
* Run Terminal (Windows) : ./gradlew clean test -Psuite="hardsoft.xml"
* Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=hardsoft.xml
* Cek Hasil Test (Reports) disini : build>reports>tests>test>index.html

### **3. Data-Driven Testing**
* Cek LoginTest : src/test/java/tests/LoginTest.java
* Cek suites file datadriven.xml : src/test/resources/suites/datadriven.xml
* Cek DriverManager : src/test/java/core/DriverManager.java
* Cek TestUtils : src/test/java/core/TestUtils.java
* Cek File Excel : src/test/resources/data/login-test.xlsx
* Run Terminal (Windows) : ./gradlew clean test -Psuite="datadriven.xml"
* Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=datadriven.xml
* Cek Hasil Test (Reports) disini : build>reports>tests>test>index.html

Berikut hasil Assignment Day 30 - TestNG Listeners, Reporting, and Environment Configuration.

### **1. Screenshot Listener**
* ProductFeatureTest.java pada line 10 dibikin "false"
* di data "login-test.xlsx" data pada baris 2 dibikin salah dengan expected "success"
  {"standard_user", "secret_sauce", "success"}
  {"locked_out_user", "secret_sauce", "success"}
  {"problem_user", "secret_sauce", "success"}
  {"invalid_user", "bad_password", "failure"}
* Yang di RUN untuk test screenshot :
Run Terminal (Windows) : ./gradlew clean test -Psuite="testng.xml"
Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=testng.xml
Run Terminal (Windows) : ./gradlew clean test -Psuite="datadriven.xml"
Run Terminal (macOS/Linux) : ./gradlew clean test -Psuite=datadriven.xml

### **2. Environment Properties**
Cek : src/test/resources/config

### **3. Dynamic Switching via Gradle**
* Contoh yang di RUN :
./gradlew clean test -Psuite="datadriven.xml" -Penv="staging"   
./gradlew clean test -Psuite="datadriven.xml" -Penv="production"   
* ExtentReports ada di : reports/extent-report.html




