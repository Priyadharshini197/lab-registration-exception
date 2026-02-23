
public class Main {
    public static void main(String[]args){
        LabRegistrationSystem Lrs = new LabRegistrationSystem();
        try{
            Lrs.registerLab("Data Structures Lab");
            Lrs.registerLab("Database Lab");
            Lrs.registerLab("Operating Systems Lab");
            Lrs.registerLab("Machine Learning Lab");
        }
        catch (MaxLabLimitExceededException e){
            System.out.println("Registration failed " + e.getMessage() );
        }
        finally{
            System.out.println("Program continues normally after handling exception.");
        }
        System.out.println("Current registered labs: " + Lrs.getRegisteredLabs());
    }
    

    
    
}
