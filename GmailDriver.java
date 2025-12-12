 import java.util.ArrayList;
import java.util.Arrays;
 import java.util.Scanner;
 public class GmailDriver{
 public static void main(String[] args) {
 	Gmail gmail=new Gmail();
 	gmail.launchApplication();

 }
}

 class User{
	private String name;
	private long contact;
	private String mail;
	private String dob;
	private String password;
	private ArrayList<Mail> sendMail=new ArrayList<Mail>();
	private ArrayList<Mail> inboxMail=new ArrayList<Mail>();
	private ArrayList<Mail> starredMail=new ArrayList<Mail>();
	private ArrayList<Mail> draftMail=new ArrayList<Mail>();
	private ArrayList<Mail> binMail=new ArrayList<Mail>();

	public User(String name,long contact, String mail,String dob,String password)
	{
		super();
		this.name=name;
		this.contact=contact;
		this.mail=mail;
		this.dob=dob;
		this.password=password;
	}

	public String getMail(){
		return this.mail;
	}
	public String getPassword(){
		return this.password;
	}
	public void sendMail(Mail send){
		sendMail.add(send);
	}
	public void inboxMail(Mail inbox){
		inboxMail.add(inbox);
	}
    public void draftMail(Mail draft){
    	draftMail.add(draft);
    }
    public String getName(){
    	return this.name;
    }
    public ArrayList<Mail>getInboxMail(){
    	return this.inboxMail;
    }
    public ArrayList<Mail>getSendMail(){
    	return this.sendMail;
    }
    public ArrayList<Mail>getDraftMail(){
    	return this.draftMail;
    }

	
}
 class Mail{
	private String sender;
	private String reciver;
	private String subject;
	private String body;

	public Mail(String sender,String reciver,String subject,String body)
     {
     	super();
     	this.sender=sender;
     	this.reciver=reciver;
     	this.subject=subject;
     	this.body=body;

     }
     public void getMailInfo(){
     	System.out.println("*****MAIL*******");
     	System.out.println("Receiver:  "+reciver);
     	System.out.println("Sender:  "+sender);
     	System.out.println("Subject:  "+subject);
     	System.out.println("Body:  "+body);
}

     
     public String getRecevierMail() {
     	return this.reciver;
     }
     public void setRecevierMail(String newReceiverMail){
     	this.reciver= newReceiverMail;
     }
     public void setSubject(String newSubject){
     	this.subject=newSubject;
     }
     public void setBody(String newBody){
     	this.body=newBody;
     }
     public String getSender() {
     	return this.sender;
     }
    
    }      class Gmail {
    	ArrayList<User>userList=new ArrayList<User>();
    	public void launchApplication(){
    		for(;;){
    			System.out.println("\n  **** WELCOME TO GMAIL **** ");
    			System.out.println("1.CREATE ACCOUNT");
    			System.out.println("2.LOGIN");
    			System.out.println("3.EXIT");
    			System.out.print("\n Enter Your Option: ");
    			int option=new Scanner(System.in).nextInt();
    			switch(option){
    			case 1-> createAccount();
    			case 2-> login();
    			case 3->System.exit(0);
    			default->System.out.println("\n  INVALID OPTION \n");

    			}
    		}
    	}

    	private void login(){
    		System.out.println("\n  LOGIN MODULE ");
    		System.out.print("Email id : ");
    		String userMail=new Scanner(System.in).next();
    		if(!(userMail.endsWith("@gmail.com"))) {
    			userMail+= "@gmail.com" ;

    		}
    		System.out.print("password: ");
    		String userPassword = new Scanner(System.in).next();

    		for(User user: userList){
    			if(userMail.equals(user.getMail())
    				&& userPassword.equals(user.getPassword()))
    			{
    				homePage(user);
    			}
    		}
              
              System.out.println("\n INVALID CRED \n");
    	}

    	private void createAccount() {
    		System.out.println("\n  CREATE ACCOUNT MODULE ");
    		System.out.print("First Name: ");
    		String firstName=new Scanner(System.in).next();

    		System.out.print("Last Name : ");
    		String lastName=new Scanner(System.in).next();

    		System.out.print("Contact : ");
    		long contact=new Scanner(System.in).nextLong();
    		String mail=null;

    		outerLoop:  
    		for(;;){
    			System.out.print("Email : ");
    			mail=new Scanner(System.in).next();
    			//check if email if already exits
    			for(User ele :userList ){
                     if(mail.equals(ele.getMail())){
                     	System.out.println("\n MAIL-ID ALREADY EXIT \n ");
                     	String[] suggestion = suggestions(firstName);
                          int srno=1;
                          for(String newMailId : suggestion){
                          	System.out.println(srno++  +" : "+newMailId);
                          }
                          System.out.println("4. No-Suggestion");
                          System.out.print("\nEnter the srno : ");
                          int opt = new Scanner(System.in).nextInt();
                          if(opt==1){
                          	mail= suggestion[0];
                          	break outerLoop;
                          } else if(opt==2){
                          	mail= suggestion[1];
                          	break outerLoop;
                          }
                          else if(opt==3){
                          	mail=suggestion[2];
                          	break outerLoop;
                          }
                     	
                     	continue outerLoop;
                     }
                 }
                 break;
    			}
    			System.out.print("DOB : ");
    			String dob=new Scanner(System.in).next();
    			System.out.print("password : ");
    			String password=new Scanner(System.in).next();

    			User newUser=new User(firstName + " "+ lastName,
    				contact,mail,dob,password);
    			userList.add(newUser);

    	}

    	private String[] suggestions(String name){
    		String[] suggestion=new String[3];
    		for(int i=0;i<=2;i++){
    			String randomNumber ="";
    			for(int j=1;j<=4;j++){
    				int dgt=(int)(Math.random()*10);
    				randomNumber +=dgt;
    			}
    			String gmail=name+randomNumber +"@gmail.com";

    			for(User ele: userList){
    				if(gmail.equals(ele.getMail())){
    					i--;
    					continue;
    				}
    			}
    			suggestion[i] = gmail;
    		}
    		return suggestion;
    	}

    	private void homePage(User user){
    		for(;;){
    			System.out.println("\n **** HOME PAGE MODULE ****");
    		 System.out.println("1.Compose Mail");
    		 System.out.println("2.Draft");
    		 System.out.println("3.Send Mails");
    		 System.out.println("4.Inbox Mail");
    		 System.out.println("5.All Mail");
    		 System.out.println("6.Starred Mail");
    		 System.out.println("7.Logout");
    		 System.out.print("Enter an option : ");
    		 int option=new Scanner(System.in).nextInt();
    		 switch(option){
    		 case 1 ->composeMail(user);
    		 case 2-> draftModule(user);
    		 case 3->sendModule(user);
    		 case 4->inboxModule(user);
    		 case 5->allMailModule(user);
    		 case 6->starredMailModule(user);
    		 case 7->logout(user);
    		 	}

    		}
    	}

    	private void logout(User user){
    	System.out.println("\n THANK YOU" +user.getName() +" FOR USING GMAIL \n");
    	launchApplication();

    	}

    	private void starredMailModule(User user){
    		System.out.println("\n STARRED MAIL MODULE \n");
         }

         private void allMailModule(User user){
         	System.out.println("\n ALL MAIL MODULE \n");
         	sendModule(user);
         	System.out.println("******************************");
            inboxModule(user);
         }

         private void inboxModule(User user){
         	System.out.println("\n INBOX MODULE \n  ");
         	ArrayList<Mail> inboxList=user.getInboxMail();
         	for(Mail ele : inboxList){
         		ele.getMailInfo();
         		System.out.println("___________________________________");

         	}
         }

         private void sendModule(User user){
         	System.out.println("\n SEND MODULE  \n ");
         	ArrayList<Mail> sendList=user.getSendMail();
         	for(Mail ele : sendList){
         		ele.getMailInfo();
         		System.out.println("___________________________________");

         }
    }

    private void draftModule(User user){
    	System.out.println("\n DRAFT MAIL MODULE \n");
    	ArrayList<Mail> draftList=user.getDraftMail();

    	if(draftList.size()==0){
    		System.out.println("\n NO DRAFT FOUND \n");
    		return;
    	}
    	int srno=1;

         	for(Mail ele : draftList){
         		System.out.println("SRNO DRAFTS: "+srno++);
         		ele.getMailInfo();
         		System.out.println("___________________________________");
           }
           System.out.print("\n DO U WANT SEND/EDIT A DRAFT (YES/NO) : ");
           String resp= new Scanner(System.in).next();
           if(resp.equalsIgnoreCase("YES")){
            System.out.print("\n Enter the srno: ");
            int num=new Scanner(System.in).nextInt();
            Mail editSend=draftList.get(num-1);
            System.out.print("DO U WANT TO \n1.Edit \n.Send : ");
             int opt=new Scanner(System.in).nextInt();
             if(opt==1){
                editDraft(editSend);
             }
             else if(opt==2){
                user.sendMail(editSend);
                String toUserMail = editSend.getRecevierMail();
                User toUserObject=null;
                for(User ele : userList)
                {
                    if(ele.getMail().equals(toUserMail)){
                        toUserObject=ele;
                    }
                }
                toUserObject.inboxMail(editSend);
                draftList.remove(num-1);
                System.out.println("\nMAIL HAS BEEN SEND SUCCESSFULLY FROM DRAFT\n");
             }
           }
      }
      private void editDraft(Mail editSend){
        System.out.println("\n EDIT DRAFT MODULE \n");
        editSend.getMailInfo();
        System.out.print("\n WHAT DO U WANT TO EDIT: ");
        System.out.println("1.To \n.Subject \n3.Body ");
        System.out.print("\n Enter your option: ");
        int opt=new Scanner(System.in).nextInt();
        User toUser=null;
        for(User ele:userList){
            if(editSend.getRecevierMail().equals(ele.getMail())){
                toUser=ele;
                break;
            }
        }
        switch(opt){
        case 1 ->{
            outerLoop:
            for(;;){
                System.out.print("To : ");
                String toMail=new Scanner(System.in).next();
                for(User ele: userList){
                    if(toMail.equals(ele.getMail())){
                        editSend.setRecevierMail(toMail);
                        toUser=ele;
                        break outerLoop;
                    }
                }
                System.out.println("\n USER NOT FOUND \n ");
            }
            break;
        }
    case 2->{
        System.out.print("\n Enter subject : ");
        String newSubject=new Scanner(System.in).nextLine();
        editSend.setSubject(newSubject);
        break;
    }
    case 3->{
           System.out.print("\n Enter body: ");
           String newBody=new Scanner(System.in).nextLine();
           editSend.setBody(newBody);
           break;
         }
     default->System.out.println("\n INVALID OPTION \n");
        }
        User fromUser=null;
        for(User ele : userList){
            if(editSend.getSender().equals(ele.getMail())){
                fromUser=ele;
                break;
            }
        }
        fromUser.sendMail(editSend);
        toUser.inboxMail(editSend);
        int srno=1;
        ArrayList<Mail>draftList=fromUser.getDraftMail();
        for(Mail ele: draftList){
            if(ele.equals(editSend)){
                break;
            }
            srno++;
        }
        fromUser.getDraftMail().remove(srno-1);
        System.out.println("\n MAIL HAS BEEN SEND SUCCESSFULLY FROM DRAFT\n");
      }

      private void composeMail(User user){
      	User toUser=null;
      	System.out.println("\n COMPOSE MAIL \n");
      	System.out.println("From : " +user.getMail());

      	outerLoop:
      	for(;;){
      		System.out.print("To: ");
      		String toMail=new Scanner(System.in).next();
      		for(User ele :userList){
      			if(toMail.equals(ele.getMail())){
      				toUser=ele;
      				break outerLoop;
      			}
              }
              System.out.println("\n USER NOT FOUND \n");
      	}
      	System.out.print("Subject : ");
      	String subject=new Scanner(System.in).nextLine();
      	System.out.print("Body : ");
      	String body=new Scanner(System.in).nextLine();
      	Mail newMail=new Mail(user.getMail(), toUser.getMail(),
      		              subject,body);
      	System.out.println("DO U WANT TO SEND : ");
      	String resp= new Scanner(System.in).next();
      	if(resp.equalsIgnoreCase("YES")){
      		user.sendMail(newMail);
            toUser.inboxMail(newMail);
            System.out.println("\n MAIL HAS BEEN SEND SUCCESSFULLY\n ");

      	}
      	else{
      		user.draftMail(newMail);
      	}
      }
  }
