class L4 {
    
    String name = "Vidit";
    int SapId = 590012151;
    int Batch = 25;
   
    String subjectName; 

    void show() {
        System.out.println("Name: " + name);
        System.out.println("Subject: " + subjectName);
        System.out.println("-----------------");
    }
}

class L3 {
    public static void main(String[] args) {
      
        L4 subject1 = new L4();
        subject1.subjectName = "OOPS";
        subject1.show();


        L4 subject2 = new L4();
        subject2.subjectName = "Python";
        subject2.show();
    }
}