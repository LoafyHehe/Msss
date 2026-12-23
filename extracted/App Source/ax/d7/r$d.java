// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import android.widget.AdapterView;
import ax.c7.d;

class r$d extends d {

    final r Y;

    public r$d(r p0) {
        this.Y = p0;
        new d();
        return;
    }

    public void a(AdapterView p0, View p1, int p2, long p3) {
        boolean var1 = r.L(this.Y);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 222]
        }
        boolean var5 = r.K(this.Y);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        MediaControllerCompat var9 = r.Z(this.Y);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        MediaControllerCompat var13 = r.Z(this.Y);
        MediaMetadataCompat var14 = var13.d();
        MediaControllerCompat var15 = r.Z(this.Y);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        MediaControllerCompat var19 = r.Z(this.Y);
        PlaybackStateCompat var20 = var19.e();
        t1 var21 = r.O(this.Y);
        x var22 = var21.d(p2);
        String var23 = var22.f.toString();
        boolean var24 = r.M(this.Y, var14);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 49]
        }
        MediaDescriptionCompat var28 = var14.e();
        String var29 = var28.f();
        String var30 = r.N(var29);
        boolean var31 = var23.equals(var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 31]
        }
        if (var20 == null || var20 == 0) {
            // jump to target [offset 9]
        }
        int var38 = var20.l();
        if (var38 == 3) {
            // jump to target [offset 22]
        }
        boolean var42 = r.P(var20);
        if (var42 != null && var42 != 0) {
            // jump to target [offset 115]
        }
        MediaControllerCompat var46 = r.Z(this.Y);
        MediaControllerCompat$e var47 = var46.j();
        var47.b();
        return;
        boolean var50 = r.M(this.Y, var47);
        if (var50 != null && var50 != 0) {
            // jump to target [offset 16]
        }
        int var54 = r.Q(this.Y);
        if (p2 != var54) {
            // jump to target [offset 8]
        }
        r.R(this.Y, p2);
        return;
        List var60 = r.S(this.Y);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 40]
        }
        MediaControllerCompat var64 = r.Z(this.Y);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 32]
        }
        MediaControllerCompat var68 = r.Z(this.Y);
        MediaControllerCompat$e var69 = var68.j();
        List var70 = r.S(this.Y);
        Object var71 = var70.get(p2);
        long var72 = var71.d();
        var69.l(var72, p2);
        return;
        String var75 = r.T(this.Y);
        boolean var76 = "temporary_playlist".equals(var75);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 19]
        }
        e var80 = r.U(this.Y);
        String var81 = r.T(this.Y);
        q1.r1(var80, var81, p2, -1, 0);
        return;
    }
}
