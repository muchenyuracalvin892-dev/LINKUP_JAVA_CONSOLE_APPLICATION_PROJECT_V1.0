package java_CMD_consoleApp;
import java.io.*;
import java.net.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Clients_code {
	
    public static final String RESET = "\033[0m";

    public static final String RED = "\033[31m";
    public static final String GREEN = "\033[32m";
    public static final String YELLOW = "\033[33m";
    public static final String BLUE = "\033[34m";
    public static final String PURPLE = "\033[35m";
    public static final String CYAN = "\033[36m";
    public static final String WHITE = "\033[37m";
    public static final String ORANGE = "\u001B[38;5;208m";
    public static final String BOLD = "\033[1m";
    public static final String DIM = "\033[2m";

    public static final String BG_BLACK = "\033[40m";
    public static final String BG_PURPLE = "\033[45m";

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    // GET CURRENT TIME
    private static String getTimestamp() {
        return "[" + LocalTime.now().format(TIME_FORMAT) + "] ";
    }
	
	
	
	
	  public static void main(String[] args) {

	        String serverIP = "192.168.100.6";
	        int port = 5000;
	        
	        try {

	            // Connect to server
	            Socket socket = new Socket(serverIP, port);
	            System.out.println(
	            	    Chat_Sever.PURPLE + Chat_Sever.BOLD +

	            	    """
	            	    
	            	       ██╗     ██╗███╗   ██╗██╗  ██╗██╗   ██╗██████╗
	            	       ██║     ██║████╗  ██║██║ ██╔╝██║   ██║██╔══██╗
	            	       ██║     ██║██╔██╗ ██║█████╔╝ ██║   ██║██████╔╝
	            	       ██║     ██║██║╚██╗██║██╔═██╗ ██║   ██║██╔═══╝
	            	       ███████╗██║██║ ╚████║██║  ██╗╚██████╔╝██║
	            	       ╚══════╝╚═╝╚═╝  ╚═══╝╚═╝  ╚═╝ ╚═════╝ ╚═╝

	            	    """ +

	            	    Chat_Sever.CYAN + Chat_Sever.BOLD +

	            	    """
	            	                    CYBER TERMINAL
	            	          >>> NETWORK COMMUNICATION ENGINE <<<
	            	    """ +

	            	    Chat_Sever.PURPLE + Chat_Sever.BOLD +

	            	    """

	            	    """ +

	            	    Chat_Sever.GREEN + Chat_Sever.BOLD +

	            	    """
	            	       [+] TCP SOCKET ENGINE       READY
	            	       [+] MESSAGE BROADCASTER     READY
	            	       [+] CLIENT MANAGEMENT       READY

	            	              >>> SYSTEM STATUS: ONLINE <<<
	            	    """ +

	            	    Chat_Sever.RESET
	            	);
	            
	            
	            BufferedReader input = new BufferedReader(
	                new InputStreamReader(socket.getInputStream())
	            );

	            PrintWriter output = new PrintWriter(
	                socket.getOutputStream(), true
	            );

	            BufferedReader keyboard = new BufferedReader(
	                new InputStreamReader(System.in)
	            );

	            System.out.print(  Chat_Sever.CYAN + Chat_Sever.BOLD +
	                    "\n" + getTimestamp() +
	                    "[?] ENTER YOUR USERNAME: " +
	                    Chat_Sever.RESET);
	            System.out.print(" >>>");
	            String username = keyboard.readLine();

	            // Send username to server
	            output.println(username);

	            System.out.println( 
	            		Clients_code.PURPLE + Clients_code.BOLD +
	                    "\n◈ WELCOME TO LINKUP ◈" +
	                    Clients_code.RESET);
	            
	            
	            System.out.println("Type /quit to leave.");

	            // Thread responsible for receiving messages
	            Thread receiver = new Thread(() -> {

	                try {
	                    String message;

	                    while ((message = input.readLine()) != null) {
	                    	
	                    
	                   
	                    	 System.out.println(message);
	                    }

	                } catch (IOException e) {
	                    System.out.println( 
	                            Chat_Sever.RED + Chat_Sever.BOLD +
	                            getTimestamp() +
	                            "[!] " + username + ": has left the chat." +
	                            Chat_Sever.RESET);
	                }
	            });

	            receiver.setDaemon(true);
	            receiver.start();

	            // Main thread sends messages
	            String message;

	            while ((message = keyboard.readLine()) != null) {

	                output.println(message);

	                if (message.equalsIgnoreCase("/quit")) {
	                    break;
	                }

	                System.out.print("You: ");
	            }

	            socket.close();

	            System.out.println("You left the chat.");

	        } catch (IOException e) {
	            System.out.println("Could not connect to server.");
	            e.printStackTrace();
	        }
	    }

}
