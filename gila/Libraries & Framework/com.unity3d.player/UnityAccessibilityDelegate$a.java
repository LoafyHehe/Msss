// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityAccessibilityDelegate$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.MotionEvent;
import android.view.View;

public class UnityAccessibilityDelegate$a implements View$OnHoverListener {

    public final UnityAccessibilityDelegate a;

    public UnityAccessibilityDelegate$a(UnityAccessibilityDelegate p0) {
        this.a = p0;
        super();
        return;
    }

    public final boolean onHover(View p0, MotionEvent p1) {
        int var1 = p1.getAction();
        if (var1 != 7) {
            if (var1 != 9) {
                if (var1 != 10) {
                    StringBuilder var2 = new StringBuilder("hover unknown");
                    String var3 = p1.toString();
                    var2.append(var3);
                    String var4 = var2.toString();
                    int var5 = Log.i("a11y", var4);
                } else {
                    int var6 = UnityAccessibilityDelegate.-$$Nest$fgeth(this.a);
                    if (var6 != -1) {
                        UnityAccessibilityDelegate.-$$Nest$fputh(this.a, -1);
                        if (var6 != -1) {
                            boolean var7 = this.a.sendEventForVirtualViewId(var6, 256);
                            float var8 = p1.getX();
                            float var9 = p1.getY();
                            int var10 = UnityAccessibilityDelegate.-$$Nest$smhitTest(var8, var9);
                            int var11 = UnityAccessibilityDelegate.-$$Nest$fgeth(this.a);
                            if (var11 != var10) {
                                UnityAccessibilityDelegate.-$$Nest$fputh(this.a, var10);
                                if (var10 == -1) { break; }
                                boolean var12 = this.a.sendEventForVirtualViewId(var10, 128);
                                if (var11 == -1) { break; }
                                boolean var13 = this.a.sendEventForVirtualViewId(var11, 256);
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
