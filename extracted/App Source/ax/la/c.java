// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import ax.m0.o;
import ax.m0.s;
import com.example.android.uamp.MusicService;

public class c extends BroadcastReceiver {

    private static final String s;
    private final MusicService a;
    private MediaSessionCompat$Token b;
    private MediaControllerCompat c;
    private MediaControllerCompat$e d;
    private PlaybackStateCompat e;
    private MediaMetadataCompat f;
    private final s g;
    private PendingIntent h;
    private PendingIntent i;
    private PendingIntent j;
    private PendingIntent k;
    private PendingIntent l;
    private PendingIntent m;
    private PendingIntent n;
    private boolean o;
    private boolean p;
    private boolean q;
    private final MediaControllerCompat$a r;

    static {
        String var1 = b.f(c.class);
        c.s = var1;
        return;
    }

    public c(MusicService p0) {
        new BroadcastReceiver();
        new BroadcastReceiver().p = 0;
        new BroadcastReceiver().q = 0;
        new c$a(new BroadcastReceiver());
        new BroadcastReceiver().r = new c$a(new BroadcastReceiver());
        new BroadcastReceiver().a = p0;
        new BroadcastReceiver().v();
        new s(p0);
        new BroadcastReceiver().g = new s(p0);
        new s(p0).b.cancel(0, 412);
        return;
    }

    public static PlaybackStateCompat a(c p0, PlaybackStateCompat p1) {
        p0.e = p1;
        return p1;
    }

    public static String b() {
        return c.s;
    }

    public static Notification c(c p0, boolean p1) {
        Notification var1 = p0.j(p1);
        return var1;
    }

    public static s d(c p0) {
        return p0.g;
    }

    public static MediaMetadataCompat e(c p0) {
        return p0.f;
    }

    public static MediaMetadataCompat f(c p0, MediaMetadataCompat p1) {
        p0.f = p1;
        return p1;
    }

    public static void g(c p0) {
        p0.v();
        return;
    }

    private void h(o p0) {
        array[idx] = "updatePlayPauseAction";
        b.a(c.s, new Object[1]);
        if (this.e == null || this.e == 0) {
            // jump to target [offset 22]
        }
        int var6 = this.e.l();
        if (var6 != 3) {
            // jump to target [offset 15]
        }
        String var10 = this.a.getString(f.f);
        String var11 = this.a.getString(f.g);
        new m(e.e, var11, this.i);
        boolean var13 = p0.b.add(new m(e.e, var11, this.i));
        return;
    }

    private PendingIntent i(MediaDescriptionCompat p0, String p1) {
        new Intent("com.example.android.uamp.open_ui");
        String var2 = this.a.getPackageName();
        Intent var3 = new Intent("com.example.android.uamp.open_ui").setPackage(var2);
        Intent var4 = new Intent("com.example.android.uamp.open_ui").setFlags(536870912);
        Intent var5 = new Intent("com.example.android.uamp.open_ui").putExtra("com.example.android.uamp.EXTRA_START_FULLSCREEN", 1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        Intent var9 = new Intent("com.example.android.uamp.open_ui").putExtra("PLAYLIST_ID", p1);
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 5]
        }
        PendingIntent var13 = PendingIntent.getActivity(this.a, 100, new Intent("com.example.android.uamp.open_ui"), 268435456);
        return var13;
    }

    private Notification j(boolean p0) {
        new StringBuilder("updateNotificationMetadata. mMetadata=");
        StringBuilder var2 = new StringBuilder("updateNotificationMetadata. mMetadata=").append(this.f);
        String var3 = new StringBuilder("updateNotificationMetadata. mMetadata=").toString();
        array[idx] = var3;
        b.a(c.s, new Object[1]);
        if (this.f == null || this.f == 0) {
            // jump to target [offset 354]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 4]
        }
        this.n();
        new o(this.a, "music_player");
        long var14 = this.e.b();
        if (r10 == null || r10 == 0) {
            // jump to target [offset 24]
        }
        String var18 = this.a.getString(f.h);
        new m(e.g, var18, this.j);
        boolean var20 = new o(this.a, "music_player").b.add(new m(e.g, var18, this.j));
        if (this.e == null || this.e == 0) {
            // jump to target [offset 10]
        }
        int var24 = this.e.l();
        if (var24 != 3) {
            // jump to target [offset 4]
        }
        this.h(new o(this.a, "music_player"));
        long var29 = this.e.b();
        if (r15 == null || r15 == 0) {
            // jump to target [offset 24]
        }
        String var33 = this.a.getString(f.e);
        new m(e.f, var33, this.k);
        boolean var35 = new o(this.a, "music_player").b.add(new m(e.f, var33, this.k));
        boolean var36 = b.b();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 37]
        }
        long var40 = this.e.b();
        if (this.e == null || this.e == 0) {
            // jump to target [offset 24]
        }
        String var44 = this.a.getString(f.i);
        new m(e.h, var44, this.n);
        boolean var46 = new o(this.a, "music_player").b.add(new m(e.h, var44, this.n));
        MediaDescriptionCompat var47 = h.b(this.f);
        Uri var48 = var47.d();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 38]
        }
        Uri var52 = var47.d();
        String var53 = var52.toString();
        a var54 = a.r();
        Bitmap var55 = var54.s(var53);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 18]
        }
        Resources var59 = this.a.getResources();
        Bitmap var60 = BitmapFactory.decodeResource(var59, e.a);
        if (e.f != 1) {
            // jump to target [offset 7]
        }
        if (e.f != 2) {
            // jump to target [offset 7]
        }
        if (e.f != 3) {
            // jump to target [offset 7]
        }
        new q();
        new q().e = 0;
        new q().e = 0;
        new q().f = this.b;
        if (new o(this.a, "music_player").l == new q()) {
            // jump to target [offset 7]
        }
        new o(this.a, "music_player").l = new q();
        new q().g(new o(this.a, "music_player"));
        new o(this.a, "music_player").u.deleteIntent = this.l;
        new o(this.a, "music_player").u.icon = e.c;
        new o(this.a, "music_player").e(2, 0);
        new o(this.a, "music_player").v = 1;
        new o(this.a, "music_player").j = 0;
        new o(this.a, "music_player").e(8, 1);
        new o(this.a, "music_player").q = 1;
        new o(this.a, "music_player").k = 1;
        Bundle var87 = this.f.d();
        String var88 = var87.getString("__PLAYLIST_ID__");
        PendingIntent var89 = this.i(var47, var88);
        new o(this.a, "music_player").g = var89;
        CharSequence var91 = var47.j();
        CharSequence var92 = o.b(var91);
        new o(this.a, "music_player").e = var92;
        CharSequence var94 = var47.i();
        new o(this.a, "music_player").c(var94);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        new o(this.a, "music_player").f(0);
        new o(this.a, "music_player").s = 1;
        this.s(new o(this.a, "music_player"));
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.m(0, new o(this.a, "music_player"));
        Notification var106 = new o(this.a, "music_player").a();
        return var106;
        b var108 = c.i(this.a);
        b var109 = var108.f();
        b var110 = var109.b("MEDIA NOTIFICATION ERROR");
        b var111 = var110.l(var106);
        var111.h();
        return 0;
    }

    private Notification k() {
        String var1 = this.a.getString(f.j);
        new o(this.a, "music_player");
        new o(this.a, "music_player").u.icon = e.c;
        CharSequence var4 = o.b(var1);
        new o(this.a, "music_player").e = var4;
        CharSequence var6 = o.b("");
        new o(this.a, "music_player").f = var6;
        new o(this.a, "music_player").s = 2;
        Notification var9 = new o(this.a, "music_player").a();
        return var9;
    }

    private void m(String p0, o p1) {
        a var1 = a.r();
        Context var2 = this.a.getApplicationContext();
        if (this.f != null && this.f != 0) {
            // jump to target [offset 4]
        }
        MediaDescriptionCompat var6 = 0.e();
        String var7 = var6.f();
        new c$b(this, p1);
        var1.m(var2, p0, var7, new c$b(this, p1));
        return;
    }

    private void n() {
        if (this.o == null || this.o == 0) {
            // jump to target [offset 4]
        }
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 5]
        }
        String var7 = this.a.getPackageName();
        new Intent("com.example.android.uamp.pause");
        Intent var9 = new Intent("com.example.android.uamp.pause").setPackage(var7);
        PendingIntent var10 = PendingIntent.getBroadcast(this.a, 100, var9, 268435456);
        this.h = var10;
        new Intent("com.example.android.uamp.play");
        Intent var13 = new Intent("com.example.android.uamp.play").setPackage(var7);
        PendingIntent var14 = PendingIntent.getBroadcast(this.a, 100, var13, 268435456);
        this.i = var14;
        new Intent("com.example.android.uamp.prev");
        Intent var17 = new Intent("com.example.android.uamp.prev").setPackage(var7);
        PendingIntent var18 = PendingIntent.getBroadcast(this.a, 100, var17, 268435456);
        this.j = var18;
        new Intent("com.example.android.uamp.next");
        Intent var21 = new Intent("com.example.android.uamp.next").setPackage(var7);
        PendingIntent var22 = PendingIntent.getBroadcast(this.a, 100, var21, 268435456);
        this.k = var22;
        new Intent("com.example.android.uamp.delete");
        Intent var25 = new Intent("com.example.android.uamp.delete").setPackage(var7);
        PendingIntent var26 = PendingIntent.getBroadcast(this.a, 100, var25, 268435456);
        this.l = var26;
        new Intent("com.example.android.uamp.cancel");
        Intent var29 = new Intent("com.example.android.uamp.cancel").setPackage(var7);
        PendingIntent var30 = PendingIntent.getBroadcast(this.a, 100, var29, 268435456);
        this.m = var30;
        new Intent("com.example.android.uamp.stop");
        Intent var33 = new Intent("com.example.android.uamp.stop").setPackage(var7);
        PendingIntent var34 = PendingIntent.getBroadcast(this.a, 100, var33, 268435456);
        this.n = var34;
        this.o = 1;
        return;
    }

    private void q(Notification p0) {
        boolean var1 = b.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.a.startForeground(412, p0, 2);
        this.a.startForeground(412, p0);
        this.q = 1;
        return;
    }

    private void s(o p0) {
        new StringBuilder("updateNotificationPlaybackState. mPlaybackState=");
        StringBuilder var2 = new StringBuilder("updateNotificationPlaybackState. mPlaybackState=").append(this.e);
        String var3 = new StringBuilder("updateNotificationPlaybackState. mPlaybackState=").toString();
        array[idx] = var3;
        b.a(c.s, new Object[1]);
        if (this.e != null && this.e != 0) {
            // jump to target [offset 12]
        }
        array[idx] = "updateNotificationPlaybackState. cancelling notification!";
        b.a(c.s, new Object[1]);
        return;
        int var12 = "updateNotificationPlaybackState. cancelling notification!".l();
        if (var12 != 3) {
            // jump to target [offset 65]
        }
        long var16 = this.e.k();
        if (this.e < 0) {
            // jump to target [offset 55]
        }
        long var20 = System.currentTimeMillis();
        long var21 = this.e.k();
        Long var22 = Long.valueOf(var20, r6);
        array[idx] = "updateNotificationPlaybackState. updating playback position to ";
        array[idx] = var22;
        array[idx] = " seconds";
        b.a(c.s, new Object[3]);
        long var27 = System.currentTimeMillis();
        long var28 = this.e.k();
        new Object[1].u.when = var27;
        new Object[1].j = 1;
        new Object[1].k = 1;
        array[idx] = "updateNotificationPlaybackState. hiding playback position";
        b.a(var27, new Object[1]);
        new Object[1].u.when = new Object[1].u;
        new Object[1].j = 0;
        new Object[1].k = 0;
        int var37 = this.e.l();
        if (var37 != 3) {
            // jump to target [offset 3]
        }
        new Object[1].e(2, 0);
        return;
    }

    private void v() {
        MediaSessionCompat$Token var1 = this.a.i();
        if (this.b != null && this.b != 0) {
            // jump to target [offset 4]
        }
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 47]
        }
        boolean var11 = this.b.equals(var1);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 41]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 7]
        }
        this.c.n(this.r);
        this.b = var1;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        new MediaControllerCompat(this.a, var1);
        this.c = new MediaControllerCompat(this.a, var1);
        MediaControllerCompat$e var25 = new MediaControllerCompat(this.a, var1).j();
        this.d = var25;
        if (this.p == null || this.p == 0) {
            // jump to target [offset 9]
        }
        this.c.k(this.r);
        return;
    }

    public void l() {
        if (this.p != null && this.p != 0) {
            // jump to target [offset 10]
        }
        Notification var4 = this.k();
        this.q(var4);
        return;
        Notification var7 = this.j(1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 15]
        }
        this.q(var7);
        return;
        Notification var13 = this.j(0);
        this.q(var13);
        return;
        Notification var16 = this.k();
        this.q(var16);
        return;
    }

    public boolean o() {
        return this.q;
    }

    public void onReceive(Context p0, Intent p1) {
        String var1 = p1.getAction();
        String var2 = e.a("Received intent with action ", var1);
        array[idx] = var2;
        b.a(c.s, new Object[1]);
        Class var5 = var1.getClass();
        int var6 = var1.hashCode();
        boolean var7 = var1.equals("com.example.android.uamp.delete");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var1.equals("com.example.android.uamp.cancel");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = var1.equals("com.example.android.uamp.stop");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        boolean var19 = var1.equals("com.example.android.uamp.prev");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        boolean var23 = var1.equals("com.example.android.uamp.play");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        boolean var27 = var1.equals("com.example.android.uamp.next");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        boolean var31 = var1.equals("com.example.android.uamp.pause");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        array[idx] = "Unknown intent ignored. Action=";
        array[idx] = var1;
        b.j(c.s, new Object[2]);
        return;
        if (this.e == null || this.e == 0) {
            // jump to target [offset 79]
        }
        new StringBuilder("Notification deleted : current state = ");
        int var43 = this.e.l();
        StringBuilder var44 = new StringBuilder("Notification deleted : current state = ").append(var43);
        String var45 = new StringBuilder("Notification deleted : current state = ").toString();
        array[idx] = var45;
        b.a(c.s, new Object[1]);
        int var48 = this.e.l();
        if (var48 == "Unknown intent ignored. Action=") {
            // jump to target [offset 39]
        }
        if (var48 == 7) {
            // jump to target [offset 36]
        }
        if (var48 != null && var48 != 0) {
            // jump to target [offset 3]
        }
        if (var48 != 1) {
            // jump to target [offset 3]
        }
        new StringBuilder("Notification deleted in playing : current state = ");
        int var62 = this.e.l();
        StringBuilder var63 = new StringBuilder("Notification deleted in playing : current state = ").append(var62);
        String var64 = new StringBuilder("Notification deleted in playing : current state = ").toString();
        array[idx] = var64;
        b.c(c.s, new Object[1]);
        return;
        this.d.m();
        return;
        this.d.m();
        return;
        this.d.k();
        return;
        this.d.b();
        return;
        this.d.j();
        return;
        this.d.a();
        return;
    }

    public boolean p() {
        return this.p;
    }

    public void r(boolean p0) {
        boolean var1 = this.o();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        this.a.stopForeground(p0);
        this.q = 0;
        return;
    }

    public void t() {
        if (this.p != null && this.p != 0) {
            // jump to target [offset 115]
        }
        MediaMetadataCompat var4 = this.c.d();
        this.f = var4;
        PlaybackStateCompat var6 = this.c.e();
        this.e = var6;
        Notification var8 = this.j(1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 148]
        }
        this.c.k(this.r);
        new IntentFilter();
        new IntentFilter().addAction("com.example.android.uamp.next");
        new IntentFilter().addAction("com.example.android.uamp.pause");
        new IntentFilter().addAction("com.example.android.uamp.play");
        new IntentFilter().addAction("com.example.android.uamp.prev");
        new IntentFilter().addAction("com.example.android.uamp.delete");
        new IntentFilter().addAction("com.example.android.uamp.cancel");
        new IntentFilter().addAction("com.example.android.uamp.stop");
        b.e(this.a, this, new IntentFilter());
        this.q(var8);
        Notification var23 = this.j(0);
        this.q(var23);
        b var25 = c.h();
        b var26 = var25.f();
        b var27 = var26.b("media notification runtime error");
        b var28 = var27.l(var23);
        var28.h();
        this.p = 1;
        return;
        boolean var32 = this.o();
        if (var32 != null && var32 != 0) {
            // jump to target [offset 52]
        }
        MediaMetadataCompat var36 = this.c.d();
        this.f = var36;
        PlaybackStateCompat var38 = this.c.e();
        this.e = var38;
        this.l();
        return;
        b var42 = c.i(this.a);
        b var43 = var42.f();
        b var44 = var43.b("MUSIC START NOTIFICATION ERROR");
        b var45 = var44.l(var38);
        var45.h();
        new a(var38);
        throw new a(var38);
        return;
    }

    public void u() {
        if (this.p == null || this.p == 0) {
            // jump to target [offset 17]
        }
        this.p = 0;
        this.c.n(this.r);
        this.a.unregisterReceiver(this);
        this.g.b.cancel(0, 412);
        this.r(1);
        return;
    }
}
