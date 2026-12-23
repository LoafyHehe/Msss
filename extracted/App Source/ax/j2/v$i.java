// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.v$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;
import android.os.Bundle;

public final class v$i {

    public static final v$i d;
    private static final String e;
    private static final String f;
    private static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        new v$i$a();
        v$i var2 = new v$i$a().d();
        v$i.d = var2;
        String var4 = l0.G0(0);
        v$i.e = var4;
        String var6 = l0.G0(1);
        v$i.f = var6;
        String var8 = l0.G0(2);
        v$i.g = var8;
        return;
    }

    private v$i(v$i$a p0) {
        new Object();
        Uri var2 = v$i$a.a(p0);
        new Object().a = var2;
        String var4 = v$i$a.b(p0);
        new Object().b = var4;
        Bundle var6 = v$i$a.c(p0);
        new Object().c = var6;
        return;
    }

    public v$i(v$i$a p0, v$a p1) {
        new v$i(p0);
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof v$i) != null && (p0 instanceof v$i) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = Objects.equals(this.a, p0.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 29]
        }
        boolean var13 = Objects.equals(this.b, p0.b);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 19]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        if (p0.c != null && p0.c != 0) {
            // jump to target [offset 4]
        }
        if (0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 4]
        }
        int var4 = 0.hashCode();
        if (this.b != null && this.b != 0) {
            // jump to target [offset 4]
        }
        int var8 = 0.hashCode();
        if (this.c != null && this.c != 0) {
            // jump to target [offset 3]
        }
        return var4;
    }
}
