// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class b1 {

    protected final boolean a;

    public b1() {
        new b1(0);
        return;
    }

    public b1(boolean p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public String a() {
        String var1 = b1$a.b.j(this, 1);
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
            // jump to target [offset 11]
        }
        if (this.a != p0.a) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.a);
        array[idx] = var1;
        int var3 = Arrays.hashCode(new Object[1]);
        return var3;
    }

    public String toString() {
        String var1 = b1$a.b.j(this, 0);
        return var1;
    }
}
