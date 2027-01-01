// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.gilla.guard.GillaGameActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.gilla.guard;

import com.unity3d.player.UnityPlayerActivity;

public final class GillaGameActivity extends UnityPlayerActivity {

    private static final String TAG = "GillaGameActivity";

    public GillaGameActivity() {
        super();
        return;
    }

    protected String updateUnityCommandLineArguments(String p0) {
        if (p0 != null) {
            boolean var1 = p0.isEmpty();
            if (!var1) {
                StringBuilder var2 = new StringBuilder("ignored ");
                int var3 = p0.length();
                var2.append(var3);
                var2.append(" characters of Unity command-line arguments from the intent that started the game");
                String var4 = var2.toString();
                int var5 = Log.w("GillaGameActivity", var4);
            }
        }
        return null;
    }
}
