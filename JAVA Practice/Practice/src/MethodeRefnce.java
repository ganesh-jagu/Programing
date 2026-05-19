import java.util.*;
public class MethodeRefnce {
    public static void main(String args[])
    {
        List <String> name= new ArrayList<>(Arrays.asList("Ganesh","nani","Thanu","sai"));
        name.add("devi");
        Collections.sort(name,String::compareTo);
//        name.stream().map(String::toUpperCase).forEach(System.out::println);
        List<family> fmi=name.stream().map(family::new).toList();
        //name.forEach(family::new);

//        family fm= new family();

     }

}
class family{
    String name;
    public family(String name)
    {
        this.name=name;
        System.out.println("my name is "+name);
    }
}
