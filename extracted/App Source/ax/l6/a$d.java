// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.a$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.os.Bundle;

public class a$d {

    String a;
    boolean b;
    Bundle c;
    final a d;

    public a$d(a p0, String p1, boolean p2) {
        this.d = p0;
        new Object();
        new Object().a = p1;
        new Bundle();
        new Object().c = new Bundle();
        new Object().b = p2;
        return;
    }

    public a$d a(String p0, long p1) {
        this.c.putLong(p0, p1, r4);
        return this;
    }

    public a$d b(String p0, String p1) {
        this.c.putString(p0, p1);
        return this;
    }

    public void c() {
        boolean var1 = c.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        Context var5 = a.a(this.d);
        boolean var6 = j.n(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        a var13 = a.b(this.d);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return;
        a var18 = a.b(this.d);
        var18.c(this.a, this.c);
        return;
        Logger var21 = a.c();
        var21.severe("ERROR SEND APP EVENT");
        return;
    }
}
