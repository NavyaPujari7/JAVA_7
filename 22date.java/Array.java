import java.util.ArrayList;

class Array{
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>(); 
        al.add(12);
        al.add(13);
        al.add(77);
        ListIterator<Integer> il=al.listIterator();
        while(il.hasNext()) {
            int in = il.next();
            if(in==77)
                il.add(10);
            System.out.println(in);
}
while(il.hasPrevious()) {
    il.remove();
    System.out.println(il.previous());
}
iterator<Integer>ali = al.iterator();
while(ali.hasNext()) {
    System.out.println(ali.next());
}
for(int i=0;i<al.size();i++) {
    System.out.println(al.get(i));
}
for(Integer i:al) {
    System.out.println(i);
}
        }
        System.out.println(il.hasNext());
        System.out.println(il.hasPrevious());
        while(il.hasPrevious()) {
            System.out.println
        }
        Iterator<Integer> ali = al.iterator();
        while(ali.hasNext()) {
            System.out.println(ali.next)
        }


        System.out.println(al);
        System.out.println(al.indexOf(53)); //value
        System.out.println(al.set(1, 78)); //index
        System.out.println(al.get(1)); //index
        System.out.println(al.isEmpty());
        System.out.println(al.contains(77)); //value
        System.out.println(al.toString());
        System.out.println(al);
        System.out.println(al.remove(0)); //index position
        System.out.println(al);


        for (int i=0;i<al.size();i++){
            System.out.println(al.get(i));
        }
        for(Integer i:al) {
            System.out.println(i);
        }
    }
}