// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

class c$a extends MediaControllerCompat$a {

    final c d;

    public c$a(c p0) {
        this.d = p0;
        new MediaControllerCompat$a();
        return;
    }

    public void d(MediaMetadataCompat p0) {
        MediaMetadataCompat var1 = c.f(this.d, p0);
        String var2 = c.b();
        array[idx] = "Received new metadata ";
        array[idx] = p0;
        b.a(var2, new Object[2]);
        Notification var6 = c.c(this.d, 1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 27]
        }
        s var10 = c.d(this.d);
        var10.a(var6);
        return;
        Notification var13 = c.c(this.d, 0);
        s var14 = c.d(this.d);
        var14.a(var13);
        return;
    }

    public void e(PlaybackStateCompat p0) {
        PlaybackStateCompat var1 = c.a(this.d, p0);
        String var2 = c.b();
        array[idx] = "Received new playback state";
        array[idx] = p0;
        b.a(var2, new Object[2]);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        int var9 = p0.l();
        if (var9 != 1) {
            // jump to target [offset 8]
        }
        this.d.u();
        return;
        int var15 = this.d.l();
        if (var15 != 7) {
            // jump to target [offset 15]
        }
        boolean var19 = b.a();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        this.d.u();
        return;
        int var25 = this.d.l();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 15]
        }
        boolean var29 = b.a();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        this.d.u();
        return;
        Notification var35 = c.c(this.d, 1);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 27]
        }
        s var39 = c.d(this.d);
        var39.a(var35);
        return;
        Notification var42 = c.c(this.d, 0);
        s var43 = c.d(this.d);
        var43.a(var42);
        return;
    }

    public void i() {
        super.i();
        String var2 = c.b();
        array[idx] = "Session was destroyed, resetting to the new session token";
        b.a(var2, new Object[1]);
        c.g(this.d);
        return;
        String var7 = c.b();
        array[idx] = "could not connect media controller";
        b.b(var7, this.d, new Object[1]);
        return;
    }
}
