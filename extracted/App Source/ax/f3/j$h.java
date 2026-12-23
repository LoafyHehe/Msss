// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.content.Context;
import android.media.Spatializer;
import android.os.Handler;
import ax.j2.c;
import ax.j2.s;

class j$h {

    private final Spatializer a;
    private final boolean b;
    private final Handler c;
    private final Spatializer$OnSpatializerStateChangedListener d;

    public j$h(Context p0, j p1, Boolean p2) {
        new Object();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        AudioManager var5 = d.c(0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 60]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 9]
        }
        boolean var12 = p2.booleanValue();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        Spatializer var16 = var5.getSpatializer();
        new Object().a = var16;
        int var18 = var16.getImmersiveAudioLevel();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        new Object().b = 1;
        new j$h$a(new Object(), p1);
        new Object().d = new j$h$a(new Object(), p1);
        Looper var25 = Looper.myLooper();
        Object var26 = a.i(var25);
        new Handler(var26);
        new Object().c = new Handler(var26);
        new o(new Handler(var26), 1);
        var16.addOnSpatializerStateChangedListener(new o(new Handler(var26), 1), new j$h$a(new Object(), p1));
        return;
        new Object().a = 1;
        new Object().b = new o(new Handler(var26), 1);
        new Object().c = 1;
        new Object().d = 1;
        return;
    }

    public boolean a(c p0, s p1) {
        boolean var1 = Objects.equals(p1.o, "audio/eac3-joc");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        if (p1.G != 16) {
            // jump to target [offset 45]
        }
        boolean var8 = Objects.equals(p1.o, "audio/iamf");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 8]
        }
        if (p1.G != -1) {
            // jump to target [offset 28]
        }
        boolean var15 = Objects.equals(p1.o, "audio/ac4");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        if (p1.G == 18) {
            // jump to target [offset 6]
        }
        if (p1.G != 21) {
            // jump to target [offset 5]
        }
        int var25 = l0.M(p1.G);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        new AudioFormat$Builder();
        AudioFormat$Builder var31 = new AudioFormat$Builder().setEncoding(2);
        AudioFormat$Builder var32 = var31.setChannelMask(var25);
        if (p1.H == -1) {
            // jump to target [offset 5]
        }
        AudioFormat$Builder var36 = var32.setSampleRate(p1.H);
        Object var37 = a.e(this.a);
        Spatializer var38 = y5.j(var37);
        c$d var39 = 0.a();
        AudioFormat var40 = var32.build();
        boolean var41 = var38.canBeSpatialized(var39.a, var40);
        return var41;
    }

    public boolean b() {
        Object var1 = a.e(this.a);
        Spatializer var2 = y5.j(var1);
        boolean var3 = var2.isAvailable();
        return var3;
    }

    public boolean c() {
        Object var1 = a.e(this.a);
        Spatializer var2 = y5.j(var1);
        boolean var3 = var2.isEnabled();
        return var3;
    }

    public boolean d() {
        return this.b;
    }

    public void e() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 20]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 16]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 3]
        }
        this.a.removeOnSpatializerStateChangedListener(this.d);
        this.c.removeCallbacksAndMessages(0);
        return;
    }
}
