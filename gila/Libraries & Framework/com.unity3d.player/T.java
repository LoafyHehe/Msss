// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.T (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class T implements AccessibilityManager$AccessibilityStateChangeListener, AccessibilityManager$TouchExplorationStateChangeListener {

    public final UnityAccessibilityDelegate a;

    public T(UnityAccessibilityDelegate p0) {
        this.a = p0;
        super();
        AccessibilityManager var1 = UnityAccessibilityDelegate.-$$Nest$fgetc(p0);
        boolean var2 = var1.addAccessibilityStateChangeListener(this);
        AccessibilityManager var3 = UnityAccessibilityDelegate.-$$Nest$fgetc(p0);
        boolean var4 = var3.addTouchExplorationStateChangeListener(this);
        AccessibilityManager var5 = UnityAccessibilityDelegate.-$$Nest$fgetc(p0);
        boolean var6 = var5.isEnabled();
        if (var6) {
            this.onAccessibilityStateChanged(true);
        }
        return;
    }

    public void cleanup() {
        AccessibilityManager var1 = UnityAccessibilityDelegate.-$$Nest$fgetc(this.a);
        boolean var2 = var1.removeAccessibilityStateChangeListener(this);
        AccessibilityManager var3 = UnityAccessibilityDelegate.-$$Nest$fgetc(this.a);
        boolean var4 = var3.removeTouchExplorationStateChangeListener(this);
        return;
    }

    public final void onAccessibilityStateChanged(boolean p0) {
        if (p0) {
            SurfaceView var1 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
            var1.setAccessibilityDelegate(this.a);
            SurfaceView var2 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
            var2.setWillNotDraw(false);
            AccessibilityManager var3 = UnityAccessibilityDelegate.-$$Nest$fgetc(this.a);
            boolean var4 = var3.isTouchExplorationEnabled();
            this.onTouchExplorationStateChanged(var4);
            return;
        }
        SurfaceView var5 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
        var5.setAccessibilityDelegate(null);
        SurfaceView var6 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
        var6.setWillNotDraw(true);
        this.onTouchExplorationStateChanged(false);
        return;
    }

    public final void onTouchExplorationStateChanged(boolean p0) {
        AccessibilityManager var1 = UnityAccessibilityDelegate.-$$Nest$fgetc(this.a);
        boolean var2 = var1.isEnabled();
        if (var2) {
            if (!(p0)) {
            }
        }
        if (false) {
            SurfaceView var3 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
            UnityAccessibilityDelegate$a var4 = new UnityAccessibilityDelegate$a(this.a);
            var3.setOnHoverListener(var4);
        } else {
            SurfaceView var5 = UnityAccessibilityDelegate.-$$Nest$fgetb(this.a);
            var5.setOnHoverListener(null);
        }
        boolean var6 = UnityAccessibilityDelegate.-$$Nest$fgeti(this.a);
        if (var6 == 0) {
            return;
        }
        UnityAccessibilityDelegate.-$$Nest$fputi(this.a, false);
        UnityPlayer var7 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
        Object var8 = Objects.requireNonNull(var7);
        S var9 = new S(var7, false);
        UnityPlayer var10 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
        var10.invokeOnMainThread(var9);
        return;
    }
}
