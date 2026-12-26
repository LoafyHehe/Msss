// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.godot.game.GodotApp (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.godot.game;

import android.os.Bundle;
import org.godotengine.godot.Godot;
import org.godotengine.godot.GodotActivity;

public class GodotApp extends GodotActivity {

    private final Runnable updateWindowAppearance;

    public static void $r8$lambda$56vBLMgu49qK9JtZPrh48MItZGc(GodotApp p0) {
        p0.lambda$new$0();
        return;
    }

    static {
        boolean var1 = "standard".equals("mono");
        if (var1) {
            int var2 = Log.v("GODOT", "Loading System.Security.Cryptography.Native.Android library");
            System.loadLibrary("System.Security.Cryptography.Native.Android");
            int var3 = Log.e("GODOT", "Unable to load System.Security.Cryptography.Native.Android library");
        }
        return;
    }

    public GodotApp() {
        super();
        GodotApp$$ExternalSyntheticLambda1 var1 = new GodotApp$$ExternalSyntheticLambda1(this);
        this.updateWindowAppearance = var1;
        return;
    }

    private void lambda$new$0() {
        Godot var1 = this.getGodot();
        if (var1 != null) {
            boolean var2 = var1.isInImmersiveMode();
            var1.enableImmersiveMode(var2, true);
            boolean var3 = var1.isInEdgeToEdgeMode();
            var1.enableEdgeToEdge(var3, true);
            var1.setSystemBarsAppearance();
        }
        return;
    }

    static boolean lambda$onCreate$1(Godot p0) {
        Godot$RunStatus var1 = p0.getRunStatus();
        if (var1 == Godot$RunStatus.STARTED) {
        }
        return false;
    }

    protected boolean isPiPEnabled() {
        return true;
    }

    public void onCreate(Bundle p0) {
        SplashScreen var1 = SplashScreen.installSplashScreen(this);
        EdgeToEdge.enable(this);
        super.onCreate(p0);
        Godot var2 = this.getGodot();
        if (var2 != null) {
            boolean var3 = var2.getDisableGodotSplash();
            if (var3) {
                GodotApp$$ExternalSyntheticLambda0 var4 = new GodotApp$$ExternalSyntheticLambda0(var2);
                var1.setKeepOnScreenCondition(var4);
            }
        }
        return;
    }

    public void onGodotForceQuit(Godot p0) {
        boolean var1 = "standard".equals("instrumented");
        if (!var1) {
            super.onGodotForceQuit(p0);
        }
        return;
    }

    public void onGodotMainLoopStarted() {
        super.onGodotMainLoopStarted();
        this.runOnUiThread(this.updateWindowAppearance);
        return;
    }

    public void onResume() {
        super.onResume();
        this.updateWindowAppearance.run();
        return;
    }
}
