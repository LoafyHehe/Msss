// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.SharedPreferences;

public final class v5 implements SharedPreferences$OnSharedPreferenceChangeListener {

    public final z5 q;

    public v5(z5 p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void onSharedPreferenceChanged(SharedPreferences p0, String p1) {
        boolean var1 = this.q.q.Z.s(0, a1.a1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 25]
        }
        boolean var5 = Objects.equals(p1, "IABTCF_TCString");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 42]
        }
        d3.m(this.q.q.o0);
        this.q.q.o0.w0.a("IABTCF_TCString change picked up in listener.");
        k.g(this.q.E0);
        this.q.E0.b(500L, a1.a1);
        return;
        boolean var14 = Objects.equals(this.q.q.o0.w0, "IABTCF_TCString");
        if (var14 != null && var14 != 0) {
            // jump to target [offset 20]
        }
        boolean var18 = Objects.equals(this.q.q.o0.w0, "IABTCF_gdprApplies");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 12]
        }
        boolean var22 = Objects.equals(this.q.q.o0.w0, "IABTCF_EnableAdvertiserConsentMode");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return;
        d3.m(this.q.q.o0);
        this.q.q.o0.w0.a("IABTCF_TCString change picked up in listener.");
        k.g(this.q.E0.E0);
        this.q.E0.E0.b(500L, a1.a1);
        return;
    }
}
