// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public final class z implements Runnable {

    public final A a;

    public z(A p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        ColorDrawable var1 = new ColorDrawable(-16777216);
        Resources var2 = this.a.b.getResources();
        BitmapDrawable var3 = new BitmapDrawable(var2, this.a.b.a);
        new Drawable[2][0] = var1;
        new Drawable[2][1] = var3;
        LayerDrawable var4 = new LayerDrawable(new Drawable[2]);
        this.a.b.setBackground(var4);
        return;
    }
}
