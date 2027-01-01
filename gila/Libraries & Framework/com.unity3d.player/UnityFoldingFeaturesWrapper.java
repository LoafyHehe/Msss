// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityFoldingFeaturesWrapper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;

class UnityFoldingFeaturesWrapper {

    private static UnityFoldingFeaturesWrapper s_UnityFoldingFeaturesWrapper;
    private IFoldingFeaturesWrapper m_FoldingFeaturesWrapper;

    private UnityFoldingFeaturesWrapper(UnityPlayer p0) {
        super();
        this.m_FoldingFeaturesWrapper = null;
        if (UnityFoldingFeaturesWrapper.s_UnityFoldingFeaturesWrapper == null) {
            Class var1 = this.getClass();
            ClassLoader var2 = var1.getClassLoader();
            Class var3 = var2.loadClass("com.unity3d.player.FoldingFeaturesWrapper");
            new Class[1][0] = UnityPlayer.class;
            Constructor var4 = var3.getConstructor(new Class[1]);
            Object var5 = var4.newInstance(var4);
            this.m_FoldingFeaturesWrapper = var5;
            return;
        }
        RuntimeException var6 = new RuntimeException("UnityFoldingFeaturesWrapper should be created only once. Use getInstance() instead.");
        throw var6;
    }

    public static UnityFoldingFeaturesWrapper getInstance() {
        if (UnityFoldingFeaturesWrapper.s_UnityFoldingFeaturesWrapper == null) {
            UnityFoldingFeaturesWrapper.class.wait(3000L);
            continue;
            String var2 = var1.getMessage();
            t.Log(6, var2);
            continue;
        }
        if (UnityFoldingFeaturesWrapper.s_UnityFoldingFeaturesWrapper != null) {
            return UnityFoldingFeaturesWrapper.s_UnityFoldingFeaturesWrapper;
        }
        RuntimeException var3 = new RuntimeException("UnityFoldingFeaturesWrapper is not yet initialized.");
        throw var3;
        throw var4;
    }

    public static UnityFoldingFeaturesWrapper init(UnityPlayer p0) {
        if (UnityFoldingFeaturesWrapper.s_UnityFoldingFeaturesWrapper == null) {
            UnityFoldingFeaturesWrapper var1 = new UnityFoldingFeaturesWrapper(p0);
            UnityFoldingFeaturesWrapper.s_UnityFoldingFeaturesWrapper = var1;
            UnityFoldingFeaturesWrapper.class.notifyAll();
            return UnityFoldingFeaturesWrapper.s_UnityFoldingFeaturesWrapper;
        }
        RuntimeException var2 = new RuntimeException("UnityFoldingFeaturesWrapper.init() should be called only once. Use getInstance() instead.");
        throw var2;
        throw var3;
    }

    public String currentFoldingFeaturesJson() {
        boolean var1 = this.windowManagerApiMissing();
        if (var1) {
            return "{\"m_FoldingFeatures\":[]}";
        }
        String var2 = this.m_FoldingFeaturesWrapper.currentFoldingFeaturesJson();
        return var2;
    }

    public void onStart(Activity p0) {
        boolean var1 = this.windowManagerApiMissing();
        if (!var1) {
            this.m_FoldingFeaturesWrapper.onStart(p0);
        }
        return;
    }

    public void onStop() {
        boolean var1 = this.windowManagerApiMissing();
        if (!var1) {
            this.m_FoldingFeaturesWrapper.onStop();
        }
        return;
    }

    public void registerFoldingFeaturesUpdatedListener(IFoldingFeaturesUpdatedCallback p0) {
        boolean var1 = this.windowManagerApiMissing();
        if (!var1) {
            this.m_FoldingFeaturesWrapper.registerFoldingFeaturesUpdatedListener(p0);
        }
        return;
    }

    public boolean windowManagerApiMissing() {
        if (this.m_FoldingFeaturesWrapper == null) {
            return true;
        }
        return false;
    }
}
