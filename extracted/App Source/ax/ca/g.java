// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class g {

    protected final String a;
    protected final String b;

    public g(String p0) {
        new g(p0, 0);
        return;
    }

    public g(String p0, String p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 52]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 38]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 31]
        }
        int var13 = p1.length();
        if (var13 < 9) {
            // jump to target [offset 17]
        }
        boolean var17 = Pattern.matches("[0-9a-f]+", p1);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        g.l("String 'parentRev' does not match pattern");
        throw 0;
        g.l("String 'parentRev' is shorter than 9");
        throw 0;
        new Object().b = p1;
        return;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public String a() {
        String var1 = g$a.b.j(this, 1);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = p0.getClass();
        Class var10 = this.getClass();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 33]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 17]
        }
        if (this.b == p0.b) {
            // jump to target [offset 12]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 9]
        }
        boolean var28 = this.b.equals(p0.b);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = g$a.b.j(this, 0);
        return var1;
    }
}
