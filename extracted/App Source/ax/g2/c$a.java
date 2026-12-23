// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Bundle;

public final class c$a extends c$l {

    public final c$f e;
    public final String f;
    public final Bundle g;
    public final Bundle h;
    public final c i;

    public c$a(c p0, String p1, c$f p2, String p3, Bundle p4, Bundle p5) {
        this.i = p0;
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = p5;
        new c$l(p1);
        return;
    }

    public final void c(Object p0) {
        IBinder var1 = this.e.d.a.getBinder();
        Object var2 = this.i.n0.get(var1);
        if (var2 == this.e) {
            // jump to target [offset 32]
        }
        if (c.r0 == null || c.r0 == 0) {
            // jump to target [offset 27]
        }
        new StringBuilder("Not sending onLoadChildren result for connection that has been disconnected. pkg=");
        StringBuilder var10 = new StringBuilder("Not sending onLoadChildren result for connection that has been disconnected. pkg=").append(this.e.a);
        StringBuilder var11 = new StringBuilder("Not sending onLoadChildren result for connection that has been disconnected. pkg=").append(" id=");
        StringBuilder var12 = new StringBuilder("Not sending onLoadChildren result for connection that has been disconnected. pkg=").append(this.f);
        String var13 = new StringBuilder("Not sending onLoadChildren result for connection that has been disconnected. pkg=").toString();
        int var14 = Log.d("MBServiceCompat", var13);
        return;
        if (this.d == null || this.d == 0) {
            // jump to target [offset 6]
        }
        List var19 = " id=".g(var13, this.g);
        this.e.d.a(this.f, var19, this.g, this.h);
        return;
        new StringBuilder("Calling onLoadChildren() failed for id=");
        StringBuilder var23 = new StringBuilder("Calling onLoadChildren() failed for id=").append(this.f);
        StringBuilder var24 = new StringBuilder("Calling onLoadChildren() failed for id=").append(" package=");
        StringBuilder var25 = new StringBuilder("Calling onLoadChildren() failed for id=").append(this.e.a);
        String var26 = new StringBuilder("Calling onLoadChildren() failed for id=").toString();
        int var27 = Log.w("MBServiceCompat", var26);
        return;
    }
}
