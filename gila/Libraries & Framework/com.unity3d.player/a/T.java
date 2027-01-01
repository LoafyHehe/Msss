// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.T (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.graphics.Point;
import com.unity3d.player.UnityPlayer;
import com.unity3d.player.l1;

public final class T extends l1 {

    public T(UnityPlayer p0) {
        super(p0);
        Window var1 = this.getWindow();
        var1.setFlags(1024, 1024);
        return;
    }

    public final int a() {
        return 4;
    }

    public final void a(int p0) {
        this.c = (this.c & (~p0));
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        int var3 = var2.getSystemUiVisibility();
        if ((p0 & 1) != 0) {
            Window var4 = this.getWindow();
            var4.addFlags(1024);
        }
        if ((p0 & 2) != 0) {
        }
        if ((((var3 | 4) | 2) & 4) == 0) {
            if ((((var3 | 4) | 2) & 2) == 0) {
            }
        }
        var2.setSystemUiVisibility(((((var3 | 4) | 2) & -1793) | 4096));
        return;
    }

    public final Point c() {
        UnityPlayer var1 = this.getParent();
        Context var2 = var1.getContext();
        Object var3 = var2.getSystemService("window");
        DisplayMetrics var4 = new DisplayMetrics();
        Display var5 = var3.getDefaultDisplay();
        var5.getMetrics(var4);
        Point var6 = new Point(var4.widthPixels, var4.heightPixels);
        return var6;
    }

    public final void c(int p0) {
        this.c = (this.c | p0);
        Window var1 = this.getWindow();
        View var2 = var1.getDecorView();
        int var3 = var2.getSystemUiVisibility();
        if ((p0 & 1) != 0) {
            Window var4 = this.getWindow();
            var4.clearFlags(1024);
        }
        if ((p0 & 2) != 0) {
        }
        if ((((var3 & -5) & -3) & 4) == 0) {
            if ((((var3 & -5) & -3) & 2) == 0) {
            }
        }
        var2.setSystemUiVisibility(((((var3 & -5) & -3) & -1793) | 4096));
        return;
    }

    public final int d() {
        return 2;
    }

    public final int e() {
        return 1;
    }
}
