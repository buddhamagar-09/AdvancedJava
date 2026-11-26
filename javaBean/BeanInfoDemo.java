package javaBean;

import java.beans.*;

public class BeanInfoDemo {

    public static void main(String[] args) throws Exception {
        Employee emp = new Employee();
        emp.setEmployeeId("101");
        emp.setName("Buddha Saru Magar");
        emp.setSalary(100000);
        emp.setDepartment("Full stack");



        BeanInfo info = Introspector.getBeanInfo(Employee.class);
        System.out.println("Customized BeanInfo for the Employee");

        for(PropertyDescriptor pd : info.getPropertyDescriptors())
        {
           if(pd.getName().equals("class")) continue; // skip inherited one
            Object value = pd.getReadMethod().invoke(emp);

            System.out.println("Property : " + pd.getName());
            System.out.println("  Getter : " + pd.getReadMethod().getName());
            System.out.println("  Setter : " + pd.getWriteMethod().getName());
            System.out.println("  Display Name : " + pd.getDisplayName());
            System.out.println("  Description : " + pd.getShortDescription());
            System.out.println("  Value : " + value);
            System.out.println("  " + "-".repeat(45));
            
        }
    
    }
    
}
