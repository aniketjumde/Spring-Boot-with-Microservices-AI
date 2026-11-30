# What is Spring Profile in Spring Boot

### What is Spring Profile in Spring Boot?

Spring Profile is a feature in Spring Boot that allows us to maintain different configurations for different environments, such as DEV, QA, UAT and PROD.

It helps us run the same application in different environments without changing the Java code.

### 1. Why do we need Spring Profiles?

In real-time projects, each environment has different configurations.

For example, consider a banking application:

| Environment | Database |
| --- | --- |
| DEV | dev_db |
| QA | qa_db |
| UAT | uat_db |
| PROD | prod_db |

Instead of changing database details manually every time, we create separate configuration files for each environment.

### 2. How to create Spring Profiles?

Create these files in your Spring Boot project:

src/main/resources

`application.properties`

`application-dev.properties`

`application-qa.properties`

`application-uat.properties`

`application-prod.properties`

### 3. Example configuration

`application-dev.properties`

```properties
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/dev_db
```

`application-uat.properties`

```properties
server.port=8082
spring.datasource.url=jdbc:mysql://localhost:3306/uat_db
```

`application-prod.properties`

```properties
server.port=8080
spring.datasource.url=jdbc:mysql://prod-server:3306/prod_db
```

### 4. How to activate a Spring Profile?

We can activate a profile in three ways.

#### Method 1: application.properties

```properties
spring.profiles.active=dev
```

#### Method 2: Command line

```bash
java -jar application.jar --spring.profiles.active=uat
```

#### Method 3: Environment variable

```bash
SPRING_PROFILES_ACTIVE=prod
```

### 5. Using @Profile annotation

We can use @Profile to load specific Spring beans based on the active environment.

```java
@Component
@Profile("dev")
public class DevConfig {

    public DevConfig() {
        System.out.println("DEV Environment");
    }
}
```

```java
@Component
@Profile("prod")
public class ProdConfig {

    public ProdConfig() {
        System.out.println("PROD Environment");
    }
}
```

If the active profile is dev, Spring registers DevConfig but not ProdConfig.

### 6. How Spring Profiles work

Spring Boot Application

Active Profile

Example: UAT

`application-uat.properties`

UAT database, server port and API configuration

### 7. Interview-ready answer

**Question: What is Spring Profile in Spring Boot?**

#### Answer:

"Spring Profile is a feature in Spring Boot used to manage environment-specific configurations. In real-time projects, we have multiple environments like DEV, QA, UAT and PROD. Each environment has different database configurations, API URLs and server settings. By using Spring Profiles, we can maintain separate configuration files and activate the required environment without changing the application code."

#### Important for interviews

Remember these three things:

application-dev.properties – Environment-specific configuration.

spring.profiles.active – Activates a particular profile.

@Profile – Loads specific Spring beans based on the active profile.

## Environment Specific  yaml file

### Environment-Specific YAML Files in Spring Boot

In Spring Boot, we can use YAML files (.yml or .yaml) to maintain different configurations for different environments, such as DEV, QA, UAT and PROD.

YAML is an alternative to .properties files. It uses indentation to organize configuration.

### 1. Project structure

Create separate YAML files under src/main/resources.

src/main/resources

`application.yml`

`application-dev.yml`

`application-qa.yml`

`application-uat.yml`

`application-prod.yml`

### 2. Example YAML configurations

`application-dev.yml`

```yaml
server:
  port: 8081

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dev_db
    username: dev_user
    password: dev_password
```

`application-qa.yml`

```yaml
server:
  port: 8082

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/qa_db
    username: qa_user
    password: qa_password
```

`application-uat.yml`

```yaml
server:
  port: 8083

spring:
  datasource:
    url: jdbc:mysql://uat-server:3306/uat_db
    username: uat_user
    password: uat_password
```

`application-prod.yml`

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://prod-server:3306/prod_db
    username: prod_user
    password: prod_password
```

Use environment variables or a secrets manager for actual database passwords rather than committing credentials.

### 3. How to activate a particular YAML file?

In application.yml:

```yaml
spring:
  profiles:
    active: dev
```

Now Spring Boot loads:

`application.yml`

`application-dev.yml`

To activate UAT from the command line:

```bash
java -jar myapp.jar --spring.profiles.active=uat
```

To activate PROD:

```bash
java -jar myapp.jar --spring.profiles.active=prod
```

### 4. How Spring Boot loads YAML files

`application.yml`

Common configuration

Active Profile = UAT

`application-uat.yml`

UAT-specific configuration

Spring Boot Application runs with UAT configuration

### 5. Difference between properties and YAML

| Properties | YAML |
| --- | --- |
| application.properties | application.yml |
| Uses key-value pairs | Uses indentation |
| Flat structure | Hierarchical structure |
| Easy for simple configurations | Readable for complex configurations |

For example:

Properties format:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dev_db
spring.datasource.username=dev_user
```

YAML format:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dev_db
    username: dev_user
```

### 6. Real-time interview question

**Q: How do you manage environment-specific configurations in a Spring Boot application?**

#### Answer:

"In our project, we maintain separate YAML configuration files such as application-dev.yml, application-qa.yml, application-uat.yml and application-prod.yml. We use spring.profiles.active to activate the required environment. Spring Boot loads the common configuration from application.yml and the environment-specific configuration from the corresponding YAML file. This allows us to deploy the same application across multiple environments without modifying the source code."

Important interview point: application.yml contains common configurations, while application-dev.yml, application-uat.yml, etc. contain environment-specific configurations. Environment-specific values can override common values.

## in One YAML file also integreate all Enviroment

Yes! In Spring Boot, we can maintain DEV, QA, UAT and PROD configurations in a single YAML file (application.yml) using YAML document separators (---).

This is called Multiple Documents in a Single YAML File.

### 1. Single application.yml file

You can configure all environments like this:

`application.yml`

```yaml
# Common configuration
spring:
  application:
    name: banking-service

---
# DEV Environment
spring:
  config:
    activate:
      on-profile: dev
  datasource:
    url: jdbc:mysql://localhost:3306/dev_db
    username: dev_user
    password: dev_password

server:
  port: 8081

---
# QA Environment
spring:
  config:
    activate:
      on-profile: qa
  datasource:
    url: jdbc:mysql://localhost:3306/qa_db
    username: qa_user
    password: qa_password

server:
  port: 8082

---
# UAT Environment
spring:
  config:
    activate:
      on-profile: uat
  datasource:
    url: jdbc:mysql://uat-server:3306/uat_db
    username: uat_user
    password: uat_password

server:
  port: 8083

---
# PROD Environment
spring:
  config:
    activate:
      on-profile: prod
  datasource:
    url: jdbc:mysql://prod-server:3306/prod_db
    username: prod_user
    password: prod_password

server:
  port: 8080
```

Use environment variables or a secrets manager for real passwords.

### 2. How to activate each environment?

We don't need to create separate YAML files.

Activate the required environment using:

DEV

```bash
java -jar banking.jar --spring.profiles.active=dev
```

QA

```bash
java -jar banking.jar --spring.profiles.active=qa
```

UAT

```bash
java -jar banking.jar --spring.profiles.active=uat
```

PROD

```bash
java -jar banking.jar --spring.profiles.active=prod
```

### 3. How does it work?

Single application.yml

All environment configurations

spring.profiles.active

Select required environment

DEV

QA

UAT

PROD

Only the matching environment-specific document is activated.

### 4. What is --- in YAML?

--- is a YAML document separator.

It allows us to write multiple YAML documents inside one file.

For example:

```yaml
spring:
  application:
    name: banking-service

---
spring:
  config:
    activate:
      on-profile: dev

---
spring:
  config:
    activate:
      on-profile: prod
```

Spring Boot identifies which document to activate based on the active profile.

### 5. Interview question

**Q: Can we configure multiple environments in a single YAML file in Spring Boot?**

#### Answer:

"Yes. We can configure multiple environments in a single application.yml file using YAML document separators (---). We use spring.config.activate.on-profile to identify each environment, such as DEV, QA, UAT and PROD. At deployment time, we activate the required profile using spring.profiles.active. Spring Boot loads the matching environment configuration."

#### Real-time project tip

Both approaches are valid:

Separate YAML files: application-dev.yml, application-qa.yml, etc.

Single YAML file: All environments separated using ---.

In real-time projects, both approaches are used depending on the team's configuration-management preference.

## How to Activate specific Enviroment

In Spring Boot, we can activate a specific environment (DEV, QA, UAT or PROD) using spring.profiles.active.

Since you are using a single application.yml file with multiple environments separated by ---, let's see how to activate each environment.

### 1. Using Command Line (Recommended)

Run your Spring Boot application with the required profile.

Activate DEV:

```bash
java -jar banking.jar --spring.profiles.active=dev
```

Activate QA:

```bash
java -jar banking.jar --spring.profiles.active=qa
```

Activate UAT:

```bash
java -jar banking.jar --spring.profiles.active=uat
```

Activate PROD:

```bash
java -jar banking.jar --spring.profiles.active=prod
```

### 2. Using application.yml

You can set the default active profile in your main application.yml:

```yaml
spring:
  profiles:
    active: dev
```

When you start the application, DEV will be activated by default.

### 3. Using Environment Variables

Set the environment variable:

```bash
SPRING_PROFILES_ACTIVE=uat
```

Spring Boot will activate the UAT profile.

### 4. Using IntelliJ IDEA / Eclipse

If you run the application from an IDE:

Run Configuration

Edit Configurations

Select your Spring Boot application.

Program arguments

```bash
--spring.profiles.active=uat
```

UAT profile activated

### 5. How to verify which profile is active?

You can print the active profile using Spring's Environment object.

```java
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class ProfileCheck {

    public ProfileCheck(Environment environment) {

        String[] profiles =
            environment.getActiveProfiles();

        System.out.println("Active Profiles:");

        for (String profile : profiles) {
            System.out.println(profile);
        }
    }
}
```

If you activate UAT, output will be:

```text
Active Profiles:
uat
```

### 6. Complete working flow

`application.yml`

DEV | QA | UAT | PROD

spring.profiles.active=uat

UAT configuration activated

Spring Boot application runs in UAT

#### Interview question

**Q: How do you activate a specific environment in Spring Boot?**

#### Answer:

"We use spring.profiles.active to activate a specific environment. For example, to activate UAT, we pass --spring.profiles.active=uat while starting the application. Spring Boot identifies the active profile and loads the corresponding configuration from application.yml."

My recommendation: In real-time projects, use command-line arguments or deployment environment variables to select DEV, QA, UAT or PROD. This avoids accidentally hardcoding PROD or UAT as the default profile in the application configuration.

Log in for personalized, step-by-step guidance.

Log in

Sign up for free

## Difference Between .properties and .yml in profiles

### Difference Between application.properties and application.yml in Spring Boot Profiles

In Spring Boot, both .properties and .yml files are used to manage environment-specific configurations such as DEV, QA, UAT and PROD.

There is no major functional difference between them. Both support Spring Profiles. The main difference is their configuration format and readability.

### 1. Properties file approach

We can create separate files for each environment.

Project structure:

```text
src/main/resources/
    application.properties
    application-dev.properties
    application-qa.properties
    application-uat.properties
    application-prod.properties
```

Example: application-dev.properties

```properties
server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/dev_db
spring.datasource.username=dev_user
spring.datasource.password=dev_password
```

Example: application-uat.properties

```properties
server.port=8083

spring.datasource.url=jdbc:mysql://uat-server:3306/uat_db
spring.datasource.username=uat_user
spring.datasource.password=uat_password
```

Activate UAT:

```bash
java -jar app.jar --spring.profiles.active=uat
```

### 2. YAML file approach

We can maintain all environments in a single YAML file or create separate YAML files.

Single-file project structure:

```text
src/main/resources/
    application.yml
```

Example: application.yml

```yaml
# Common configuration
spring:
  application:
    name: banking-service

---
# DEV
spring:
  config:
    activate:
      on-profile: dev
  datasource:
    url: jdbc:mysql://localhost:3306/dev_db
    username: dev_user
    password: dev_password

server:
  port: 8081

---
# QA
spring:
  config:
    activate:
      on-profile: qa
  datasource:
    url: jdbc:mysql://localhost:3306/qa_db
    username: qa_user
    password: qa_password

server:
  port: 8082

---
# UAT
spring:
  config:
    activate:
      on-profile: uat
  datasource:
    url: jdbc:mysql://uat-server:3306/uat_db
    username: uat_user
    password: uat_password

server:
  port: 8083

---
# PROD
spring:
  config:
    activate:
      on-profile: prod
  datasource:
    url: jdbc:mysql://prod-server:3306/prod_db
    username: prod_user
    password: prod_password

server:
  port: 8080
```

Activate UAT:

```bash
java -jar app.jar --spring.profiles.active=uat
```

Use environment variables or a secrets manager for real credentials.

### 3. Key differences

| Feature | .properties | .yml |
| --- | --- | --- |
| Format | Key-value | Hierarchical |
| Extension | .properties | .yml or .yaml |
| Indentation | Not required | Important |
| Multiple environments | Separate files commonly | Single file or separate files |
| Readability | Less readable for nested config | More readable for nested config |
| Comments | # | # |
| Spring Profiles | Supported | Supported |
| Lists | Indexed properties | Native YAML lists |

### 4. How profile activation differs?

Actually, there is no difference in profile activation.

Properties:

```properties
spring.profiles.active=uat
```

YAML:

```yaml
spring:
  profiles:
    active: uat
```

Both activate the UAT profile.

### 5. Which approach is better in real-time projects?

#### Recommended

#### YAML for complex configurations

Easy to read and maintain.

Supports hierarchical configuration.

Convenient for managing multiple environments in one file.

#### Properties for simple configurations

Simple key-value format.

Easy to understand.

Convenient for smaller applications.

Both formats are equally supported by Spring Boot. The choice depends on project standards and team preference.

### 6. Important Spring Boot interview questions

**Q1. Can we use both application.properties and application.yml in the same project?**

Yes, Spring Boot supports both formats. However, it is better to avoid defining the same configuration properties in both files because it can create precedence and maintenance confusion.

**Q2. Can we configure DEV, QA, UAT and PROD in one properties file?**

Yes, using separate profile-specific property files is common. For a single file containing multiple documents, YAML is more convenient.

**Q3. What is the purpose of --- in YAML?**

It separates multiple YAML documents. Spring Boot can activate individual documents using spring.config.activate.on-profile.

**Q4. What is the difference between spring.profiles.active and spring.config.activate.on-profile?**

spring.profiles.active selects which profile should be active.

spring.config.activate.on-profile specifies when a particular YAML document should be loaded.

#### Interview takeaway

Remember: .properties and .yml both support Spring Profiles. The difference is mainly the syntax and organization of configuration, not the functionality of profiles.

## What is @Profile Annotation why needs it

### What is @Profile Annotation in Spring Boot, and why do we need it?

The @Profile annotation in Spring Boot is used to register or load specific Spring Beans only when a particular environment (profile) is active.

In simple words, @Profile tells Spring:

"Create this bean only when the specified environment is active."

### 1. Why do we need @Profile?

In real-time projects, we work with multiple environments:

DEV

QA

UAT

PROD

Sometimes, we need different implementations of the same functionality in different environments.

Real-time example:

Suppose you are developing a banking application.

In DEV, you want to use a dummy payment service.

In QA, you want to use a testing payment service.

In PROD, you want to use the actual payment service.

Instead of writing separate applications, we use @Profile.

### 2. Practical Java example

#### Step 1: Create an interface

```java
public interface PaymentService {

    void makePayment();
}
```

#### Step 2: DEV implementation

```java
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevPaymentService implements PaymentService {

    @Override
    public void makePayment() {
        System.out.println("DEV Payment Service");
    }
}
```

#### Step 3: PROD implementation

```java
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdPaymentService implements PaymentService {

    @Override
    public void makePayment() {
        System.out.println("PROD Payment Service");
    }
}
```

#### Step 4: Create a controller

```java
@RestController
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/payment")
    public String payment() {

        paymentService.makePayment();

        return "Payment completed";
    }
}
```

### 3. Activate the required profile

In application.yml:

```yaml
spring:
  profiles:
    active: dev
```

Or activate through the command line:

```bash
java -jar app.jar --spring.profiles.active=prod
```

### 4. How does @Profile work?

Spring Boot Application

Active Profile = DEV

Loaded
DevPaymentService

Not loaded
ProdPaymentService

When DEV is active:

DevPaymentService bean is created.

ProdPaymentService bean is not created.

When PROD is active, the reverse happens.

### 5. Where can we use @Profile?

We can use @Profile on:

@Component classes.

@Service classes.

@Repository classes.

@Configuration classes.

@Bean methods.

Example using @Bean:

```java
@Configuration
public class AppConfig {

    @Bean
    @Profile("dev")
    public PaymentService devPaymentService() {
        return new DevPaymentService();
    }

    @Bean
    @Profile("prod")
    public PaymentService prodPaymentService() {
        return new ProdPaymentService();
    }
}
```

### 6. Difference between Spring Profiles and @Profile

| Spring Profiles | @Profile |
| --- | --- |
| Used to select an environment | Used to conditionally register beans |
| Activated using spring.profiles.active | Uses the active profile |
| Controls configuration selection | Controls bean registration |
| Example: uat | Example: @Profile("uat") |

### 7. Important interview question

**Q: Why do we need @Profile annotation in Spring Boot?**

#### Interview-ready answer:

"@Profile is used to register environment-specific Spring Beans based on the active profile. In real-time projects, we have different environments like DEV, QA, UAT and PROD. Sometimes we need different implementations of the same interface for different environments. By using @Profile, Spring creates only the beans matching the active environment. This helps us avoid unnecessary beans and maintain environment-specific implementations without changing application code."

#### Important concept

Remember the difference:

spring.profiles.active=dev → Selects the DEV environment.

@Profile("dev") → Creates a particular bean only in the DEV environment.

One real-time tip: If two implementations of the same interface are both loaded, Spring may throw NoUniqueBeanDefinitionException when injecting that interface. Using mutually exclusive profiles helps avoid this problem.

## What is @ConditionalOnProperty

### What is @ConditionalOnProperty in Spring Boot?

@ConditionalOnProperty is a Spring Boot annotation used to create or register a Spring Bean only when a particular property is available and has the expected value in the application configuration.

In simple words:

It tells Spring Boot:

"Create this bean only when the specified configuration property matches the required condition."

It is commonly used to enable or disable features without changing Java code.

### 1. Why do we need @ConditionalOnProperty?

Imagine you are developing an e-commerce application.

Your application has different features:

Payment Service

Email Notification

SMS Notification

Discount Service

Suppose you want to enable email notifications only when required.

Instead of commenting or uncommenting Java code, you can control the feature through application.yml.

### 2. Practical example

#### Step 1: application.yml

```yaml
notification:
  email:
    enabled: true
```

#### Step 2: Create Email Service

```java
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(
    name = "notification.email.enabled",
    havingValue = "true"
)
public class EmailService {

    public void sendEmail() {
        System.out.println("Email notification sent");
    }
}
```

Now:

If notification.email.enabled=true, Spring creates the EmailService bean.

If notification.email.enabled=false, Spring does not create the EmailService bean.

If the property is missing, Spring does not create the bean by default.

### 3. How does it work?

`application.yml`

notification.email.enabled: true

@ConditionalOnProperty checks the value

TRUE
Bean created

EmailService available

FALSE
Bean not created

EmailService unavailable

### 4. Important attributes of @ConditionalOnProperty

| Attribute | Purpose |
| --- | --- |
| name | Property name to check |
| prefix | Common prefix for property names |
| havingValue | Expected property value |
| matchIfMissing | Whether to match if property is missing |

Example using prefix

```java
@Service
@ConditionalOnProperty(
    prefix = "notification.email",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = false
)
public class EmailService {

}
```

Corresponding YAML:

```yaml
notification:
  email:
    enabled: true
```

#### What is matchIfMissing?

By default, matchIfMissing is false.

For example:

```java
@ConditionalOnProperty(
    name = "notification.sms.enabled",
    havingValue = "true",
    matchIfMissing = true
)
```

If the property is missing, Spring still creates the bean because matchIfMissing=true.

### 5. Real-time project example

Suppose your application has payment and SMS features.

```yaml
features:
  payment:
    enabled: true

  sms:
    enabled: false
```

Payment service:

```java
@Service
@ConditionalOnProperty(
    name = "features.payment.enabled",
    havingValue = "true"
)
public class PaymentService {

    public void processPayment() {
        System.out.println("Payment processed");
    }
}
```

SMS service:

```java
@Service
@ConditionalOnProperty(
    name = "features.sms.enabled",
    havingValue = "true"
)
public class SmsService {

    public void sendSms() {
        System.out.println("SMS sent");
    }
}
```

Result:

| Service | Configuration | Bean |
| --- | --- | --- |
| PaymentService | true | Created |
| SmsService | false | Not created |

### 6. Difference between @Profile and @ConditionalOnProperty

This is a very important Spring Boot interview question.

| @Profile | @ConditionalOnProperty |
| --- | --- |
| Based on environment | Based on property value |
| DEV, QA, UAT, PROD | true, false or another expected value |
| Controls environment-specific beans | Controls feature-specific beans |
| @Profile("dev") | @ConditionalOnProperty(...) |

Real-time example:

@Profile("uat") → Load a bean only in UAT.

@ConditionalOnProperty(name="features.email.enabled", havingValue="true") → Load a bean only when email is enabled.

You can also combine both annotations on the same class.

### 7. Interview-ready answer

**Q: What is @ConditionalOnProperty in Spring Boot? Why do we need it?**

"@ConditionalOnProperty is a Spring Boot conditional annotation used to register beans based on configuration property values. For example, in a real-time project, we may have email, SMS or payment features that should be enabled or disabled based on configuration. Using this annotation, we can control bean creation through application.properties or application.yml without modifying Java code."

#### Remember for interviews

@Profile → Controls beans based on environment.

@ConditionalOnProperty → Controls beans based on configuration properties.

Both help us conditionally create Spring Beans.

Next useful concept: @Conditional, @ConditionalOnClass, @ConditionalOnMissingBean and @ConditionalOnProperty are commonly used in Spring Boot auto-configuration.

## What is the difference between @Profile and @ConditionalOnProperty?

### Difference Between @Profile and @ConditionalOnProperty in Spring Boot

Both @Profile and @ConditionalOnProperty are used to conditionally create Spring Beans, but they work based on different conditions.

@Profile → Creates beans based on the active environment.

@ConditionalOnProperty → Creates beans based on configuration property values.

### 1. Difference with real-time example

Imagine you are developing an e-commerce application.

Your project has different environments:

DEV

QA

UAT

PROD

And different features:

Email notification

SMS notification

Payment service

Here is how we use these annotations.

#### A. @Profile example

Suppose you want to use different payment implementations in DEV and PROD.

```java
@Service
@Profile("dev")
public class DevPaymentService {

    public void payment() {
        System.out.println("DEV Payment Service");
    }
}
```

```java
@Service
@Profile("prod")
public class ProdPaymentService {

    public void payment() {
        System.out.println("PROD Payment Service");
    }
}
```

Activate DEV:

```yaml
spring:
  profiles:
    active: dev
```

Result: Only DevPaymentService will be registered as a Spring Bean.

#### B. @ConditionalOnProperty example

Suppose you want to enable or disable email notifications.

`application.yml`

```yaml
features:
  email:
    enabled: true
```

Java class:

```java
@Service
@ConditionalOnProperty(
    name = "features.email.enabled",
    havingValue = "true"
)
public class EmailService {

    public void sendEmail() {
        System.out.println("Email sent");
    }
}
```

Result:

true → EmailService bean is created.

false → EmailService bean is not created.

Property missing → Bean is not created by default.

### 2. Main differences

| Feature | @Profile | @ConditionalOnProperty |
| --- | --- | --- |
| Based on | Active environment | Configuration property |
| Purpose | Environment-specific beans | Feature-specific beans |
| Example | DEV, QA, UAT, PROD | Email enabled/disabled |
| Configuration | spring.profiles.active | Custom property |
| Condition | Profile matches | Property matches expected value |
| Package | Spring Context | Spring Boot |

### 3. Real-time project comparison

Consider this configuration:

```yaml
spring:
  profiles:
    active: uat

features:
  email:
    enabled: true
  sms:
    enabled: false
```

Now:

Active environment

UAT

Active
Feature configurations

Email Service

Enabled
SMS Service

Disabled
Bean registration

UAT-specific beans are registered if their profile matches.

EmailService is registered.

SmsService is not registered.

### 4. Can we use both annotations together?

Yes! We can combine both annotations.

Example:

```java
@Service
@Profile("uat")
@ConditionalOnProperty(
    name = "features.email.enabled",
    havingValue = "true"
)
public class UatEmailService {

    public void sendEmail() {
        System.out.println("UAT Email Service");
    }
}
```

This bean will be created only when:

Active profile is uat.

features.email.enabled=true.

Both conditions must match.

### 5. Interview-ready answer

**Question: What is the difference between @Profile and @ConditionalOnProperty?**

#### Answer:

"@Profile is used to register Spring Beans based on the active environment, such as DEV, QA, UAT and PROD. Whereas @ConditionalOnProperty is used to register beans based on configuration property values, such as true or false.

For example, in our project, we use @Profile to load different database or payment implementations for different environments. We use @ConditionalOnProperty to enable or disable features like email and SMS notifications without changing Java code."

### 6. Remember this simple difference

@Profile
Which environment should run this bean?

DEV / QA / UAT / PROD

@ConditionalOnProperty
Should this feature be enabled?

Email = true / SMS = false

Interview tip: Remember that @Profile is environment-based conditional bean registration, whereas @ConditionalOnProperty is configuration-property-based conditional bean registration.
