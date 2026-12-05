package java_CMD_consoleApp;
import java.io.*;
import java.net.*;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Chat_Sever {
	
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

	    
	    
	    // TIMESTAMP FORMAT
	    private static final DateTimeFormatter TIME_FORMAT =
	            DateTimeFormatter.ofPattern("HH:mm:ss");

	    // GET CURRENT TIME
	    private static String getTimestamp() {
	        return "[" + LocalTime.now().format(TIME_FORMAT) + "] ";
	    }
	    
	    // CLEAR SCREEN METHOD (REUSABLE)
	    public static void clearScreen() {
	        System.out.print("\033[H\033[2J");
	        System.out.flush();
	    }
	
	   static Set<PrintWriter> clients =
	            ConcurrentHashMap.newKeySet();
              //LOCAL VARIABLES
	   
	  public static final boolean SocketConnectionHandler =false;
	   public static final boolean ClientHandler =false;
	   
	   
	   
	    public static void main(String[] args) {
    
	        int port = 5000;
	         boolean SocketConnectionHandler =true;
	 	     boolean ClientHandler =true;
	 	    
	        try (ServerSocket server = new ServerSocket(port)) {
                        
	        	
	        	
	        	
	        	
	        	System.out.println(
	        			  Chat_Sever.PURPLE + Chat_Sever.BOLD +

	        			    """

	        			       ███████╗███████╗██████╗ ██╗   ██╗███████╗██████╗
	        			       ██╔════╝██╔════╝██╔══██╗██║   ██║██╔════╝██╔══██╗
	        			       ███████╗█████╗  ██████╔╝██║   ██║█████╗  ██████╔╝
	        			       ╚════██║██╔══╝  ██╔══██╗╚██╗ ██╔╝██╔══╝  ██╔══██╗
	        			       ███████║███████╗██║  ██║ ╚████╔╝ ███████╗██║  ██║
	        			       ╚══════╝╚══════╝╚═╝  ╚═╝  ╚═══╝  ╚══════╝╚═╝  ╚═╝

	        			    """ +

	        			    Chat_Sever.CYAN + Chat_Sever.BOLD +

	        			    """
	        			                TCP SERVER CONTROL PANEL
	        			          >>> NETWORK COMMUNICATION INFRASTRUCTURE <<<

	        			    """ +

	        			    Chat_Sever.PURPLE + Chat_Sever.BOLD +

	        			    """
	        			       [ SERVER CONFIGURATION ]
	        			    """ +

	        			    Chat_Sever.CYAN +
	        			    "\n       SERVER PORT        : " + port +
	        			    "\n       NETWORK PROTOCOL   : TCP" +
	        			    "\n       SERVER MODE        : MULTI-CLIENT\n\n" +

	        			    Chat_Sever.PURPLE + Chat_Sever.BOLD +

	        			    """
	        			       [ CORE SERVICES ]
	        			    """ +

	        			    Chat_Sever.GREEN +

	        			    "\n       [+] SOCKET ENGINE       : " +
	        			    (SocketConnectionHandler  ? "ACTIVE" : "OFFLINE") +

	        			    "\n       [+] CONNECTION HANDLER : " +
	        			    (SocketConnectionHandler ? "ACTIVE" : "OFFLINE") +

	        			    "\n       [+] MESSAGE BROADCASTER: " +
	        			    (ClientHandler  ? "ACTIVE" : "OFFLINE") +

	        			    "\n       [+] CLIENT MANAGEMENT : " +
	        			    (ClientHandler ? "ACTIVE" : "OFFLINE") +

	        			    Chat_Sever.CYAN + Chat_Sever.BOLD +

	        			    "\n\n       >>> SERVER STATUS: " +

	        			    (SocketConnectionHandler 
	        			        ? "OPERATIONAL"
	        			        : "DEGRADED") +

	        			    " <<<\n" +

	        			    Chat_Sever.RESET
	        		);
	        	
	        	  System.out.println(
	        	            Chat_Sever.GREEN + Chat_Sever.BOLD +
	        	            getTimestamp() +
	        	            "[LISTENING] Waiting for incoming connections on port " +
	        	            port +
	        	            Chat_Sever.RESET
	        	        );
	        	
	        	 while (true) {
		            	
	       
		                // Accept a new client
	        		 Socket socket =new Socket();
		                 socket = server.accept();
		                new ClientHandler(socket).start();
		                String serverIP=socket.getInetAddress().getHostAddress();
		        		 System.out.println(   Chat_Sever.BLUE + "   [HOST ADDRESS ]  : " + RESET +  Chat_Sever.YELLOW +serverIP + "\n"+Chat_Sever.RESET );
		                clearScreen();
		           
		                
		                System.out.print(
		                		 Chat_Sever.GREEN +  Chat_Sever.BOLD +
		                        "\n[+] NEW CLIENT CONNECTED!" +
		                        Chat_Sever.RESET
		                    );

		                    System.out.println(
		                    		 Chat_Sever.CYAN +
		                        ": IP ADDRESS: " +
		                        socket.getInetAddress().getHostAddress() +
		                        Chat_Sever.RESET
		                    );
		 
	                                    
		           
		            }
	        	
         

	        } catch (IOException e) {
	            e.printStackTrace();
	          
	        }
	    }

	    // Send a message to every connected client
	    static void broadcast(String message) {

	        for (PrintWriter client : clients) {
	            synchronized (client) {
	                client.println(message);
	            }
	        }
	       
	    }

	    static class ClientHandler extends Thread {

	        private Socket socket;
	        private PrintWriter output;

	        ClientHandler(Socket socket) {
	            this.socket = socket;
	        }

	        public void run() {

	            try {

	                BufferedReader input = new BufferedReader(
	                    new InputStreamReader(socket.getInputStream())
	                );

	                output = new PrintWriter(
	                    socket.getOutputStream(), true
	                );

	                // First message is the username
	                String username = input.readLine();

	                if (username == null || username.isBlank()) {
	                    return;
	                }

	                clients.add(output);
                        //SerVer and client side joined the chat message
	                System.out.println(  Chat_Sever.YELLOW + Chat_Sever.BOLD +
	                        getTimestamp() + Chat_Sever.RESET +  Chat_Sever.GREEN +
	                        "[+] " + username + Chat_Sever.RESET+ Chat_Sever.WHITE +" has joined the chat!" +
	                        Chat_Sever.RESET);

	                
	                broadcast(   Chat_Sever.YELLOW + Chat_Sever.BOLD +
	                        getTimestamp() + Chat_Sever.RESET +  Chat_Sever.GREEN +
	                        "[+] " + username + Chat_Sever.RESET+ Chat_Sever.WHITE +" has joined the chat!" +
	                        Chat_Sever.RESET);

	                String message;

	                // Keep receiving messages
	                while ((message = input.readLine()) != null) {
                                      
	                    if (message.equalsIgnoreCase("/quit")) {
	                    	 System.out.println(   Chat_Sever.RED + Chat_Sever.BOLD +
	                    	            getTimestamp() +
	                    	            "[-] " + username + " disconnected." +
	                    	            Chat_Sever.RESET);
	                    	
	                        break;
	                    }

	                     System.out.println(
	                    		 
	                    		 Chat_Sever.YELLOW + Chat_Sever.BOLD + " >>>"+ Chat_Sever.RESET+
	                    			        // TIME - GREEN
	                    		  Chat_Sever.ORANGE + Chat_Sever.BOLD +
	                    	        getTimestamp()+ Chat_Sever.RESET+

	                    	        // USERNAME - BLUE
	                    	        Chat_Sever.BLUE + Chat_Sever.BOLD +
	                    	        username +

	                    	        Chat_Sever.RESET + ": " +

	                    	        Chat_Sever.GREEN +
	                    	        message +

	                    	        Chat_Sever.RESET
	                        );

	                    // Send message to everyone
	                    broadcast(  
	                    		
	                    		Clients_code.GREEN + "┌──[ " +
	                            Clients_code.BLUE + username +
	                            Clients_code.GREEN + " ] " +
	                            Clients_code.ORANGE + getTimestamp() +Clients_code.RESET+
	                            Clients_code.GREEN + " ──┐\n" +
	                            Chat_Sever.YELLOW + Chat_Sever.BOLD + " >>>"+ Chat_Sever.RESET+
	                            "│ " + Clients_code.CYAN + message +
	                            Clients_code.GREEN + " \n" +
	                            "    └────────────────────────────────────────┘" +
	                            Clients_code.RESET);
	                }

	            } catch (IOException e ) {

	                System.out.println(   Chat_Sever.RED + Chat_Sever.BOLD +
	                        getTimestamp() +
	                        "[SERVER ERROR!] "+
	                        Chat_Sever.RESET);

	            } finally {

	                if (output != null) {
	                    clients.remove(output);
	                }

	                try {
	                    socket.close();
	                } catch (IOException e) {
	                    e.printStackTrace();
	                }
	            }
	        }
	    }

}
