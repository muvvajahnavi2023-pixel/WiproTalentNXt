import test.foundation;

/*
 * This class is in the default package (a DIFFERENT package from "test").
 * We import the foundation class and try to access all 4 variables to see
 * which are accessible from outside the package.
 */
public class AccessTest {
    public static void main(String[] args) {
        foundation f = new foundation();

        // var1 -> private   -> NOT accessible here (compile error if uncommented)
        // System.out.println(f.var1);

        // var2 -> default   -> NOT accessible here, different package (compile error if uncommented)
        // System.out.println(f.var2);

        // var3 -> protected -> NOT accessible here, different package and NOT a subclass
        //                      (compile error if uncommented)
        // System.out.println(f.var3);

        // var4 -> public    -> accessible from anywhere
        System.out.println("var4 (public): " + f.var4);

        System.out.println();
        System.out.println("Accessibility summary from a different package (non-subclass):");
        System.out.println("var1 (private)   -> NOT accessible");
        System.out.println("var2 (default)   -> NOT accessible (different package)");
        System.out.println("var3 (protected) -> NOT accessible (different package, no inheritance)");
        System.out.println("var4 (public)    -> accessible");
    }
}
