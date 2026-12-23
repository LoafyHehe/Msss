// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.Context;
import android.content.SharedPreferences;
import ax.u6.k;

public final class d {

    private static d j;
    private final SharedPreferences a;
    private final SharedPreferences b;
    private String c;
    private String d;
    private String e;
    private int f;
    private long g;
    private boolean h;
    private k i;

    private d(Context p0) {
        new Object();
        Context var2 = p0.getApplicationContext();
        SharedPreferences var3 = var2.getSharedPreferences("music_playback_last", 0);
        new Object().a = var3;
        SharedPreferences var5 = var2.getSharedPreferences("music_playback_history", 0);
        new Object().b = var5;
        new Object().m();
        return;
    }

    public static d b(Context p0) {
        if (d.j != null && d.j != 0) {
            // jump to target [offset 12]
        }
        new d(p0);
        d.j = new d(p0);
        return new d(p0);
        throw p0;
    }

    private d$b g() {
        boolean var1 = this.j();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        new d$b(this.d, this.e, this.f, this.g, r6, 0);
        return 0;
        throw var1;
    }

    private static boolean l(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 18]
        }
        boolean var4 = p0.isEmpty();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        boolean var8 = "temporary_playlist".equals(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void m() {
        String var1 = this.a.getString("playlist_id", 0);
        this.c = var1;
        boolean var3 = this.a.getBoolean("manually_stopped", 0);
        this.h = var3;
        boolean var5 = d.l(this.c);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        String var9 = this.a.getString("playlist_title", 0);
        this.d = 0;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        String var14 = this.a.getString("media_location_uri", 0);
        this.s(var14);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        int var19 = this.a.getInt("media_position", 0);
        this.f = var19;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        long var24 = this.a.getLong("save_time_millis", 0L, "media_position");
        this.g = var24;
        return;
    }

    private void o() {
        SharedPreferences$Editor var1 = this.a.edit();
        SharedPreferences$Editor var2 = var1.putString("playlist_id", this.c);
        SharedPreferences$Editor var3 = var1.putString("playlist_title", this.d);
        SharedPreferences$Editor var4 = var1.putString("media_location_uri", this.e);
        SharedPreferences$Editor var5 = var1.putInt("media_position", this.f);
        SharedPreferences$Editor var6 = var1.putLong("save_time_millis", this.g, r3);
        SharedPreferences$Editor var7 = var1.putBoolean("manually_stopped", this.h);
        var1.apply();
        return;
    }

    private void p(SharedPreferences$Editor p0, String p1, d$b p2) {
        new JSONObject();
        JSONObject var2 = new JSONObject().put("playlist_title", p2.a);
        JSONObject var3 = new JSONObject().put("media_location_uri", p2.b);
        JSONObject var4 = new JSONObject().put("media_position", p2.c);
        JSONObject var5 = new JSONObject().put("save_time_millis", p2.d, r3);
        String var6 = new JSONObject().toString();
        SharedPreferences$Editor var7 = p0.putString(p1, var6);
        return;
        a.l(p0);
        return;
    }

    private void s(String p0) {
        this.e = p0;
        this.i = 0;
        return;
    }

    public void a() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 19]
        }
        SharedPreferences$Editor var4 = this.b.edit();
        SharedPreferences$Editor var5 = var4.remove(this.c);
        var4.apply();
        this.s(0);
        this.f = 0;
        this.g = 0L;
        this.c = 0;
        this.d = 0;
        this.h = 0;
        SharedPreferences$Editor var13 = this.a.edit();
        SharedPreferences$Editor var14 = var13.clear();
        var14.apply();
        return;
        throw var14;
    }

    public k c() {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 4]
        }
        return this.i;
        if (this.e != null && this.e != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Uri var9 = Uri.parse(this.e);
        k var10 = k.a(var9);
        this.i = var10;
        return var10;
        return 0;
        throw var10;
    }

    public String d() {
        return this.c;
        throw this.c;
    }

    public String e() {
        return this.d;
        throw this.d;
    }

    public int f() {
        return this.f;
        throw this.f;
    }

    public long h() {
        return this.g;
        throw this.g;
    }

    public d$b i(String p0) {
        boolean var1 = d.l(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var6 = p0.equals(this.c);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        d$b var10 = this.g();
        return var10;
        String var12 = this.b.getString(var6, 0);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        new JSONObject(var12);
        Object var18 = new JSONObject(var12).opt("media_location_uri");
        if ((var18 instanceof String) == null || (var18 instanceof String) == 0) {
            // jump to target [offset 44]
        }
        boolean var22 = var18.isEmpty();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        String var26 = new JSONObject(var12).optString("playlist_title", 0);
        int var27 = new JSONObject(var12).optInt("media_position", 0);
        long var28 = new JSONObject(var12).optLong("save_time_millis", 0L, r8);
        new d$b(var26, var18, var27, var28, r8, 0);
        return new d$b(var26, var18, var27, var28, r8, 0);
        return 0;
        return 0;
        throw "save_time_millis";
    }

    public boolean j() {
        boolean var1 = d.l(this.c);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 6]
        }
        return 0;
        throw 0;
    }

    public boolean k(long p0) {
        boolean var1 = this.j();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        if (r4 != null && r4 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        long var10 = this.h();
        if (r6 != null && r6 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        long var15 = System.currentTimeMillis();
        if (var10 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
        throw p0;
    }

    public void n(String p0, String p1) {
        d$b var1 = this.i(p0);
        SharedPreferences$Editor var2 = this.b.edit();
        SharedPreferences$Editor var3 = var2.remove(p0);
        SharedPreferences$Editor var4 = var2.remove(p1);
        boolean var5 = p0.equals(this.c);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 13]
        }
        this.c = p1;
        this.d = p1;
        this.o();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        new d$b(p1, var1.b, var1.c, var1.d, r7, 0);
        this.p(var2, p1, new d$b(p1, var1.b, var1.c, var1.d, r7, 0));
        var2.apply();
        return;
        throw var1;
    }

    public void q(String p0) {
        boolean var1 = d.l(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return;
        boolean var6 = p0.equals(this.c);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        this.a();
        SharedPreferences$Editor var11 = this.b.edit();
        SharedPreferences$Editor var12 = var11.remove(p0);
        var11.apply();
        return;
        throw p0;
    }

    public void r(String p0, String p1, String p2, int p3) {
        boolean var1 = d.l(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 22]
        }
        Uri var9 = Uri.parse(p2);
        k var10 = k.a(var9);
        i var11 = var10.c();
        if (var11 != i.f1) {
            // jump to target [offset 6]
        }
        return;
        boolean var16 = p0.equals(this.c);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 30]
        }
        boolean var20 = this.j();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 24]
        }
        d$b var24 = this.i(this.c);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 16]
        }
        SharedPreferences$Editor var28 = this.b.edit();
        this.p(var28, this.c, var24);
        var28.apply();
        this.c = p0;
        this.d = p1;
        this.s(p2);
        this.f = p3;
        long var35 = System.currentTimeMillis();
        this.g = var35;
        this.o();
        return;
        throw var35;
    }

    public void t(boolean p0) {
        if (this.h == p0) {
            // jump to target [offset 10]
        }
        this.h = p0;
        this.o();
        return;
        throw p0;
    }

    public boolean u() {
        return this.h;
        throw this.h;
    }

    public void v(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 42]
        }
        boolean var4 = p0.equals(this.c);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 34]
        }
        boolean var8 = this.j();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        SharedPreferences$Editor var12 = this.b.edit();
        d$b var13 = this.g();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        this.p(var12, p0, var13);
        var12.apply();
        return;
        throw p0;
        return;
    }
}
