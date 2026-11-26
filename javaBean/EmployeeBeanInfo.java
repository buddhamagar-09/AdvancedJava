package javaBean;
import java.beans.*;

public class EmployeeBeanInfo extends SimpleBeanInfo {
 

    @Override 
    public PropertyDescriptor [] getPropertyDescriptors()
    {
        try{
            PropertyDescriptor empId = new PropertyDescriptor("EmployeeId", Employee.class);
            empId.setDisplayName("Employee Id");
            empId.setShortDescription("Id of the Employee");

            PropertyDescriptor empName = new PropertyDescriptor("Name", Employee.class);
            empName.setDisplayName("Full Name");
            empName.setShortDescription("Name of te Employee");

            return new PropertyDescriptor[] {empId, empName};

        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }
}
