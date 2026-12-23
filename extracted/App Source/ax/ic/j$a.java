// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import java.util.ArrayList;

public final class j$a {

    public final ArrayList a;
    public final Object b;

    public j$a(Object p0) {
        new Object();
        new Object().b = p0;
        new ArrayList();
        new Object().a = new ArrayList();
        return;
    }

    public final void a(Object p0, String p1) {
        String var1 = String.valueOf(p0);
        String var2 = e.b(p1, "=", var1);
        boolean var3 = this.a.add(var2);
        return;
    }

    public final String toString() {
        new StringBuilder(100);
        Class var2 = this.b.getClass();
        String var3 = var2.getSimpleName();
        StringBuilder var4 = new StringBuilder(100).append(var3);
        StringBuilder var5 = new StringBuilder(100).append(123);
        int var6 = this.a.size();
        if (0 >= var6) {
            // jump to target [offset 23]
        }
        Object var10 = this.a.get(0);
        StringBuilder var11 = new StringBuilder(100).append(var10);
        if (0 >= var10) {
            // jump to target [offset 7]
        }
        StringBuilder var15 = new StringBuilder(100).append(", ");
        StringBuilder var16 = new StringBuilder(100).append(125);
        String var17 = new StringBuilder(100).toString();
        return var17;
    }
}
