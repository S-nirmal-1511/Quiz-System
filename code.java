import java.util.Scanner;

public class quiz_system {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("|-----------------WELCOME TO QUIZ SYSTEM ----------------|");
        System.out.print("enter your good name:");
        String name=scan.nextLine();
        System.out.println("--------------------------------------------");
        System.out.println("hello ! " +name + " ! please attend all the MCQ questions>>>");
        System.out.println("--------------------------------------------");
        // System.out.println("Enter your subject: NORMAL MATHS or JAVA MCQ model questions");
        
        

        String[] questions={"1.add 2+2=? option no.1)3,no.2)4,no.3)5,no.4)6",
        "2.sub 10-5=? option no.1)3,no.2)4,no.3)5,no.4)6" ,
         "3.multi 10*2=? option no.1)10 ,no.2)20,no.3)30,no.4)60"};
         int[] answers={2,3,2};
          int score=0;
         
        //  List<Integer> a=new ArrayList<>();
         for(int i=0;i<questions.length;i++){
            System.err.println(questions[i]);
            System.out.println("enter your answer :");
         
         try{
            int ans=scan.nextInt();
           
            if(ans<1 || ans>4){
                throw new Exception("Answer must be between 1 and 4");
            }else if(ans==answers[i]){
                  System.out.println("correct");
                  score++;
            }
            else{
                System.out.println("wrong answer");
            }   
             }
            
            catch(Exception e){
                System.out.println("error: "+e.getMessage());
            }    
        
            // finally{
            //     System.out.println("thankyou for attending!");
            // }  
      }
         System.out.println("--------------------------------------------");
         System.out.println("total score:"+score + "/" + questions.length);
          System.out.println("--------------------------------------------");
         System.out.println("thankyou for attending!");
    }
    
}
