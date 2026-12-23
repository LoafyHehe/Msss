// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.support.v4.media.session.MediaControllerCompat;

public class c {

    private static c e;
    private final d a;
    private String b;
    private String c;
    private BroadcastReceiver d;

    private c(Context p0) {
        new Object();
        new c$a(new Object());
        new Object().d = new c$a(new Object());
        d var4 = d.b(p0);
        new Object().a = var4;
        new IntentFilter();
        new IntentFilter().addAction("local.intent.action.LOCAL_PLAYLIST_SAVE");
        new IntentFilter().addAction("local.intent.action.LOCAL_PLAYLIST_CLEAR");
        new IntentFilter().addAction("local.intent.action.LOCAL_PLAYLIST_PLAYBACK_EVENT");
        a var10 = a.b(p0);
        var10.c(new IntentFilter(), new Object().d);
        String var12 = var4.d();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 14]
        }
        String var16 = var4.d();
        new Object().b = var16;
        String var18 = var4.e();
        new Object().c = var18;
        return;
    }

    public static String a(c p0) {
        return p0.b;
    }

    public static String b(c p0) {
        return p0.c;
    }

    public static d c(c p0) {
        return p0.a;
    }

    public static c h(Context p0) {
        if (c.e != null && c.e != 0) {
            // jump to target [offset 9]
        }
        new c(p0);
        c.e = new c(p0);
        return new c(p0);
    }

    public void d() {
        this.e();
        this.n(0, 0);
        return;
    }

    public void e() {
        boolean var1 = this.j();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.a.q(this.b);
        return;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.c;
    }

    public boolean i(String p0) {
        boolean var1 = Objects.equals(p0, this.b);
        return var1;
    }

    public boolean j() {
        boolean var1 = "temporary_playlist".equals(this.b);
        return var1;
    }

    public void k(String p0, String p1) {
        boolean var1 = p0.equals(this.b);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.n(p1, p1);
        this.a.n(p0, p1);
        return;
    }

    public void l(MediaControllerCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var4 = p0.d();
        PlaybackStateCompat var5 = p0.e();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 122]
        }
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 114]
        }
        String var15 = var4.j("__PLAYLIST_ID__");
        boolean var16 = this.b.equals(var15);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        MediaDescriptionCompat var20 = var4.e();
        String var21 = var20.f();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 91]
        }
        boolean var25 = k.j(var21);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 3]
        }
        int var29 = var5.l();
        if (var29 == 3) {
            // jump to target [offset 17]
        }
        int var33 = var5.l();
        if (var33 == 2) {
            // jump to target [offset 10]
        }
        int var37 = var5.l();
        if (var37 == 6) {
            // jump to target [offset 3]
        }
        long var41 = var5.k();
        int var42 = var5.l();
        if (var42 != 3) {
            // jump to target [offset 20]
        }
        long var46 = SystemClock.elapsedRealtime();
        long var47 = var5.f();
        float var48 = var5.i();
        long var49 = var4.f("android.media.metadata.DURATION");
        if ("android.media.metadata.DURATION" <= 0) {
            // jump to target [offset 7]
        }
        if ("android.media.metadata.DURATION" < 0) {
            // jump to target [offset 3]
        }
        long var56 = Math.max(0L, r7, 0L, r5);
        long var57 = Math.min(2147483647L, 3, var56, r5);
        this.m(var21, "android.media.metadata.DURATION");
        return;
    }

    public void m(String p0, int p1) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        return;
        this.a.r(this.b, this.c, p0, p1);
        return;
    }

    public void n(String p0, String p1) {
        this.b = p0;
        this.c = p1;
        return;
    }
}
