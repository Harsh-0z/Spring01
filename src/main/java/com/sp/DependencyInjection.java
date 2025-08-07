package com.sp;

import com.sbeans.WishMessageGenerator;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class DependencyInjection {
    public static void main(String[] args) {
        // STEP 1: Start the Spring IoC (Inversion of Control) Container.
        // This line creates an instance of the container and tells it to read the
        // configuration from the specified XML file.
        // At this moment, Spring reads the file, creates all the beans (ltime, wmg),
        // and performs the dependency injection (injects ltime into wmg).
        FileSystemXmlApplicationContext context = new FileSystemXmlApplicationContext("src/main/cfgs/applicationContext.xml");

        // STEP 2: Get the fully configured bean from the IoC container.
        // We ask the container for the bean with the ID "wmg". The container returns
        // the WishMessageGenerator object that it has already created and configured.
        Object obj = context.getBean("wmg");

        // STEP 3: Cast the bean object to its specific type.
        // The getBean() method returns a generic Object, so we need to cast it
        // to a WishMessageGenerator to be able to call its specific methods.
        WishMessageGenerator generator = (WishMessageGenerator)obj;

        // STEP 4: Execute the business logic.
        // Now we can use the Spring-managed object to do its job.
        String resultMsg = generator.showWishMessage("Harsh");

        System.out.println(resultMsg);

        // STEP 5: Close the container.
        // This is a good practice to release all the resources held by the container.
        context.close();
        System.out.println(resultMsg);
    }
}