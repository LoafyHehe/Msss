// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

public class a {

    protected final String a;
    protected final f b;
    protected final String c;
    protected final boolean d;
    protected final String e;
    protected final boolean f;

    public a(String p0, f p1, String p2, boolean p3, boolean p4, String p5) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 57]
        }
        int var5 = p0.length();
        if (var5 < 40) {
            // jump to target [offset 43]
        }
        int var9 = p0.length();
        if (var9 > 40) {
            // jump to target [offset 31]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 21]
        }
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 11]
        }
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p5;
        new Object().f = p4;
        return;
        g.l("Required value for 'email' is null");
        throw 0;
        g.l("Required value for 'name' is null");
        throw 0;
        g.l("String 'accountId' is longer than 40");
        throw 0;
        g.l("String 'accountId' is shorter than 40");
        throw 0;
        g.l("Required value for 'accountId' is null");
        throw 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.d);
        Boolean var2 = Boolean.valueOf(this.f);
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = var1;
        array[idx] = this.e;
        array[idx] = var2;
        int var9 = Arrays.hashCode(new Object[6]);
        return var9;
    }
}
