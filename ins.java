class ins{
    static ins ob; //default
    private ins(){
    }
    static ins getinstance() {
        if(ob == null) {
            ob = new ins();
        return ob;
    }
        return ob;
    }
    String name2;
    String name1;
    String name3;
}
public static void main(String[] args) {
    ob = ins.getinstance();
    System.out.println(ob);
    Basic obj = Basic.getinstance();
    System.out.println(obj);
}