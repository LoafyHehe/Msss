// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import android.content.Context;
import android.media.AudioManager;
import ax.m2.i;

public final class d {

    private static AudioManager a;
    private static Context b;

    private d() {
        new Object();
        return;
    }

    public static void a(Context p0, i p1) {
        d.h(p0, p1);
        return;
    }

    public static int b(AudioManager p0, b p1) {
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 11]
        }
        AudioFocusRequest var4 = p1.c();
        int var5 = p0.abandonAudioFocusRequest(var4);
        return var5;
        AudioManager$OnAudioFocusChangeListener var7 = var4.f();
        int var8 = var5.abandonAudioFocus(var7);
        return var8;
    }

    public static AudioManager c(Context p0) {
        Context var1 = p0.getApplicationContext();
        if (d.b == var1) {
            // jump to target [offset 8]
        }
        d.a = 0;
        if (d.a == null || d.a == 0) {
            // jump to target [offset 4]
        }
        return d.a;
        Looper var10 = Looper.myLooper();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 40]
        }
        Looper var14 = Looper.getMainLooper();
        if (var10 != var14) {
            // jump to target [offset 3]
        }
        new i();
        Executor var19 = b.a();
        new i(var1, new i(), 6);
        var19.execute(new i(var1, new i(), 6));
        new i().b();
        Object var23 = a.e(d.a);
        return var23;
        Object var25 = var23.getSystemService("audio");
        d.a = var25;
        Object var27 = a.e(var25);
        return var27;
        throw var27;
    }

    public static int d(AudioManager p0, int p1) {
        int var1 = p0.getStreamMaxVolume(p1);
        return var1;
    }

    public static int e(AudioManager p0, int p1) {
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 7]
        }
        int var4 = p0.getStreamMinVolume(p1);
        return var4;
        return 0;
    }

    public static int f(AudioManager p0, int p1) {
        int var1 = p0.getStreamVolume(p1);
        return var1;
        new StringBuilder("Could not retrieve stream volume for stream type ");
        StringBuilder var4 = new StringBuilder("Could not retrieve stream volume for stream type ").append(p1);
        String var5 = new StringBuilder("Could not retrieve stream volume for stream type ").toString();
        s.i("AudioManagerCompat", var5, r0);
        int var7 = var1.getStreamMaxVolume(p1);
        return var7;
    }

    public static boolean g(AudioManager p0, int p1) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 7]
        }
        boolean var4 = p0.isStreamMute(p1);
        return var4;
        int var6 = d.f(var4, p1);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static void h(Context p0, i p1) {
        Object var1 = p0.getSystemService("audio");
        d.a = var1;
        boolean var3 = p1.f();
        return;
    }

    public static int i(AudioManager p0, b p1) {
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 11]
        }
        AudioFocusRequest var4 = p1.c();
        int var5 = p0.requestAudioFocus(var4);
        return var5;
        AudioManager$OnAudioFocusChangeListener var7 = var4.f();
        c var8 = var4.b();
        int var9 = var8.b();
        int var10 = var4.e();
        int var11 = var5.requestAudioFocus(var7, var9, var10);
        return var11;
    }
}
