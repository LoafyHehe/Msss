// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.V (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class V extends CaptioningManager$CaptioningChangeListener {

    public final UnityAccessibilityDelegate a;

    public V(UnityAccessibilityDelegate p0) {
        this.a = p0;
        super();
        CaptioningManager var1 = UnityAccessibilityDelegate.-$$Nest$fgete(p0);
        var1.addCaptioningChangeListener(this);
        CaptioningManager var2 = UnityAccessibilityDelegate.-$$Nest$fgete(p0);
        boolean var3 = var2.isEnabled();
        this.onEnabledChanged(var3);
        return;
    }

    public void cleanup() {
        CaptioningManager var1 = UnityAccessibilityDelegate.-$$Nest$fgete(this.a);
        var1.removeCaptioningChangeListener(this);
        return;
    }

    public final void onEnabledChanged(boolean p0) {
        UnityPlayer var1 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
        Object var2 = Objects.requireNonNull(var1);
        U var3 = new U(var1, p0);
        UnityPlayer var4 = UnityAccessibilityDelegate.-$$Nest$fgeta(this.a);
        var4.invokeOnMainThread(var3);
        return;
    }
}
