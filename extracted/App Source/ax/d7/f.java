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
        if (var1) {
            boolean var2 = f.d(p0);
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public static void b(MediaControllerCompat p0) {
        MediaControllerCompat$e var1 = p0.j();
        var1.f("com.example.android.uamp.CLEAR_PLAYLIST", null);
        return;
    }

    public static boolean c(MediaControllerCompat p0) {
        if (p0 == null) {
        } else {
            PlaybackStateCompat var1 = p0.e();
        }
        if (var1 != null) {
            int var2 = var1.l();
            if (var2 != 0) {
                int var3 = var1.l();
                if (var3 != 1) {
                    int var4 = var1.l();
                    if (var4 != 7) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean d(e p0) {
        c var1 = c.h(p0);
        String var2 = var1.f();
        boolean var3 = "temporary_playlist".equals(var2);
        if (!var3) {
            return false;
        }
        MediaControllerCompat var4 = MediaControllerCompat.c(p0);
        if (var4 == null) {
        } else {
            PlaybackStateCompat var5 = var4.e();
        }
        if (var5 != null) {
            int var6 = var5.l();
            if (var6 == 1) {
                return true;
            }
        }
        return false;
    }

    public static void e(MediaControllerCompat p0, Uri p1, Bundle p2) {
        if (p0 == null) {
            return;
        }
        MediaControllerCompat$e var1 = p0.j();
        boolean var2 = p2.getBoolean("PLAY_PREPARE", false);
        if (var2) {
            var1.d(p1, p2);
            return;
        }
        var1.c(p1, p2);
        return;
    }

    private static void f(c p0, long p1) {
        d var1 = d.b(p0);
        boolean var2 = var1.j();
        if (!var2) {
        } else {
            boolean var3 = var1.k(p1, r4);
            if (!var3) { break; }
        }
        return;
        String var4 = var1.d();
        int var5 = var1.f();
        q1.r1(p0, var4, -1, var5, true);
        return;
    }

    public static void g(e p0) {
        q1.g0();
        c var1 = c.h(p0);
        var1.d();
        MediaControllerCompat var2 = MediaControllerCompat.c(p0);
        if (var2 != null) {
            f.b(var2);
        } else {
        }
        if ((p0 instanceof c)) {
            p0.A0(false);
        }
        return;
    }

    public static void h(j p0, long p1) {
        c var1 = p0.z3();
        if (var1 == null) {
        } else {
            i var2 = p0.D3();
            if (var2 == i.I0) {
            } else {
            }
            c var3 = c.h(var1);
            boolean var4 = var3.j();
            if (0 == 0) {
                if (var4) { break; }
                d var5 = d.b(var1);
                boolean var6 = var5.u();
                if (var6) {
                } else {
                    boolean var7 = f.a(var1);
                    if (var7) { break; }
                }
            }
        }
        return;
        f.f(var1, p1, r4);
        return;
    }

    public static int i(MediaControllerCompat p0) {
        int var1 = p0.g();
        if (var1 != 1) {
            if (var1 != 2) {
                if (var1 == 3) { break; }
            } else {
            }
        }
        MediaControllerCompat$e var2 = p0.j();
        var2.h(0);
        return 0;
    }

    public static int j(MediaControllerCompat p0) {
        int var1 = p0.i();
        if (var1 == 1) {
        }
        MediaControllerCompat$e var2 = p0.j();
        var2.i(0);
        return 0;
    }
}
