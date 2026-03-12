import java.util.*;

class exp {
    public static void main(String[] args){
        HashMap<Integer,String> al = new HashMap<Integer,String>();

        al.put(1, "Navya");
        al.put(2,"Gaddam");
        al.put(3,"Dhubadhi");
        al.put(2,"jjj");
        al.put(5,"Rangaraju");

        System.out.println(al.get(1));  //key
        System.out.println(al.get(3));  //key
        System.out.println(al.get(5));  //key
        System.out.println(al.get(2));  //key

        al.remove(2); //key
        System.out.println(al.containsKey(2));
        System.out.println(al.containsValue("navya"));
        System.out.println(al.size());

        al.clear();
        System.out.println(al.size());
        System.out.println(al.getOrDefault(7,"no key"));
    }
}