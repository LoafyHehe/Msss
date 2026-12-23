// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.x0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class x0 {

    protected final String a;
    protected final String b;

    public x0(String p0, String p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 41]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 27]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 17]
        }
        boolean var13 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        new Object().b = p1;
        return;
        g.l("String 'toPath' does not match pattern");
        throw 0;
        g.l("Required value for 'toPath' is null");
        throw 0;
        g.l("String 'fromPath' does not match pattern");
        throw 0;
        g.l("Required value for 'fromPath' is null");
        throw 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }
}
