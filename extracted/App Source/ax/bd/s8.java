// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.Map;

public final class s8 implements y1 {

    public final d9 X;
    public final b9 Y;
    public final String q;

    public s8(b9 p0, String p1, d9 p2) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p0;
        return;
    }

    public final void b(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        z2 var1 = this.Y.c();
        var1.i();
        this.Y.l0();
        if (p3 != null && p3 != 0) {
            // jump to target [offset 8]
        }
        if (p1 == 200) {
            // jump to target [offset 8]
        }
        if (p1 != 204) {
            // jump to target [offset 63]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 59]
        }
        b9.T(this.Y.Y);
        Long var17 = Long.valueOf(this.X.a, r1);
        this.Y.Y.p(var17);
        w1 var19 = this.Y.b();
        Integer var20 = Integer.valueOf(204);
        var19.w0.c("Successfully uploaded batch from upload queue. appId, status", this.q, var20);
        b9.T(this.Y.X);
        boolean var23 = this.Y.X.m();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 17]
        }
        b9.T(this.Y.Y);
        boolean var28 = this.Y.Y.o(this.q);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 6]
        }
        this.Y.t(this.q);
        this.Y.L();
        new String("Successfully uploaded batch from upload queue. appId, status", StandardCharsets.UTF_8);
        int var35 = new String("Successfully uploaded batch from upload queue. appId, status", StandardCharsets.UTF_8).length();
        int var36 = Math.min(32, var35);
        String var37 = new String("Successfully uploaded batch from upload queue. appId, status", StandardCharsets.UTF_8).substring(0, var36);
        w1 var38 = this.Y.b();
        Integer var39 = Integer.valueOf(var28);
        if (var19.w0 != null && var19.w0 != 0) {
            // jump to target [offset 3]
        }
        var38.t0.d("Network upload failed. Will retry later. appId, status, error", this.q, var39, var37);
        b9.T(this.Y.Y);
        Long var45 = Long.valueOf(this.X.a, r1);
        this.Y.Y.u(var45);
        this.Y.L();
        this.Y.D0 = 0;
        this.Y.M();
        return;
        this.Y.D0 = 0;
        this.Y.M();
        throw this.Y.Y;
    }
}
