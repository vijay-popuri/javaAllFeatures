package features;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Java15 {
	
	public static void main(String[] args) throws Exception {

		//hidden calsses need the exact location of .class file of same package
		
        byte[] bytes = Files.readAllBytes(
                Paths.get("E:/java/Add.class"));

        MethodHandles.Lookup lookup = MethodHandles.lookup();

        MethodHandles.Lookup hiddenLookup =
                lookup.defineHiddenClass(bytes, true);

        Class<?> clazz = hiddenLookup.lookupClass();

        Object obj = clazz.getDeclaredConstructor().newInstance();

        Method method = clazz.getMethod("add", int.class, int.class);

        Object result = method.invoke(obj, 44, 20);

        System.out.println(result);
    }

	
}
