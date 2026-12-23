// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.content.Context;

public class e {

    public static String a(Context p0) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        String var2 = var1.getString("passcode", 0);
        return var2;
    }

    public static int b(Context p0) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        int var2 = var1.getInt("port", -1);
        return var2;
    }

    public static String c(Context p0, String p1) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerCertPrefs", 0);
        new StringBuilder("ftps_tls_key_store_");
        StringBuilder var3 = new StringBuilder("ftps_tls_key_store_").append(p1);
        String var4 = new StringBuilder("ftps_tls_key_store_").toString();
        String var5 = var1.getString(var4, 0);
        return var5;
    }

    public static int d(Context p0) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        int var2 = var1.getInt("media_port", -1);
        if (var2 >= 0) {
            // jump to target [offset 10]
        }
        int var6 = v.v();
        e.i(p0, var6);
        return var6;
        boolean var9 = v.N(var6);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 9]
        }
        int var13 = v.v();
        e.i(p0, var13);
        return var13;
    }

    public static void e(Context p0, String p1) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerCertPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        new StringBuilder("ftps_tls_key_store_");
        StringBuilder var4 = new StringBuilder("ftps_tls_key_store_").append(p1);
        String var5 = new StringBuilder("ftps_tls_key_store_").toString();
        SharedPreferences$Editor var6 = var2.remove(var5);
        var6.apply();
        return;
    }

    public static void f(Context p0, String p1) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putString("passcode", p1);
        boolean var4 = var3.commit();
        return;
    }

    public static void g(Context p0, int p1) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putInt("port", p1);
        boolean var4 = var3.commit();
        return;
    }

    public static void h(Context p0, String p1, String p2) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerCertPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        new StringBuilder("ftps_tls_key_store_");
        StringBuilder var4 = new StringBuilder("ftps_tls_key_store_").append(p1);
        String var5 = new StringBuilder("ftps_tls_key_store_").toString();
        SharedPreferences$Editor var6 = var2.putString(var5, p2);
        var6.apply();
        return;
    }

    public static void i(Context p0, int p1) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putInt("media_port", p1);
        boolean var4 = var3.commit();
        return;
    }

    public static void j(Context p0, boolean p1) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.putBoolean("show_hidden_file", p1);
        var3.apply();
        return;
    }

    public static boolean k(Context p0) {
        SharedPreferences var1 = p0.getSharedPreferences("ServerPrefs", 0);
        boolean var2 = var1.getBoolean("show_hidden_file", 0);
        return var2;
    }
}
