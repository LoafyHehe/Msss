// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.util.Pair;
import ax.f3.j;
import ax.j2.s;

class VideoPlayerActivity$t extends j {

    String m;

    public VideoPlayerActivity$t(Context p0, p$b p1, String p2) {
        j$e var1 = j$e.R(p0);
        super(var1, p1);
        this.m = p2;
        return;
    }

    public static boolean m0(s p0, String p1) {
        int var1 = j.I(p0, p1, 0);
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public Pair i0(s$a p0, int[][][] p1, j$e p2, String p3) {
        Pair var1 = super.i0(p0, p1, p2, p3);
        boolean var2 = VideoPlayerActivity.l0();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 46]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 51]
        }
        boolean var9 = TextUtils.isEmpty(this.m);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 26]
        }
        if (var1.first.a == null || var1.first.a == 0) {
            // jump to target [offset 24]
        }
        if (0 >= var1.first.a.a) {
            // jump to target [offset 18]
        }
        s var19 = var1.first.a.b(0);
        boolean var20 = VideoPlayerActivity$t.m0(var19, this.m);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 10]
        }
        return 0;
        boolean var28 = VideoPlayerActivity.n0();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return var1;
    }
}
