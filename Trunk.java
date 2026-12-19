public class Trunk
   {
    Trunk prev;
    String str;
 
    Trunk(Trunk prev, String str)
    {
        this.prev = prev;
        this.str = str;
    }
      // please use the following pieces of code to display your tree in a more easy to follow style (Note* you'll need to place the Trunk class in it's own file)
    // public static void showTrunks(Trunk p)
    // {
    //     if (p == null) {
    //         return;
    //     }
 
    //     showTrunks(p.prev);
    //     System.out.print(p.str);
    // }
   };