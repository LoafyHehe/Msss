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
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public final void b(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        this.a.i();
        if (p1 == 200) {
            // jump to target [offset 12]
        }
        if (p1 == 204) {
            // jump to target [offset 8]
        }
        if (p1 != 304) {
            // jump to target [offset 31]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 27]
        }
        d3.m(this.a.q.o0);
        Long var15 = Long.valueOf(this.c.q, r1);
        this.a.q.o0.w0.b(var15, "[sgtm] Upload succeeded for row_id");
        d3.m(this.a.q.o0);
        Long var18 = Long.valueOf(this.c.q, r1);
        Integer var19 = Integer.valueOf(h6.Y);
        this.a.q.o0.r0.d("[sgtm] Upload failed for row_id. response, exception", var18, var19, var15);
        Object var21 = a1.u.a(0);
        String[] var22 = var21.split(",");
        List var23 = Arrays.asList(var22);
        String var24 = String.valueOf(h6.Y);
        boolean var25 = var23.contains(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 5]
        }
        k7 var29 = this.a.q.o();
        new f(this.c.q, "[sgtm] Upload failed for row_id. response, exception", h6.Z.q, this.c.o0, r5);
        var29.i();
        var29.j();
        l9 var33 = var29.y(1);
        new u3(var29, var33, new f(this.c.q, "[sgtm] Upload failed for row_id. response, exception", h6.Z.q, this.c.o0, r5), 1);
        var29.w(new u3(var29, var33, new f(this.c.q, "[sgtm] Upload failed for row_id. response, exception", h6.Z.q, this.c.o0, r5), 1));
        d3.m(this.a.q.o0);
        Long var37 = Long.valueOf(this.c.q, "[sgtm] Upload failed for row_id. response, exception");
        this.a.q.o0.w0.c("[sgtm] Updated status for row_id", var37, h6.Z);
        this.b.set(h6.Z);
        this.b.notifyAll();
        return;
        throw new f(this.c.q, "[sgtm] Upload failed for row_id. response, exception", h6.Z.q, this.c.o0, r5);
    }
}
