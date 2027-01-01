// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.PlatformSupport (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public class PlatformSupport {

    static final boolean OREO_SUPPORT;
    static final boolean PIE_SUPPORT;
    static final boolean QUINCE_TART_SUPPORT;
    static final boolean RED_VELVET_CAKE_SUPPORT;
    static final boolean SNOW_CONE_SUPPORT;
    static final boolean TIRAMISU_SUPPORT;
    static final boolean UPSIDE_DOWN_CAKE_SUPPORT;
    static final boolean VANILLA_ICE_CREAM_SUPPORT;

    static {
        PlatformSupport.OREO_SUPPORT = true;
        PlatformSupport.PIE_SUPPORT = true;
        PlatformSupport.QUINCE_TART_SUPPORT = true;
        if (Build$VERSION.SDK_INT < 30) {
        }
        PlatformSupport.RED_VELVET_CAKE_SUPPORT = false;
        if (Build$VERSION.SDK_INT < 31) {
        }
        PlatformSupport.SNOW_CONE_SUPPORT = false;
        if (Build$VERSION.SDK_INT < 33) {
        }
        PlatformSupport.TIRAMISU_SUPPORT = false;
        if (Build$VERSION.SDK_INT < 34) {
        }
        PlatformSupport.UPSIDE_DOWN_CAKE_SUPPORT = false;
        if (Build$VERSION.SDK_INT < 35) {
        }
        PlatformSupport.VANILLA_ICE_CREAM_SUPPORT = false;
        return;
    }

    public PlatformSupport() {
        super();
        return;
    }
}
