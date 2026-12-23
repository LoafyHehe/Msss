// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Bundle;

public class u {

    private static final String c;
    private static final String d;
    public final String a;
    public final String b;

    static {
        String var1 = l0.G0(0);
        u.c = var1;
        String var3 = l0.G0(1);
        u.d = var3;
        return;
    }

    public u(String p0, String p1) {
        new Object();
        String var2 = l0.f1(p0);
        new Object().a = var2;
        new Object().b = p1;
        return;
    }

    public static u a(Bundle p0) {
        String var1 = p0.getString(u.c);
        String var2 = p0.getString(u.d);
        Object var3 = a.e(var2);
        new u(var1, var3);
        return new u(var1, var3);
    }

    public Bundle b() {
        new Bundle();
        if (this.a == null || this.a == 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString(u.c, this.a);
        new Bundle().putString(u.d, this.b);
        return new Bundle();
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 36]
        }
        Class var8 = this.getClass();
        Class var9 = p0.getClass();
        if (var8 == var9) {
            // jump to target [offset 3]
        }
        boolean var13 = Objects.equals(this.a, p0.a);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 13]
        }
        boolean var17 = Objects.equals(this.b, p0.b);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.b.hashCode();
        if (this.a == null || this.a == 0) {
            // jump to target [offset 7]
        }
        int var5 = this.a.hashCode();
        return var1;
    }
}
