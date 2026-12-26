// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.godot.game.GodotApp$$ExternalSyntheticLambda0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.godot.game;

import org.godotengine.godot.Godot;

public final class GodotApp$$ExternalSyntheticLambda0 implements SplashScreen$KeepOnScreenCondition {

    public final Godot f$0;

    public GodotApp$$ExternalSyntheticLambda0(Godot p0) {
        super();
        this.f$0 = p0;
        return;
    }

    public final boolean shouldKeepOnScreen() {
        boolean var1 = GodotApp.lambda$onCreate$1(this.f$0);
        return var1;
    }
}
