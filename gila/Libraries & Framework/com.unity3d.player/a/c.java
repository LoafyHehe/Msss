// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

public abstract class c {

    public static final int[] a;
    public static ProgressBar b;
    public static View c;
    public static int d;

    static {
        c.a = tmp;
        c.d = -1;
        return;
    }

    public static void a(Activity p0, FrameLayout p1, int p2) {
        if (p2 >= 0) {
            if (p2 < 4) {
                if (p1 != null) {
                    if (p0 == null) { break; }
                    boolean var1 = p0.isFinishing();
                    if (var1) { break; }
                    boolean var2 = p0.isDestroyed();
                    if (!(var2)) {
                        if (c.b != null) {
                            if (c.d != p2) {
                                if (c.b == null) { break; }
                                if (c.c == null) { break; }
                                ViewParent var3 = c.b.getParent();
                                if (var3 == null) { break; }
                                var3.removeView(c.b);
                                var3.removeView(c.c);
                                c.b = null;
                                c.c = null;
                                c.d = -1;
                                c.d = p2;
                                ProgressBar var4 = new ProgressBar(p0, null, c.a[p2]);
                                FrameLayout$LayoutParams var5 = new FrameLayout$LayoutParams(-2, -2);
                                var5.gravity = 17;
                                var4.setLayoutParams(var5);
                                ColorDrawable var6 = new ColorDrawable(0);
                                var4.setBackground(var6);
                                var4.setIndeterminate(true);
                                c.b = var4;
                                View var7 = new View(p0);
                                FrameLayout$LayoutParams var8 = new FrameLayout$LayoutParams(-1, -1);
                                var7.setLayoutParams(var8);
                                var7.setBackgroundColor(0);
                                var7.setFocusableInTouchMode(true);
                                boolean var9 = var7.requestFocus();
                                a var10 = new a();
                                var7.setOnTouchListener(var10);
                                b var11 = new b();
                                var7.setOnKeyListener(var11);
                                c.c = var7;
                                p1.addView(var7);
                                p1.addView(c.b);
                                return;
                                IllegalArgumentException var12 = new IllegalArgumentException("ViewGroup cannot be null.");
                                throw var12;
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
