// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.SharedPreferences;
import android.util.Pair;
import android.util.SparseArray;

public final class k2 extends g4 {

    public static final Pair I0;
    public boolean A0;
    public final f2 B0;
    public final f2 C0;
    public final h2 D0;
    public final j2 E0;
    public final j2 F0;
    public final h2 G0;
    public final g2 H0;
    public SharedPreferences Y;
    public SharedPreferences Z;
    public i2 n0;
    public final h2 o0;
    public final j2 p0;
    public String q0;
    public boolean r0;
    public long s0;
    public final h2 t0;
    public final f2 u0;
    public final j2 v0;
    public final g2 w0;
    public final f2 x0;
    public final h2 y0;
    public final h2 z0;

    static {
        Long var1 = Long.valueOf(0L, r2);
        Pair var2 = new Pair("", var1);
        k2.I0 = var2;
        return;
    }

    public k2(d3 p0) {
        super(p0);
        h2 var2 = new h2(this, "session_timeout", 1800000L, r1);
        this.t0 = var2;
        f2 var4 = new f2(this, "start_new_session", 1);
        this.u0 = var4;
        h2 var6 = new h2(this, "last_pause_time", 0L, "session_timeout");
        this.y0 = var6;
        h2 var8 = new h2(this, "session_id", 0L, "session_timeout");
        this.z0 = var8;
        j2 var10 = new j2(this, "non_personalized_ads");
        this.v0 = var10;
        g2 var12 = new g2(this, "last_received_uri_timestamps_by_source");
        this.w0 = var12;
        f2 var14 = new f2(this, "allow_remote_dynamite", 0);
        this.x0 = var14;
        h2 var16 = new h2(this, "first_open_time", 0L, "session_timeout");
        this.o0 = var16;
        h2 var18 = new h2(this, "app_install_time", 0L, "session_timeout");
        j2 var19 = new j2(this, "app_instance_id");
        this.p0 = var19;
        f2 var21 = new f2(this, "app_backgrounded", 0);
        this.B0 = var21;
        f2 var23 = new f2(this, "deep_link_retrieval_complete", 0);
        this.C0 = var23;
        h2 var25 = new h2(this, "deep_link_retrieval_attempts", 0L, "session_timeout");
        this.D0 = var25;
        j2 var27 = new j2(this, "firebase_feature_rollouts");
        this.E0 = var27;
        j2 var29 = new j2(this, "deferred_attribution_cache");
        this.F0 = var29;
        h2 var31 = new h2(this, "deferred_attribution_cache_timestamp", 0L, "session_timeout");
        this.G0 = var31;
        g2 var33 = new g2(this, "default_event_parameters");
        this.H0 = var33;
        return;
    }

    public final boolean j() {
        return 1;
    }

    public final SharedPreferences m() {
        this.i();
        this.k();
        k.g(this.Y);
        return this.Y;
    }

    public final SharedPreferences n() {
        this.i();
        this.k();
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 43]
        }
        String var6 = this.q.q.getPackageName();
        String var7 = String.valueOf(var6);
        d3.m(this.q.o0);
        String var9 = var7.concat("_preferences");
        this.q.o0.w0.b(var9, "Default prefs file");
        SharedPreferences var11 = this.q.q.getSharedPreferences(var9, 0);
        this.Z = var11;
        return var11;
    }

    public final SparseArray o() {
        Bundle var1 = this.w0.a();
        int[] var2 = var1.getIntArray("uriSources");
        long[] var3 = var1.getLongArray("uriTimestamps");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 55]
        }
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        if (r3 == "uriTimestamps") {
            // jump to target [offset 24]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Trigger URI source and timestamp array lengths do not match");
        SparseArray var15 = new SparseArray();
        return var15;
        SparseArray var17 = new SparseArray();
        if (0 >= r4) {
            // jump to target [offset 16]
        }
        Long var21 = Long.valueOf(var15[0], r6);
        var17.put("Trigger URI source and timestamp array lengths do not match"[0], var21);
        return var17;
        SparseArray var24 = new SparseArray();
        return var24;
    }

    public final l4 p() {
        this.i();
        SharedPreferences var2 = this.m();
        String var3 = var2.getString("consent_settings", "G1");
        SharedPreferences var4 = this.m();
        int var5 = var4.getInt("consent_source", 100);
        l4 var6 = l4.c(var5, var3);
        return var6;
    }

    public final boolean q(y7 p0) {
        this.i();
        SharedPreferences var2 = this.m();
        String var3 = var2.getString("stored_tcf_param", "");
        String var4 = p0.a();
        boolean var5 = var4.equals(var3);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 18]
        }
        SharedPreferences var9 = this.m();
        SharedPreferences$Editor var10 = var9.edit();
        SharedPreferences$Editor var11 = var10.putString("stored_tcf_param", var4);
        var10.apply();
        return 1;
        return 0;
    }

    public final void r(boolean p0) {
        this.i();
        d3.m(this.q.o0);
        Boolean var3 = Boolean.valueOf(p0);
        this.q.o0.w0.b(var3, "App measurement setting deferred collection");
        SharedPreferences var5 = this.m();
        SharedPreferences$Editor var6 = var5.edit();
        SharedPreferences$Editor var7 = var6.putBoolean("deferred_analytics_collection", p0);
        var6.apply();
        return;
    }

    public final boolean s(long p0) {
        long var1 = this.t0.a();
        long var2 = this.y0.a();
        if (r2 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
