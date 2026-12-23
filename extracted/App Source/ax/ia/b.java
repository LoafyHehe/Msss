// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.t9.d;

public class b {

    private final d a;

    public b(d p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public c a() {
        k var1 = this.a.g();
        String var2 = var1.h();
        c var3 = d.j();
        c var4 = d.j();
        Object var5 = this.a.n(var2, "2/users/get_current_account", 0, 0, var3, c$a.b, var4);
        return var5;
        String var7 = var5.e();
        s var8 = var5.f();
        Object var9 = var5.d();
        new StringBuilder("Unexpected error response for \"get_current_account\":");
        StringBuilder var11 = new StringBuilder("Unexpected error response for \"get_current_account\":").append(var9);
        String var12 = new StringBuilder("Unexpected error response for \"get_current_account\":").toString();
        new f(var7, var8, var12);
        throw new f(var7, var8, var12);
    }

    public h b() {
        k var1 = this.a.g();
        String var2 = var1.h();
        c var3 = d.j();
        c var4 = d.j();
        Object var5 = this.a.n(var2, "2/users/get_space_usage", 0, 0, var3, h$a.b, var4);
        return var5;
        String var7 = var5.e();
        s var8 = var5.f();
        Object var9 = var5.d();
        new StringBuilder("Unexpected error response for \"get_space_usage\":");
        StringBuilder var11 = new StringBuilder("Unexpected error response for \"get_space_usage\":").append(var9);
        String var12 = new StringBuilder("Unexpected error response for \"get_space_usage\":").toString();
        new f(var7, var8, var12);
        throw new f(var7, var8, var12);
    }
}
