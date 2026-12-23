// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import ax.fc.c;
import java.util.HashMap;
import java.util.concurrent.Executor;

public final class z0 implements ServiceConnection, c1 {

    public byte X;
    public boolean Y;
    public IBinder Z;
    public final y0 n0;
    public ComponentName o0;
    public final b1 p0;
    public final HashMap q;

    public z0(b1 p0, y0 p1) {
        new Object();
        new Object().p0 = p0;
        new Object().n0 = p1;
        new HashMap();
        new Object().q = new HashMap();
        new Object().X = 2;
        return;
    }

    public static c a(z0 p0, String p1, Executor p2) {
        Intent var1 = p0.n0.a(p0.p0.e);
        p0.X = 3;
        StrictMode$VmPolicy var3 = StrictMode.getVmPolicy();
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 18]
        }
        new StrictMode$VmPolicy$Builder(var3);
        StrictMode$VmPolicy$Builder var8 = i.a(new StrictMode$VmPolicy$Builder(var3));
        StrictMode$VmPolicy var9 = var8.build();
        StrictMode.setVmPolicy(var9);
        boolean var11 = p0.p0.g.c(p0.p0.e, p1, var1, p0, 4225, p2);
        p0.Y = var11;
        if (var11 == null || var11 == 0) {
            // jump to target [offset 34]
        }
        Message var16 = p0.p0.f.obtainMessage(1, p0.n0);
        boolean var17 = p0.p0.f.sendMessageDelayed(var16, p0.p0.g, p0.p0.e);
        StrictMode.setVmPolicy(var3);
        return c.n0;
        p0.X = 2;
        p0.p0.g.b(p0.p0.e, p0);
        new c(16);
        StrictMode.setVmPolicy(var3);
        StrictMode.setVmPolicy(var3);
        throw new c(16);
        return p0.p0.q;
    }

    public final void onBindingDied(ComponentName p0) {
        this.onServiceDisconnected(p0);
        return;
    }

    public final void onServiceConnected(ComponentName p0, IBinder p1) {
        this.p0.f.removeMessages(1, this.n0);
        this.Z = p1;
        this.o0 = p0;
        Collection var4 = this.q.values();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 14]
        }
        Object var10 = var5.next();
        var10.onServiceConnected(p0, p1);
        this.X = 1;
        return;
        throw p0;
    }

    public final void onServiceDisconnected(ComponentName p0) {
        this.p0.f.removeMessages(1, this.n0);
        this.Z = 0;
        this.o0 = p0;
        Collection var4 = this.q.values();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 14]
        }
        Object var10 = var5.next();
        var10.onServiceDisconnected(p0);
        this.X = 2;
        return;
        throw 2;
    }
}
