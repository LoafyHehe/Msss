// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var2) {
            if ((p0 instanceof s)) {
                StringBuilder var3 = g.k(var1, ":");
                var3.append(p0.s0);
                var3.append(":");
                String var4 = p0.getMessage();
                var3.append(var4);
                String var5 = var3.toString();
            } else {
                StringBuilder var6 = g.k(var1, ":");
                String var7 = p0.getMessage();
                var6.append(var7);
                String var8 = var6.toString();
            }
        }
        if ((p0 instanceof s)) {
            if (p0.s0 == 0) {
            } else {
                if (p0.s0 == 1) {
                    Exception var9 = p0.h();
                    if ((var9 instanceof t$c)) {
                        if (var9.X) {
                            StringBuilder var10 = new StringBuilder();
                            var10.append(var9.q);
                            var10.append(":secure");
                            String var11 = var10.toString();
                            String var12 = j.b(this.a, var11);
                        } else {
                            String var13 = j.b(this.a, var9.q);
                        }
                    }
                }
            }
        }
        Integer var14 = Integer.valueOf(0);
        Pair var15 = Pair.create(var14, var13);
        return var15;
    }
}
