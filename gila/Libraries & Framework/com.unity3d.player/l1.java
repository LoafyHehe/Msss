// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.l1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.graphics.Point;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;

public abstract class l1 {

    public final UnityPlayer a;
    public final Window b;
    public int c;

    public l1(UnityPlayer p0) {
        super();
        this.a = p0;
        Window var1 = p0.getWindow();
        this.b = var1;
        this.c = 0;
        return;
    }

    public static l1 a(UnityPlayer p0) {
        FrameLayout var1 = p0.getFrameLayout();
        if (var1 != null) {
            Window var2 = p0.getWindow();
            if (var2 != null) {
                if (PlatformSupport.RED_VELVET_CAKE_SUPPORT) {
                    j1 var3 = new j1(p0);
                } else {
                    T var4 = new T(p0);
                }
                FrameLayout var5 = var4.getFrameLayout();
                k1 var6 = new k1(var4);
                var5.setOnApplyWindowInsetsListener(var6);
                Activity var7 = var4.a.getActivity();
                if (var7 != null) {
                    Activity var8 = var4.a.getActivity();
                    Intent var9 = var8.getIntent();
                    boolean var10 = var9.getBooleanExtra("android.intent.extra.VR_LAUNCH", false);
                    if (!(var10)) {
                    }
                }
                if (true) {
                    ApplicationInfo var11 = var4.a.getApplicationInfo();
                    String var12 = var11.metaData.getString("unity.requested-visible-insets");
                    if (var12 == null) {
                        t.logError("Failed to find unity.requested-visible-insets in AndroidManifest.xml, assuming all insets are hidden.");
                    } else {
                        boolean var13 = var12.isEmpty();
                        if (!var13) {
                            String[] var14 = var12.split("\\|");
                            if (0 < var14.length) {
                                String var15 = var14[0].trim();
                                boolean var16 = var15.equalsIgnoreCase("statusBars");
                                if (!var16) { break; }
                                int var17 = var4.e();
                                boolean var18 = var15.equalsIgnoreCase("navigationBars");
                                if (!var18) { break; }
                                int var19 = var4.d();
                                boolean var20 = var15.equalsIgnoreCase("captionBar");
                                if (!var20) { break; }
                                int var21 = var4.a();
                                StringBuilder var22 = new StringBuilder();
                                var22.append("unity.requested-visible-insets in AndroidManifest.xml contains unknown value: ");
                                var22.append(var15);
                                String var23 = var22.toString();
                                t.logWarning(var23);
                                continue;
                            }
                            String var25 = var24.toString();
                            t.logError(var25);
                        }
                    }
                }
                int var26 = var4.e();
                int var27 = var4.d();
                int var28 = var4.a();
                var4.c(0);
                var4.a((((var26 | var27) | var28) & (~0)));
                ApplicationInfo var29 = var4.a.getApplicationInfo();
                String var30 = var29.metaData.getString("unity.system-bars-behavior");
                if (var30 != null) {
                    String var31 = var30.trim();
                    boolean var32 = var31.equalsIgnoreCase("Default");
                    if (!(var32)) {
                        boolean var33 = var31.equalsIgnoreCase("ShowTransientBarsBySwipe");
                        if (!(var33)) {
                            String var34 = "unity.system-bars-behavior in AndroidManifest.xml contains unknown value: ".concat(var31);
                            t.logWarning(var34);
                            String var36 = var35.toString();
                            t.logError(var36);
                        }
                    }
                }
                if (var30 == null) {
                    t.logError("Failed to find unity.system-bars-behavior in AndroidManifest.xml, assuming behavior is ShowTransientBarsBySwipe");
                }
                var4.b(2);
                Activity var37 = var4.a.getActivity();
                DisplayCutoutSupport.setLayoutCutoutMode(var37);
                return var4;
            }
        }
        return null;
    }

    public abstract int a();

    public abstract void a(int p0);

    public int b() {
        return -1;
    }

    public void b(int p0) {
        StringBuilder var1 = new StringBuilder("setSystemBarsBehavior ");
        var1.append(p0);
        String var2 = var1.toString();
        StringBuilder var3 = new StringBuilder("WindowSupport: ");
        var3.append(var2);
        String var4 = var3.toString();
        t.logVerbose(var4);
        return;
    }

    public abstract Point c();

    public abstract void c(int p0);

    public abstract int d();

    public abstract int e();

    public FrameLayout getFrameLayout() {
        FrameLayout var1 = this.a.getFrameLayout();
        return var1;
    }

    public UnityPlayer getParent() {
        return this.a;
    }

    public int getRequestedVisibleInsets() {
        return this.c;
    }

    public Window getWindow() {
        return this.b;
    }

    public WindowInsets handleOnApplyWindowInsets(View p0, WindowInsets p1) {
        this.a.dispatchOnApplyWindowInsets(p1);
        return p1;
    }
}
