// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.os.Bundle;

public class a$b {

    String a;
    String b;
    Bundle c;
    Long d;
    boolean e;
    final a f;

    public a$b(a p0, String p1, String p2) {
        this.f = p0;
        new Object();
        new Bundle();
        new Object().c = new Bundle();
        new Object().a = p1;
        new Object().b = p2;
        new Object().e = 0;
        return;
    }

    public a$b(a p0, String p1, String p2, boolean p3) {
        new a$b(p0, p1, p2);
        new a$b(p0, p1, p2).e = p3;
        return;
    }

    private String a() {
        new StringBuffer();
        Set var2 = this.c.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 40]
        }
        Object var8 = var3.next();
        if (0 <= 0) {
            // jump to target [offset 7]
        }
        StringBuffer var12 = new StringBuffer().append("|");
        StringBuffer var13 = new StringBuffer().append(var8);
        StringBuffer var14 = new StringBuffer().append(":");
        Object var15 = this.c.get(var8);
        String var16 = String.valueOf(var15);
        StringBuffer var17 = new StringBuffer().append(var16);
        String var18 = new StringBuffer().toString();
        return var18;
    }

    public a$b b(String p0, long p1) {
        this.c.putLong(p0, p1, r4);
        return this;
    }

    public a$b c(String p0, String p1) {
        this.c.putString(p0, p1);
        return this;
    }

    public a$b d(long p0) {
        Long var1 = Long.valueOf(p0, r2);
        this.d = var1;
        return this;
    }

    public void e() {
        boolean var1 = c.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        Context var5 = a.a(this.f);
        boolean var6 = j.n(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 3]
        }
        return;
        String var14 = this.a();
        a.d(this.f, this.a, this.b, var14, this.d);
        return;
        Logger var17 = a.c();
        var17.severe("ERROR SEND APP EVENT");
        return;
    }
}
