class getset {
    private String name;
    private int mark;
    
    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void  setMarks(int mark){
        if (mark > 0 && mark <= 100){
            this.mark = mark;
        }
        else{
            System.out.println("Ivalid");
        }
    }
    public int getMarks(){
        return mark;
    }
    public static void main(String[] args) {
        getset s = new getset();
        s.setName("Anu");
        s.setMarks(89);
        System.out.println("Name : " + s.getName());
        System.out.println("Mark : " + s.getMarks());
    }
}
