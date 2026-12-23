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
        Object var1 = this.q.q.getSystemService("connectivity");
        if (var1 != null) {
            NetworkInfo var2 = var1.getActiveNetworkInfo();
        }
        if (0 != 0) {
            boolean var3 = 0.isConnected();
            if (var3) {
                return true;
            }
        }
        return false;
    }

    public final void n(String p0, o8 p1, s5 p2, y1 p3) {
        this.i();
        this.j();
        URI var1 = new URI(p1.a);
        URL var2 = var1.toURL();
        e9 var3 = this.X.j0();
        byte[] var4 = p2.e();
        d3.m(this.q.p0);
        if (p1.b == null) {
        }
        a2 var5 = new a2(this, p0, var2, var4, Collections.EMPTY_MAP, p3);
        this.q.p0.u(var5);
        return;
        d3.m(this.q.o0);
        v1 var6 = w1.m(p0);
        this.q.o0.o0.c("Failed to parse URL. Not uploading MeasurementBatch. appId", var6, p1.a);
        return;
    }
}
