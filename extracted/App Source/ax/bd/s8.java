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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        return;
    }

    public final void b(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        z2 var1 = this.Y.c();
        var1.i();
        this.Y.l0();
        if (p3 == null) {
        } else {
            if (p1 != 200) {
                if (p1 != 204) { break; }
            }
            if (p2 == null) {
                b9.T(this.Y.Y);
                Long var3 = Long.valueOf(this.X.a, r1);
                this.Y.Y.p(var3);
                w1 var4 = this.Y.b();
                Integer var5 = Integer.valueOf(204);
                var4.w0.c("Successfully uploaded batch from upload queue. appId, status", this.q, var5);
                b9.T(this.Y.X);
                boolean var6 = this.Y.X.m();
                if (var6) {
                    b9.T(this.Y.Y);
                    boolean var7 = this.Y.Y.o(this.q);
                    if (var7) {
                        this.Y.t(this.q);
                    } else {
                        this.Y.L();
                        String var8 = new String(p3, StandardCharsets.UTF_8);
                        int var9 = var8.length();
                        int var10 = Math.min(32, var9);
                        String var11 = var8.substring(0, var10);
                        w1 var12 = this.Y.b();
                        Integer var13 = Integer.valueOf(p1);
                        if (p2 == null) {
                        }
                        var12.t0.d("Network upload failed. Will retry later. appId, status, error", this.q, var13, var11);
                        b9.T(this.Y.Y);
                        Long var14 = Long.valueOf(this.X.a, r1);
                        this.Y.Y.u(var14);
                        this.Y.L();
                    }
                }
            }
            this.Y.D0 = false;
            this.Y.M();
            return;
        }
        this.Y.D0 = false;
        this.Y.M();
        throw var2;
    }
}
