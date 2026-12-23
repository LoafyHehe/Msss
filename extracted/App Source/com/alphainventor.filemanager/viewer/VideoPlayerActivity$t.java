// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        int var1 = j.I(p0, p1, false);
        if (var1 > 0) {
            return true;
        }
        return false;
    }

    public Pair i0(s$a p0, int[][][] p1, j$e p2, String p3) {
        Pair var1 = super.i0(p0, p1, p2, p3);
        boolean var2 = VideoPlayerActivity.l0();
        if (!var2) {
            if (var1 == null) { break; }
            boolean var3 = TextUtils.isEmpty(this.m);
            if (!var3) {
                if (var1.first.a != null) {
                    if (0 < var1.first.a.a) {
                        s var4 = var1.first.a.b(0);
                        boolean var5 = VideoPlayerActivity$t.m0(var4, this.m);
                        if (var5) {
                        }
                        continue;
                    }
                }
            }
            if (0 != 0) { break; }
            return null;
        }
        boolean var6 = VideoPlayerActivity.n0();
        if (var6) {
            return null;
        }
        return var1;
    }
}
