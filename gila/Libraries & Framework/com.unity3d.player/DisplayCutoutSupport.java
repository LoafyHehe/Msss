// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.DisplayCutoutSupport (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;

class DisplayCutoutSupport {

    private static final String CMD_ARG_FORCE_RENDER_OUTSIDE_SAFEAREA = "-force-render-outside-safearea=";
    private static final String RENDER_OUTSIDE_SAFEAREA = "unity.render-outside-safearea";
    private static int s_DisplayCutoutSupport = -1;

    DisplayCutoutSupport() {
        super();
        return;
    }

    static boolean getDisplayCutoutSupport(Activity p0) {
        if (DisplayCutoutSupport.s_DisplayCutoutSupport != -1) {
            if (DisplayCutoutSupport.s_DisplayCutoutSupport == 1) {
                return true;
            }
            return false;
        }
        Intent var1 = p0.getIntent();
        String var2 = var1.getStringExtra("unity");
        if (var2 != null) {
            boolean var3 = var2.contains("-force-render-outside-safearea=true");
            if (var3) {
                DisplayCutoutSupport.s_DisplayCutoutSupport = 1;
            } else {
                boolean var4 = var2.contains("-force-render-outside-safearea=false");
                if (var4) {
                    DisplayCutoutSupport.s_DisplayCutoutSupport = 0;
                }
            }
        }
        if (DisplayCutoutSupport.s_DisplayCutoutSupport == -1) {
            PackageManager var5 = p0.getPackageManager();
            String var6 = p0.getPackageName();
            ApplicationInfo var7 = var5.getApplicationInfo(var6, 128);
            if (var7 != null) {
                boolean var8 = var7.metaData.getBoolean("unity.render-outside-safearea");
                DisplayCutoutSupport.s_DisplayCutoutSupport = var8;
                DisplayCutoutSupport.s_DisplayCutoutSupport = 0;
            }
        }
        if (DisplayCutoutSupport.s_DisplayCutoutSupport == 1) {
        }
        return true;
    }

    public static void setLayoutCutoutMode(Activity p0) {
        if (p0 != null) {
            Window var1 = p0.getWindow();
            if (var1 != null) {
                if (PlatformSupport.PIE_SUPPORT) {
                    if (!(PlatformSupport.VANILLA_ICE_CREAM_SUPPORT)) {
                        if (!PlatformSupport.RED_VELVET_CAKE_SUPPORT) { break; }
                        boolean var2 = DisplayCutoutSupport.getDisplayCutoutSupport(p0);
                        if (!var2) { break; }
                    }
                    boolean var3 = DisplayCutoutSupport.getDisplayCutoutSupport(p0);
                    Window var4 = p0.getWindow();
                    WindowManager$LayoutParams var5 = var4.getAttributes();
                    var5.layoutInDisplayCutoutMode = var3;
                }
            }
        }
        return;
    }
}
