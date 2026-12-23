// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.util.Pair;
import ax.j2.b0;
import ax.j2.m;

class VideoPlayerActivity$v implements m {

    final VideoPlayerActivity a;

    private VideoPlayerActivity$v(VideoPlayerActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public VideoPlayerActivity$v(VideoPlayerActivity p0, VideoPlayerActivity$k p1) {
        this(p0);
        return;
    }

    public Pair a(Throwable p0) {
        Pair var1 = this.b(p0);
        return var1;
    }

    public Pair b(b0 p0) {
        String var1 = this.a.getString(2131951967);
        boolean var2 = j.o(this.a);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 50]
        }
        if ((p0 instanceof s) == null || (p0 instanceof s) == 0) {
            // jump to target [offset 29]
        }
        StringBuilder var9 = g.k(var1, ":");
        StringBuilder var10 = var9.append(p0.s0);
        StringBuilder var11 = var9.append(":");
        String var12 = p0.getMessage();
        StringBuilder var13 = var9.append(var12);
        String var14 = var9.toString();
        StringBuilder var15 = g.k(var14, ":");
        String var16 = p0.getMessage();
        StringBuilder var17 = var15.append(var16);
        String var18 = var15.toString();
        if ((p0 instanceof s) == null || (p0 instanceof s) == 0) {
            // jump to target [offset 58]
        }
        if (p0.s0 != null && p0.s0 != 0) {
            // jump to target [offset 3]
        }
        if (p0.s0 != 1) {
            // jump to target [offset 48]
        }
        Exception var28 = p0.h();
        if ((var28 instanceof t$c) == null || (var28 instanceof t$c) == 0) {
            // jump to target [offset 40]
        }
        if (var28.X == null || var28.X == 0) {
            // jump to target [offset 26]
        }
        StringBuilder var35 = new StringBuilder();
        StringBuilder var36 = var35.append(var28.q);
        StringBuilder var37 = var35.append(":secure");
        String var38 = var35.toString();
        String var39 = j.b(this.a, var38);
        String var40 = j.b(this.a, var38.q);
        Integer var41 = Integer.valueOf(0);
        Pair var42 = Pair.create(var41, var40);
        return var42;
    }
}
