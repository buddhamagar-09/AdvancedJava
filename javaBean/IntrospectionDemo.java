package javaBean;
import java.beans.*;

public class IntrospectionDemo {
    public static void main(String[] args) throws Exception {


        Product p = new Product();
        p.setProductId(1);
        p.setName("HeroJava");
        p.setPrice(19.99);

        // Step 1: get BeanInfo for Product
        BeanInfo info = Introspector.getBeanInfo(Product.class);

        // Step 2: loop through all properties
        for (PropertyDescriptor pd : info.getPropertyDescriptors()) {

            if (pd.getName().equals("class")) continue;   // skip inherited one

            System.out.println("Property : " + pd.getName());
            System.out.println("  Getter : " + pd.getReadMethod().getName());
            System.out.println("  Setter : " + pd.getWriteMethod().getName());
            System.out.println("  Value  : " + pd.getReadMethod().invoke(p));
        }
    }
}