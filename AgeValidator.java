class InvalidAgeException extends RuntimeException {
    public InvalidAgeException(String message){
        super(message);
    }
    
}

public class AgeValidator{
    
       public void validateage(int age){
        if(age<18){
        throw new InvalidAgeException("Invalid age and age must be greater than 18");
        }
        System.out.println("Valid age : "+age);
    }
    public static void main(String[] args){
        AgeValidator validator = new AgeValidator();
        try{
             validator.validateage(19);
        }
        catch (InvalidAgeException e) {
            e.printStackTrace();
            
            System.err.println("Error: " + e.getMessage());
        }

    }
}