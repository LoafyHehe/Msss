// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.x0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class x0 {

    protected final String a;
    protected final String b;

    public x0(String p0, String p1) {
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
            if (var1) {
                this.a = p0;
                if (p1 != null) {
                    boolean var2 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p1);
                    if (var2) {
                        this.b = p1;
                        return;
                    }
                    g.l("String 'toPath' does not match pattern");
                    throw 0;
                }
                g.l("Required value for 'toPath' is null");
                throw 0;
            }
            g.l("String 'fromPath' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'fromPath' is null");
        throw 0;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }
}
