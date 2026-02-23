import java.util.*;
public class LabRegistrationSystem {
    List<String> registeredLabs = new ArrayList<>();
    public void registerLab(String labName) throws MaxLabLimitExceededException{
        if(registeredLabs.size() >= 3){
            throw new MaxLabLimitExceededException("Cannot register for \""+ labName +"\". You have already registered for "+ registeredLabs.size() +" labs (max allowed = 3).");
        }
        else{
            registeredLabs.add(labName);
            System.out.println("Successfully registered for lab: "+labName);
        }

    }
    public List<String> getRegisteredLabs() {
        return registeredLabs;
    }
}
