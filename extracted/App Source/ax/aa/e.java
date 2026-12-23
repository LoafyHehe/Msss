// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import java.util.List;

public class e {

    protected final String a;
    protected final List b;

    public e(String p0, List p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 67]
        }
        int var5 = p0.length();
        if (var5 < 1) {
            // jump to target [offset 54]
        }
        boolean var9 = Pattern.matches("(/|ptid:).*", p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 40]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 30]
        }
        Iterator var17 = p1.iterator();
        boolean var18 = var17.hasNext();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 17]
        }
        Object var22 = var17.next();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'fields' is null");
        throw 0;
        new Object().b = p1;
        return;
        g.l("Required value for 'fields' is null");
        throw 0;
        g.l("String 'templateId' does not match pattern");
        throw 0;
        g.l("String 'templateId' is shorter than 1");
        throw 0;
        g.l("Required value for 'templateId' is null");
        throw 0;
    }

    public String a() {
        String var1 = e$a.b.j(this, 1);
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
            // jump to target [offset 31]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 15]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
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
        String var1 = e$a.b.j(this, 0);
        return var1;
    }
}
