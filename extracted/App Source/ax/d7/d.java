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
        super();
        Context var1 = p0.getApplicationContext();
        SharedPreferences var2 = var1.getSharedPreferences("music_playback_last", 0);
        this.a = var2;
        SharedPreferences var3 = var1.getSharedPreferences("music_playback_history", 0);
        this.b = var3;
        this.m();
        return;
    }

    public static d b(Context p0) {
        if (d.j == null) {
            d var1 = new d(p0);
            d.j = var1;
        } else {
            return d.j;
        }
        throw var2;
    }

    private d$b g() {
        boolean var1 = this.j();
        if (var1) {
            d$b var2 = new d$b(this.d, this.e, this.f, this.g, r6, 0);
        } else {
            return null;
        }
        throw var3;
    }

    private static boolean l(String p0) {
        if (p0 != null) {
            boolean var1 = p0.isEmpty();
            if (!var1) {
                boolean var2 = "temporary_playlist".equals(p0);
                if (!var2) {
                    return true;
                }
            }
        }
        return false;
    }

    private void m() {
        String var1 = this.a.getString("playlist_id", null);
        this.c = var1;
        boolean var2 = this.a.getBoolean("manually_stopped", false);
        this.h = var2;
        boolean var3 = d.l(this.c);
        if (var3) {
            String var4 = this.a.getString("playlist_title", null);
        } else {
        }
        this.d = null;
        if (var3) {
            String var5 = this.a.getString("media_location_uri", null);
        }
        this.s(var5);
        if (var3) {
            int var6 = this.a.getInt("media_position", 0);
        }
        this.f = var6;
        if (var3) {
            long var7 = this.a.getLong("save_time_millis", 0L, "media_position");
        }
        this.g = var7;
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
        JSONObject var1 = new JSONObject();
        JSONObject var2 = var1.put("playlist_title", p2.a);
        JSONObject var3 = var1.put("media_location_uri", p2.b);
        JSONObject var4 = var1.put("media_position", p2.c);
        JSONObject var5 = var1.put("save_time_millis", p2.d, r3);
        String var6 = var1.toString();
        SharedPreferences$Editor var7 = p0.putString(p1, var6);
        return;
        a.l(var8);
        return;
    }

    private void s(String p0) {
        this.e = p0;
        this.i = null;
        return;
    }

    public void a() {
        if (this.c != null) {
            SharedPreferences$Editor var1 = this.b.edit();
            SharedPreferences$Editor var2 = var1.remove(this.c);
            var1.apply();
        } else {
            this.s(null);
            this.f = 0;
            this.g = 0L;
            this.c = null;
            this.d = null;
            this.h = false;
            SharedPreferences$Editor var4 = this.a.edit();
            SharedPreferences$Editor var5 = var4.clear();
            var5.apply();
            return;
        }
        throw var3;
    }

    public k c() {
        if (this.i != null) {
            return this.i;
        }
        if (this.e == null) {
            return null;
        }
        Uri var1 = Uri.parse(this.e);
        k var2 = k.a(var1);
        this.i = var2;
        return var2;
        return null;
        throw var3;
    }

    public String d() {
        return this.c;
        throw var1;
    }

    public String e() {
        return this.d;
        throw var1;
    }

    public int f() {
        return this.f;
        throw var1;
    }

    public long h() {
        return this.g;
        throw var1;
    }

    public d$b i(String p0) {
        boolean var1 = d.l(p0);
        if (!var1) {
            return null;
        }
        boolean var2 = p0.equals(this.c);
        if (var2) {
            d$b var3 = this.g();
            return var3;
        } else {
            String var5 = this.b.getString(p0, null);
            if (var5 == null) {
                return null;
            }
            JSONObject var6 = new JSONObject(var5);
            Object var7 = var6.opt("media_location_uri");
            if ((var7 instanceof String)) {
                boolean var8 = var7.isEmpty();
                if (var8) {
                } else {
                    String var9 = var6.optString("playlist_title", null);
                    int var10 = var6.optInt("media_position", 0);
                    long var11 = var6.optLong("save_time_millis", 0L, r8);
                    d$b var12 = new d$b(var9, var7, var10, var11, r8, 0);
                    return var12;
                }
            }
            return null;
            return null;
        }
        throw var4;
    }

    public boolean j() {
        boolean var1 = d.l(this.c);
        if (var1) {
            if (this.e != null) {
            } else {
                return false;
            }
        }
        throw var2;
    }

    public boolean k(long p0) {
        boolean var1 = this.j();
        if (!var1) {
            return true;
        }
        if (r4 == 0) {
            return false;
        }
        long var2 = this.h();
        if (r6 == 0) {
            return true;
        }
        long var3 = System.currentTimeMillis();
        if (var2 > 0) {
            return true;
        }
        return false;
        throw var4;
    }

    public void n(String p0, String p1) {
        d$b var1 = this.i(p0);
        SharedPreferences$Editor var2 = this.b.edit();
        SharedPreferences$Editor var3 = var2.remove(p0);
        SharedPreferences$Editor var4 = var2.remove(p1);
        boolean var5 = p0.equals(this.c);
        if (var5) {
            this.c = p1;
            this.d = p1;
            this.o();
        } else {
            if (var1 != null) {
                d$b var7 = new d$b(p1, var1.b, var1.c, var1.d, r7, 0);
                this.p(var2, p1, var7);
            }
            var2.apply();
            return;
        }
        throw var6;
    }

    public void q(String p0) {
        boolean var1 = d.l(p0);
        if (!var1) {
            return;
        }
        boolean var2 = p0.equals(this.c);
        if (var2) {
            this.a();
        } else {
            SharedPreferences$Editor var4 = this.b.edit();
            SharedPreferences$Editor var5 = var4.remove(p0);
            var4.apply();
            return;
        }
        throw var3;
    }

    public void r(String p0, String p1, String p2, int p3) {
        boolean var1 = d.l(p0);
        if (!var1) {
            return;
        }
        if (p2 != null) {
            Uri var2 = Uri.parse(p2);
            k var3 = k.a(var2);
            i var4 = var3.c();
            if (var4 == i.f1) {
                return;
            } else {
                boolean var6 = p0.equals(this.c);
                if (!var6) {
                    boolean var7 = this.j();
                    if (var7) {
                        d$b var8 = this.i(this.c);
                        if (var8 != null) {
                            SharedPreferences$Editor var9 = this.b.edit();
                            this.p(var9, this.c, var8);
                            var9.apply();
                        }
                    }
                }
                this.c = p0;
                this.d = p1;
                this.s(p2);
                this.f = p3;
                long var10 = System.currentTimeMillis();
                this.g = var10;
                this.o();
                return;
            }
        }
        throw var5;
    }

    public void t(boolean p0) {
        if (this.h != p0) {
            this.h = p0;
            this.o();
        } else {
            return;
        }
        throw var1;
    }

    public boolean u() {
        return this.h;
        throw var1;
    }

    public void v(String p0) {
        if (p0 != null) {
            boolean var1 = p0.equals(this.c);
            if (var1) {
                boolean var2 = this.j();
                if (!var2) {
                } else {
                    SharedPreferences$Editor var3 = this.b.edit();
                    d$b var4 = this.g();
                    if (var4 != null) {
                        this.p(var3, p0, var4);
                    } else {
                        var3.apply();
                        return;
                    }
                    throw var5;
                }
            }
        }
        return;
    }
}
