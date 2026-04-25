import java.util.ArrayList;
import java.util.Scanner;

class Message {
    private String sender;
    private String receiver;
    private String message;

    Message(String sender,String receiver,String message){
        this.sender = sender;
        this.receiver = receiver;
        this.message = message;
    }

    public String getSender (){
        return this.sender;
    }

    public String getReceiver (){
        return this.receiver;
    }

    public String getMessage(){
        return this.message;
    }


    @Override
    public String toString(){
        return "From " + sender + " To " + receiver + " message: " + message;
    }
}

class User{
    private String name;
    
    public User(String name){ this.name = name; }

    public String getName(){ return  this.name; }
    // public String setName(String name){ this.name = name; }

    public boolean isAdmin(){ return false; }
}

class Admin extends User {
    Admin(String name){ super(name); }

    @Override
    public boolean isAdmin(){ return true; }
}

public class ChatSystem {
    private ArrayList<Message> messages = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    private void createUser(){
        // first i should get the name of user
        System.out.print("Enter user's name: ");
        String name = scanner.nextLine();

        //check if username exists or not to make sure it is unique
        if(findUser(name) != null){
            System.out.println("User already exists!");
            return;
        }

        // check if is admin or not
        System.out.print("Is user admin?(yes/no): ");
        String isAdmin = scanner.nextLine();

        // if is Admin create Admin user
        User user;

        if(isAdmin.equalsIgnoreCase("yes")){
            user = new Admin(name);
        }else{
            user = new User(name);
        }

        users.add(user);
        System.out.println("--------- user has been created successfully ----------");
    }

    private void sendMessage(){
        //get username of sender
        System.out.print("From: ");
        String senderName = scanner.nextLine();

        //get username of receiver
        System.out.print("To: ");
        String receiverName = scanner.nextLine();

        User foundSender = null;
        User foundReceiver = null;

        //search about it in the list
        foundSender =  findUser(senderName);
        foundReceiver = findUser(receiverName);

        // check on flags
        if(foundSender != null && foundReceiver != null){
            System.out.print("Enter your message: ");
            String messageStr = scanner.nextLine();
            Message message = new Message(foundSender.getName(),foundReceiver.getName(),messageStr);

            // to save the message
            messages.add(message);
            System.out.println("Message sent!");
        }

        if(foundSender == null) System.out.println("Sender not found: " + senderName);
        if(foundReceiver == null) System.out.println("Receiver not found: " + receiverName);
    }

    private User findUser(String name){
        for(User user : users){
            if(user.getName().equals(name)){
                return user;
            }
        }

        return null;
    }

    private void viewMessages(){
        System.out.print("Enter name of user to show received messages=> ");
        String name = scanner.nextLine();
        User user = null;
        if(name != null){
            // check if user exists or not
            user = findUser(name);

            //get all the messages the user has
            if( user == null){
                System.out.println("User Not Found");
                return;
            }

            showReceivedMessages(name);
        }
    }

    // only admins are allowed
    private void broadcastMessage(){
        System.out.print("Enter Sender Admin username: ");
        String username = scanner.nextLine();

        // check if user is admin or not
        User user = findUser(username);

        if(user == null){
            System.out.print("User Not Found");
            return;
        }

        // if user found but is not admin
        if(!user.isAdmin()){
            System.out.print("Not Allowed Role");
            return;
        }

        // get message
        System.out.print("Enter Message: ");
        String messageStr = scanner.nextLine();

        // if user is admin
        for(User u : users){
            if( user != u){
                Message message = new Message(username,u.getName(),messageStr);
                messages.add(message);
            }
        }
        System.out.print("Message BroadCasted Successfully");
        System.out.println("------------------------------------");
        return;
    }

    // delete message using index
    private void deleteMessage(){
        // enter username
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        //check if user exists or not
        User user = findUser(username);

        // print the received messages
        if(user == null){
            System.out.print("User Not Found");
            return;
        }

        //collect received messages to show it in good way
        ArrayList<Message> received = new ArrayList<>();
        for(Message m : messages){
            if(m.getReceiver().equals(username)){
                received.add(m);
            }
        }

        if(received.isEmpty()){
            System.out.println("No messages to delete.");
            return;
        }
        // show with clean 1-based indices
        System.out.println("\n----- Received Messages ----");
        for(int i = 0; i < received.size(); i++){
            System.out.println((i + 1) + ". " + received.get(i));
        }

        //enter the index starting from 1
         System.out.print("Enter index of message to delete: ");
        int index = Integer.parseInt(scanner.nextLine());
        

        //check on the index and remove it from array
        if(index < 1 || index > received.size()){
            System.out.println("Index out of range");
            return;
        }

        // get the message from received array and then delete it
        Message toDelete = received.get(index - 1);
        messages.remove(toDelete);

    
        System.out.println("Deleted: " + toDelete);
        System.out.println("Deleted Message Successfully");
        System.out.println("------------------------------------");
    }   

    private void showReceivedMessages(String username){
        System.out.println("\n----- Received Messages ----");

        // print the messages
        for(int i = 0;i< messages.size(); i++){
            if(messages.get(i).getReceiver().equals(username)){
                System.out.println(i+1 +". "+messages.get(i));
            }
        }
    }

    public static void main(String[] args) {
        ChatSystem chat = new ChatSystem();

        while(true){
            System.out.println("\n--- Chat Menu ---");
            System.out.println("1. Create User");
            System.out.println("2. Send Message");
            System.out.println("3. View Messages");
            System.out.println("4. Broadcast Message");
            System.out.println("5. Delete Message");
            System.out.println("6. Exit");           

            System.out.print("Enter Your choice (1-6): ");
            String choice = chat.scanner.nextLine();
            switch(choice){
                case "1":
                    chat.createUser();
                    break;
                case "2":
                    chat.sendMessage();
                    break;
                case "3":
                    chat.viewMessages();
                    break;
                case "4":
                    chat.broadcastMessage();
                    break;
                case "5":
                    chat.deleteMessage();
                    break;
                case "6":
                    System.out.println("Exiting..."); 
                    return;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }  
    }
}