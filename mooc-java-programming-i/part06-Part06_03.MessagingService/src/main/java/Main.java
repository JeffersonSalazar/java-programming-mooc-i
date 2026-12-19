
public class Main {

    public static void main(String[] args) {

        // Try out your class here
        Message newMessage = new Message("Jefferson", "Hola");
        Message secondMessage = new Message("Jefferson", "Adios");

        System.out.println(newMessage.getContent());;
        System.out.println(newMessage.getSender());;
        System.out.println(newMessage);
        
        System.out.println("");
        System.out.println(secondMessage.getContent());;
        System.out.println(secondMessage.getSender());;
        System.out.println(secondMessage);
        
        System.out.println("");
        System.out.println(newMessage.equals(secondMessage));
        
        MessagingService newService = new MessagingService();
        
        newService.add(newMessage);
        newService.add(secondMessage);
        
        System.out.println(newService.getMessages());
    }
}
