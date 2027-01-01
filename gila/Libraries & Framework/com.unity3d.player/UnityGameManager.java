// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityGameManager (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;

public class UnityGameManager {

    private static Object mGameManager;

    public UnityGameManager() {
        super();
        return;
    }

    public static Object getGameManager(Context p0) {
        if (!PlatformSupport.SNOW_CONE_SUPPORT) {
            t.Log(6, "getGameManager: API level not supported. API level 31 is required.");
            return null;
        }
        if (UnityGameManager.mGameManager != null) {
            return UnityGameManager.mGameManager;
        }
        if (p0 == null) {
            t.Log(6, "UnityGame: Request for GameManager supplied with null context.");
            return null;
        }
        Object var1 = p0.getSystemService(GameManager.class);
        UnityGameManager.mGameManager = var1;
        return var1;
    }

    public static int getGameMode(Context p0) {
        if (!PlatformSupport.SNOW_CONE_SUPPORT) {
            t.Log(6, "getGameMode: API level not supported. API level 31 is required.");
            return 0;
        }
        Object var1 = UnityGameManager.getGameManager(p0);
        if (var1 == null) {
            t.Log(6, "UnityGame: GameManager not available.");
            return 0;
        }
        int var2 = var1.getGameMode();
        return var2;
    }
}
