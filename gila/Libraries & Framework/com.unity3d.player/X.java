// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.X (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.widget.FrameLayout;
import com.unity3d.player.a.C;
import com.unity3d.player.a.g;

public final class X extends FrameLayout {

    public final g a;
    public final UnityPlayerForActivityOrService b;
    public final C c;

    public X(UnityPlayerForActivityOrService p0) {
        Context var1 = p0.getContext();
        super(var1);
        Context var2 = p0.getContext();
        C var3 = new C(var2);
        this.c = var3;
        this.b = p0;
        g var4 = new g(p0);
        this.a = var4;
        Resources var5 = var2.getResources();
        String var6 = var2.getPackageName();
        int var7 = var5.getIdentifier("unitySurfaceView", "id", var6);
        var4.setId(var7);
        p0.applySurfaceViewSettings(var4);
        SurfaceHolder var8 = var4.getHolder();
        W var9 = new W(this);
        var8.addCallback(var9);
        var4.setFocusable(true);
        var4.setFocusableInTouchMode(true);
        Resources var10 = var2.getResources();
        Resources var11 = var2.getResources();
        String var12 = var2.getPackageName();
        int var13 = var11.getIdentifier("game_view_content_description", "string", var12);
        String var14 = var10.getString(var13);
        var4.setContentDescription(var14);
        FrameLayout$LayoutParams var15 = new FrameLayout$LayoutParams(-1, -1, 17);
        this.addView(var4, var15);
        return;
    }
}
