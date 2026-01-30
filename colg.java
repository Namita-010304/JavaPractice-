package class_practice;


//Superclass
class Engineer {

 // Method of superclass
 void work() {
     System.out.println("Engineer is working");
 }
}

//Subclass extending Engineer
class CSEEngineer extends Engineer {

 // Method specific to CSEEngineer
 void coding() {
     System.out.println("CSE Engineer is coding");
 }
}

public class colg {
 public static void main(String[] args) {

     // Step 1: Create an object of subclass
     CSEEngineer cse = new CSEEngineer();

     /*
      * Step 2: UPCASTING
      * Parent class reference pointing to child class object
      * This happens implicitly (automatically)
      */
     Engineer eng = cse;

     // Can call only superclass methods using parent reference
     eng.work();   // ✅ Allowed
     // eng.coding(); ❌ Not allowed (reference type decides access) 

     /*
      * Step 3: DOWNCASTING
      * Converting parent reference back to child reference
      * This must be done explicitly
      */
     CSEEngineer cseEng = (CSEEngineer) eng;

     // Now we can call child-specific methods
     cseEng.coding();  // ✅ Allowed
 }
}
 

