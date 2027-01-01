// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityGameState (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;

public class UnityGameState {

    public UnityGameState() {
        super();
        return;
    }

    private static String ModeName(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                        if (p0 != 4) {
                            String var1 = String.valueOf(p0);
                            return var1;
                        }
                        return "CONTENT";
                    }
                    return "GAMEPLAY_UNINTERRUPTIBLE";
                }
                return "GAMEPLAY_INTERRUPTIBLE";
            }
            return "NONE";
        }
        return "UNKNOWN";
    }

    public static void setGameState(Context p0, boolean p1, int p2) {
        if (!PlatformSupport.TIRAMISU_SUPPORT) {
            t.Log(6, "setGameState: API level not supported. API level 33 is required.");
            return;
        }
        Object var1 = UnityGameManager.getGameManager(p0);
        if (var1 == null) {
            t.Log(6, "UnityGame: GameManager not available.");
            return;
        }
        StringBuilder var2 = new StringBuilder("SetGameState: ");
        var2.append(p1);
        var2.append(" ");
        var2.append(p2);
        String var3 = var2.toString();
        t.Log(4, var3);
        GameState var4 = new GameState(p1, p2);
        var1.setGameState(var4);
        return;
    }

    public static void setGameState(Context p0, boolean p1, int p2, int p3, int p4) {
        if (!PlatformSupport.TIRAMISU_SUPPORT) {
            t.Log(6, "setGameState: API level not supported. API level 33 is required.");
            return;
        }
        Object var1 = UnityGameManager.getGameManager(p0);
        if (var1 == null) {
            t.Log(6, "UnityGame: GameManager not available.");
            return;
        }
        StringBuilder var2 = new StringBuilder("SetGameState: isLoading: ");
        var2.append(p1);
        var2.append(", mode: ");
        String var3 = UnityGameState.ModeName(p2);
        var2.append(var3);
        var2.append(", label: ");
        var2.append(p3);
        var2.append(", quality: ");
        var2.append(p4);
        String var4 = var2.toString();
        t.Log(4, var4);
        GameState var5 = new GameState(p1, p2, p3, p4);
        var1.setGameState(var5);
        return;
    }
}
