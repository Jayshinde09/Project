// import java.util.*;

// //The difference between a built-in array and an ArrayList in Java, is that the size of an array cannot be modified (if you want to add or remove elements to/from an array, you have to create a new one). While elements can be added and removed from an ArrayList whenever you want.
// //Linked List
// public class Data
// {
//  public static void main(String[] args)
//  {
//   ArrayList<String> cars = new ArrayList<String>();
//   cars.add("HONDA RS");
//   cars.add("HUNTER 350");
//   cars.add("Triump speed 400T");
//   cars.add("TVS ronin");

//   cars.add(2,"CB300");
//   System.out.println(cars.get(3));
//   cars.set(0,"Mazda");
//   System.out.println(cars);
//   System.out.println(cars.remove(0));
//   System.out.println(cars.size());
//   Collections.sort(cars);
//   for(String i :cars)
//   {
//     System.out.println(i);
//   }

//  }
// }


// How the ArrayList works
// The ArrayList class has a regular array inside it. When an element is added, it is placed into the array. If the array is not big enough, a new, larger array is created to replace the old one and the old one is removed.

// How the LinkedList works
// The LinkedList stores its elements in "containers." The list has a link to the first container and each container has a link to the next container in the list. To add an element to the list, the element is placed into a new container and that container is linked to one of the other containers in the list.
// import java.util.*;

// //LinkedList

// public class Data{
//     public static void main(String[] args)
//     {
//         LinkedList<String> cars = new LinkedList<String>();
//         // cars.add("Hunter 350");
//         // cars.add("Honda RS");
//         // cars.add("BMW ");
//         // cars.add("Triump speed 400T");
//         // // System.out.println(cars);
//         // cars.addFirst("BMW");
//         // cars.set(2,"Audi");
//         // cars.addLast("Mercedes");
//         // System.out.println(cars);
//         // System.out.println(cars.getFirst());
//         // System.out.println(cars.getLast());
//         //  System.out.println(cars.size());

//         LinkedList<Integer> a =  new LinkedList<Integer>();
//         a.add(1);
//         a.add(7);
//         a.add(9);
//         a.add(4);
//         // Collections.sort(a);
        
//         for(int i:a){
//             System.out.println(i);
//         }
        
        
//     }
// }

import java.util.*;

public class Data
{
    public static void main(String[] args)
    {
        // HashSet<String> cars = new HashSet<>();
        // cars.add("Honda RS");
        // cars.add("CBRS 350");
        // cars.add("triump 400");
        // cars.add("Hunter 350");
        // cars.add("Ronin");


        // System.out.println(cars);
        // HashSet<Integer> a  =  new HashSet<>();
        // a.add(200);
        // a.add(300);
        // a.add(400);
        // a.add(600);
        // a.add(900);
        // a.add(200);
        // System.out.println(a);
        // System.out.println(a.contains(400));
        // System.out.println(a.size());
        // // for(String i :cars)
        // // {
        // //     System.out.println(cars);
        // // }

        //Treeset

        // TreeSet<Integer> a  =  new TreeSet<Integer>();
        // a.add(200);
        // a.add(350);
        // a.add(100);
        // a.add(500);
        // a.add(700);
        // System.out.println(a);
        // System.out.println(a.contains(200));
        // a.remove(350);
        // System.out.println(a);
        // System.out.println(a.size());
        // for(int i:a)
        // {
        //     System.out.println(i);
        // }
     
     //LinekedHashSet preserves the insertion order
    // LinkedHashSet<Integer> a  =  new LinkedHashSet<Integer>();
    //     a.add(200);
    //     a.add(350);
    //     a.add(100);
    //     a.add(500);
    //     a.add(700);
    //     System.out.println(a);
    //     System.out.println(a.contains(200));
    //     a.remove(350);
    //     System.out.println(a);
    //     System.out.println(a.size());
    //     for(int i:a)
    //     {
    //         System.out.println(i);
    //     }

    // HashMap<Integer , String> s = new HashMap<Integer , String>();
    // s.put(1 , "Honda rs");
    // s.put(2,"Hunter 350");
    // s.put(7,"Mazda");
    // s.put(4 , "RS");
    // s.put(5,"Scorpio N");
    // System.out.println(s);
    // System.out.println(s.get(5));
    // // System.out.println(s.get("RS"));
    // System.out.println(s.size());
    // for(int i:s.keySet())
    // {
    // System.out.println(i);
    // }
    //  for(String i:s.values())
    // {
    // System.out.println(i);
    // }
   
//    TreeMap<Integer , String> s = new TreeMap<Integer , String>();
//     s.put(1 , "Honda rs");
//     s.put(2,"Hunter 350");
//     s.put(7,"Mazda");
//     s.put(4 , "RS");
//     s.put(5,"Scorpio N");
//     System.out.println(s);
//     System.out.println(s.get(5));
//     // System.out.println(s.get("RS"));
//     System.out.println(s.size());
//     for(int i:s.keySet())
//     {
//     System.out.println(i);
//     }
//      for(String i:s.values())
//     {
//     System.out.println(i);
//     }

    // LinkedHashMap<Integer , String> s = new LinkedHashMap<>();
    // s.put(1,"Mazda");
    // s.put(2,"Honda RS");
    // s.put(3,"Hunter 350");
    // s.put(4 , "Bullet");
    // s.put(5,"Triump speed 400");
    // System.out.println(s.size());
    // System.out.println(s.get(3));
    // System.out.println(s);

    ArrayList<String> s = new ArrayList<String>();
    s.add("Honda rs");
    s.add("Hunter 350");
    s.add("Bullet");
    s.add("triump speed 400");
    Iterator<String> it = s.iterator();
    // System.out.println(it.next());
    // while(it.hasNext())
    // {
    //      System.out.println(it.next());
    // }

    // Collections.sort(s);
    // int index = Collections.binarySearch(s, "triump speed 400");
    // System.out.println(index);
    // System.out.println(Collections.max(s));
    // System.out.println(Collections.min(s));
    Collections.shuffle(s);
    // Collections.frequency(s);
    System.out.println(s);
    //  System.out.println(Collections.frequency("Bullet"));


  
    
    

    


    }
}