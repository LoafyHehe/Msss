// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.IFoldingFeaturesWrapper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;

interface IFoldingFeaturesWrapper {

    public abstract String currentFoldingFeaturesJson();

    public abstract void onStart(Activity p0);

    public abstract void onStop();

    public abstract void registerFoldingFeaturesUpdatedListener(IFoldingFeaturesUpdatedCallback p0);
}
