// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.SharedPreferences;

public final class v5 implements SharedPreferences$OnSharedPreferenceChangeListener {

    public final z5 q;

    public v5(z5 p0) {
        super();
        this.q = p0;
        return;
    }

    public final void onSharedPreferenceChanged(SharedPreferences p0, String p1) {
        boolean var1 = this.q.q.Z.s(null, a1.a1);
        if (!var1) {
            boolean var2 = Objects.equals(p1, "IABTCF_TCString");
            if (!var2) { break; }
            d3.m(this.q.q.o0);
            this.q.q.o0.w0.a("IABTCF_TCString change picked up in listener.");
            k.g(this.q.E0);
            this.q.E0.b(500L, a1.a1);
            return;
        }
        boolean var3 = Objects.equals(p1, "IABTCF_TCString");
        if (!var3) {
            boolean var4 = Objects.equals(p1, "IABTCF_gdprApplies");
            if (!var4) {
                boolean var5 = Objects.equals(p1, "IABTCF_EnableAdvertiserConsentMode");
                if (var5) {
                } else {
                    return;
                }
            }
        }
        d3.m(this.q.q.o0);
        this.q.q.o0.w0.a("IABTCF_TCString change picked up in listener.");
        k.g(this.q.E0);
        this.q.E0.b(500L, a1.a1);
        return;
    }
}
