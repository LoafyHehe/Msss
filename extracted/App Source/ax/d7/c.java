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
        super();
        c$a var1 = new c$a(this);
        this.d = var1;
        d var2 = d.b(p0);
        this.a = var2;
        IntentFilter var3 = new IntentFilter();
        var3.addAction("local.intent.action.LOCAL_PLAYLIST_SAVE");
        var3.addAction("local.intent.action.LOCAL_PLAYLIST_CLEAR");
        var3.addAction("local.intent.action.LOCAL_PLAYLIST_PLAYBACK_EVENT");
        a var4 = a.b(p0);
        var4.c(var3, this.d);
        String var5 = var2.d();
        if (var5 != null) {
            String var6 = var2.d();
            this.b = var6;
            String var7 = var2.e();
            this.c = var7;
        }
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
        if (c.e == null) {
            c var1 = new c(p0);
            c.e = var1;
        }
        return var1;
    }

    public void d() {
        this.e();
        this.n(null, null);
        return;
    }

    public void e() {
        boolean var1 = this.j();
        if (var1) {
            return;
        }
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
        if (var1) {
            this.n(p1, p1);
        }
        this.a.n(p0, p1);
        return;
    }

    public void l(MediaControllerCompat p0) {
        if (p0 == null) {
        } else {
            MediaMetadataCompat var1 = p0.d();
            PlaybackStateCompat var2 = p0.e();
            if (var1 != null) {
                if (var2 == null) {
                } else {
                    if (this.b != null) {
                        String var3 = var1.j("__PLAYLIST_ID__");
                        boolean var4 = this.b.equals(var3);
                        if (!var4) {
                        } else {
                            MediaDescriptionCompat var5 = var1.e();
                            String var6 = var5.f();
                            if (var6 != null) {
                                boolean var7 = k.j(var6);
                                if (var7) { break; }
                                int var8 = var2.l();
                                if (var8 == 3) { break; }
                                int var9 = var2.l();
                                if (var9 == 2) { break; }
                                int var10 = var2.l();
                                if (var10 == 6) { break; }
                                long var11 = var2.k();
                                int var12 = var2.l();
                                if (var12 != 3) { break; }
                                long var13 = SystemClock.elapsedRealtime();
                                long var14 = var2.f();
                                float var15 = var2.i();
                                long var16 = var1.f("android.media.metadata.DURATION");
                                if ("android.media.metadata.DURATION" <= 0) { break; }
                                if ("android.media.metadata.DURATION" < 0) { break; }
                                long var17 = Math.max(0L, r7, 0L, r5);
                                long var18 = Math.min(2147483647L, 3, var17, r5);
                                this.m(var6, "android.media.metadata.DURATION");
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public void m(String p0, int p1) {
        if (this.b == null) {
            return;
        }
        this.a.r(this.b, this.c, p0, p1);
        return;
    }

    public void n(String p0, String p1) {
        this.b = p0;
        this.c = p1;
        return;
    }
}
