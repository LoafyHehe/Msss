// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.List;

class r$e extends MediaControllerCompat$a {

    final r d;

    public r$e(r p0) {
        this.d = p0;
        new MediaControllerCompat$a();
        return;
    }

    public void d(MediaMetadataCompat p0) {
        r.D(this.d);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        MediaDescriptionCompat var5 = p0.e();
        String var6 = var5.f();
        t1 var7 = r.O(this.d);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 50]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 48]
        }
        String var14 = r.V(this.d);
        boolean var15 = var6.equals(var14);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 36]
        }
        Bitmap var19 = p0.c("android.media.metadata.ALBUM_ART");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 28]
        }
        boolean var23 = d.h(var6);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 22]
        }
        String var27 = r.W(this.d, var6);
        t1 var28 = r.O(this.d);
        ListView var29 = r.X(this.d);
        var28.f(var29, var6);
        return;
    }

    public void e(PlaybackStateCompat p0) {
        r.Y(this.d);
        return;
    }

    public void f(List p0) {
        r.D(this.d);
        return;
    }

    public void h(int p0) {
        r.C(this.d);
        return;
    }

    public void i() {
        MediaControllerCompat var1 = r.Z(this.d);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        MediaControllerCompat var5 = r.Z(this.d);
        var5.n(this);
        MediaControllerCompat var7 = r.a0(this.d, 0);
        r.C(this.d);
        r.D(this.d);
        return;
    }

    public void l(int p0) {
        r.C(this.d);
        return;
    }
}
