// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.Q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

public final class Q extends AccessibilityNodeProvider {

    public final UnityAccessibilityDelegate a;

    public Q(UnityAccessibilityDelegate p0) {
        this.a = p0;
        super();
        return;
    }

    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int p0) {
        if (p0 == -1) {
            SurfaceView var1 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
            AccessibilityNodeInfo var2 = AccessibilityNodeInfo.obtain(var1);
            SurfaceView var3 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
            ViewParent var4 = var3.getParent();
            if ((var4 instanceof View)) {
                var2.setParent(var4);
            }
            int[] var5 = UnityAccessibilityDelegate.-$$Nest$smgetRootNodeIds();
            if (var5 != null) {
                if (0 < var5.length) {
                    SurfaceView var6 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
                    var2.addChild(var6, var5[0]);
                    continue;
                }
            }
            return var2;
        }
        AccessibilityNodeInfo var7 = AccessibilityNodeInfo.obtain();
        SurfaceView var8 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
        boolean var9 = UnityAccessibilityDelegate.-$$Nest$smpopulateNodeInfo(var7, p0, var8);
        if (!var9) {
            return null;
        }
        return var7;
    }

    public final boolean performAction(int p0, int p1, Bundle p2) {
        if (p1 == 64) {
            boolean var1 = this.a.sendEventForVirtualViewId(p0, 32768);
            return var1;
        }
        if (p1 == 128) {
            boolean var2 = this.a.sendEventForVirtualViewId(p0, 65536);
            return var2;
        }
        if (p1 == 16) {
            boolean var3 = UnityAccessibilityDelegate.-$$Nest$smisNodeInvokable(p0);
            if (!var3) {
                return false;
            }
            UnityPlayer var4 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            Object var5 = Objects.requireNonNull(var4);
            M var6 = new M(this, var4, p0);
            UnityPlayer var7 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            var7.invokeOnMainThread(var6);
            return true;
        }
        if (p1 != 4096) {
            if (p1 != 8192) { break; }
        }
        boolean var8 = UnityAccessibilityDelegate.-$$Nest$smisNodeSlider(p0);
        if (var8) {
            UnityPlayer var9 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            Object var10 = Objects.requireNonNull(var9);
            N var11 = new N(this, var9, p1, p0);
            UnityPlayer var12 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            var12.invokeOnMainThread(var11);
            return true;
        }
        boolean var13 = UnityAccessibilityDelegate.-$$Nest$smisNodeScrollable(p0);
        if (var13) {
            UnityPlayer var14 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            Object var15 = Objects.requireNonNull(var14);
            O var16 = new O(var14, p0, p1);
            UnityPlayer var17 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            var17.invokeOnMainThread(var16);
            return true;
        }
        if (p1 == 1048576) {
            boolean var18 = UnityAccessibilityDelegate.-$$Nest$smisNodeDismissable(p0);
            if (!var18) {
                return false;
            }
            UnityPlayer var19 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            Object var20 = Objects.requireNonNull(var19);
            P var21 = new P(var19, p0);
            UnityPlayer var22 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
            var22.invokeOnMainThread(var21);
            return true;
        }
        return false;
    }
}
