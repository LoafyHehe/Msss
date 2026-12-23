// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.MediaControllerCompat;
import ax.m6.c;
import ax.n.e;
import ax.y6.j;

public class f {

    public static boolean a(e p0) {
        boolean var1 = MusicService.H();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        boolean var5 = f.d(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static void b(MediaControllerCompat p0) {
        MediaControllerCompat$e var1 = p0.j();
        var1.f("com.example.android.uamp.CLEAR_PLAYLIST", 0);
        return;
    }

    public static boolean c(MediaControllerCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        PlaybackStateCompat var4 = 0.e();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 23]
        }
        int var8 = var4.l();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 17]
        }
        int var12 = var4.l();
        if (var12 == 1) {
            // jump to target [offset 10]
        }
        int var16 = var4.l();
        if (var16 == 7) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private static boolean d(e p0) {
        c var1 = c.h(p0);
        String var2 = var1.f();
        boolean var3 = "temporary_playlist".equals(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MediaControllerCompat var8 = MediaControllerCompat.c(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 4]
        }
        PlaybackStateCompat var12 = 0.e();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 10]
        }
        int var16 = var12.l();
        if (var16 != 1) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static void e(MediaControllerCompat p0, Uri p1, Bundle p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        MediaControllerCompat$e var5 = p0.j();
        boolean var6 = p2.getBoolean("PLAY_PREPARE", 0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        var5.d(p1, p2);
        return;
        var5.c(p1, p2);
        return;
    }

    private static void f(c p0, long p1) {
        d var1 = d.b(p0);
        boolean var2 = var1.j();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        boolean var6 = var1.k(p1, r4);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return;
        String var11 = var1.d();
        int var12 = var1.f();
        q1.r1(p0, var11, -1, var12, 1);
        return;
    }

    public static void g(e p0) {
        q1.g0();
        c var2 = c.h(p0);
        var2.d();
        MediaControllerCompat var4 = MediaControllerCompat.c(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        f.b(var4);
        if ((p0 instanceof c) == null || (p0 instanceof c) == 0) {
            // jump to target [offset 7]
        }
        p0.A0(0);
        return;
    }

    public static void h(j p0, long p1) {
        c var1 = p0.z3();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        i var5 = p0.D3();
        if (var5 != i.I0) {
            // jump to target [offset 4]
        }
        c var9 = c.h(var1);
        boolean var10 = var9.j();
        if (0 != null && 0 != 0) {
            // jump to target [offset 15]
        }
        if (var10 != null && var10 != 0) {
            // jump to target [offset 19]
        }
        d var17 = d.b(var1);
        boolean var18 = var17.u();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        boolean var22 = f.a(var1);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        return;
        f.f(var1, p1, r4);
        return;
    }

    public static int i(MediaControllerCompat p0) {
        int var1 = p0.g();
        if (var1 == 1) {
            // jump to target [offset 12]
        }
        if (var1 == 2) {
            // jump to target [offset 6]
        }
        if (var1 == 3) {
            // jump to target [offset 7]
        }
        MediaControllerCompat$e var11 = p0.j();
        var11.h(0);
        return 0;
    }

    public static int j(MediaControllerCompat p0) {
        int var1 = p0.i();
        if (var1 != 1) {
            // jump to target [offset 3]
        }
        MediaControllerCompat$e var5 = p0.j();
        var5.i(0);
        return 0;
    }
}
