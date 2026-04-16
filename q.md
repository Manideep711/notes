# 🚀 Converting Your Code to Spring Boot (Industry Way)

## 🧠 What Spring Boot Does (in your example)

Your code:

* You manually created objects in `Container`
* You manually injected dependencies

```java
User user = new User();
OrderService orderService = new OrderService();
AppService appService = new AppService(user, orderService, paymentService);
```

---

### ✅ Spring Boot does this automatically:

```text
1. Scans your classes
2. Creates objects (Beans)
3. Stores them in container
4. Injects dependencies automatically
```

👉 So your `Container` class is **deleted** in Spring Boot.

---

# 🧱 Final Spring Boot Version of YOUR Code

---

## 📁 Project Structure

```
com.example.demo
 ├── DemoApplication.java
 ├── model/
 │     └── User.java
 ├── service/
 │     ├── OrderService.java
 │     ├── PaymentService.java
 │     └── AppService.java
```

---

# 👤 1. User.java

```java
package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component   // 🔥 makes it a bean
public class User {

    private String name = "Manideep";

    public String getName() {
        return name;
    }
}
```

---

# 🍕 2. OrderService.java

```java
package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private String orderName = "Pizza";

    public String getOrderName() {
        return orderName;
    }
}
```

---

# 💳 3. PaymentService.java

```java
package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private String paymentType = "UPI";

    public String getPaymentType() {
        return paymentType;
    }
}
```

---

# 🧠 4. AppService.java (Dependency Injection)

```java
package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;

@Service
public class AppService {

    private final User user;
    private final OrderService orderService;
    private final PaymentService paymentService;

    // 🔥 Constructor Injection (Spring auto injects)
    public AppService(User user, OrderService orderService, PaymentService paymentService) {
        this.user = user;
        this.orderService = orderService;
        this.paymentService = paymentService;
    }

    public void printDetails() {
        System.out.println(
            "User: " + user.getName() +
            " | Order: " + orderService.getOrderName() +
            " | Payment: " + paymentService.getPaymentType()
        );
    }
}
```

---

# 🚀 5. DemoApplication.java (Main)

```java
package com.example.demo;

import com.example.demo.service.AppService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication   // 🔥 starts Spring
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // 🔥 Runs after app starts
    @Bean
    CommandLineRunner run(AppService appService) {
        return args -> {
            appService.printDetails();
        };
    }
}
```

---

# 🔥 Output

```
User: Manideep | Order: Pizza | Payment: UPI
```

---

# 🧠 FINAL COMPARISON

| Your Code            | Spring Boot                  |
| -------------------- | ---------------------------- |
| Container class      | Spring Container             |
| new User()           | @Component                   |
| new OrderService()   | @Service                     |
| manual injection     | automatic injection          |
| Main calls container | Spring injects automatically |

---

# 🎯 Key Takeaway

👉 You wrote:

```java
new AppService(user, orderService, paymentService);
```

👉 Spring Boot does:

```text
Creates AppService automatically and injects dependencies
```

---

# 🚀 Next Step

If you want:

* I can show how to turn this into a **REST API**
* Or show how to run this in VS Code / IntelliJ step-by-step

Just tell 👍
