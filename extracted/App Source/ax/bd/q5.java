// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public final class q5 implements b6 {

    public final z5 a;
    public final AtomicReference b;
    public final h8 c;

    public q5(z5 p0, AtomicReference p1, h8 p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void b(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        this.a.i();
        if (p1 != 200) {
            if (p1 != 204) {
                if (p1 != 304) { break; }
            }
        }
        if (p2 == null) {
            d3.m(this.a.q.o0);
            Long var1 = Long.valueOf(this.c.q, r1);
            this.a.q.o0.w0.b(var1, "[sgtm] Upload succeeded for row_id");
        } else {
            d3.m(this.a.q.o0);
            Long var2 = Long.valueOf(this.c.q, r1);
            Integer var3 = Integer.valueOf(p1);
            this.a.q.o0.r0.d("[sgtm] Upload failed for row_id. response, exception", var2, var3, p2);
            Object var4 = a1.u.a(null);
            String[] var5 = var4.split(",");
            List var6 = Arrays.asList(var5);
            String var7 = String.valueOf(p1);
            boolean var8 = var6.contains(var7);
            if (var8) {
            } else {
            }
        }
        k7 var9 = this.a.q.o();
        f var10 = new f(this.c.q, "[sgtm] Upload failed for row_id. response, exception", h6.Z.q, this.c.o0, r5);
        var9.i();
        var9.j();
        l9 var11 = var9.y(true);
        u3 var12 = new u3(var9, var11, var10, 1);
        var9.w(var12);
        d3.m(this.a.q.o0);
        Long var13 = Long.valueOf(this.c.q, "[sgtm] Upload failed for row_id. response, exception");
        this.a.q.o0.w0.c("[sgtm] Updated status for row_id", var13, h6.Z);
        this.b.set(h6.Z);
        this.b.notifyAll();
        return;
        throw var14;
    }
}
