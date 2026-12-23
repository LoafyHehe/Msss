// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.s5;

public final class b2 extends n8 {

    public final void l() {
        return;
    }

    public final boolean m() {
        this.j();
        Object var2 = this.q.q.getSystemService("connectivity");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        NetworkInfo var6 = var2.getActiveNetworkInfo();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        boolean var10 = var6.isConnected();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void n(String p0, o8 p1, s5 p2, y1 p3) {
        this.i();
        this.j();
        new URI(p1.a);
        URL var4 = new URI(p1.a).toURL();
        e9 var5 = this.X.j0();
        byte[] var6 = p2.e();
        d3.m(this.q.p0);
        if (p1.b != null && p1.b != 0) {
            // jump to target [offset 4]
        }
        new a2(this, p0, var4, var6, Collections.EMPTY_MAP, p3);
        this.q.p0.u(new a2(this, p0, var4, var6, Collections.EMPTY_MAP, p3));
        return;
        d3.m(this.q.o0);
        v1 var15 = w1.m(p0);
        this.q.o0.o0.c("Failed to parse URL. Not uploading MeasurementBatch. appId", var15, p1.a);
        return;
    }
}
