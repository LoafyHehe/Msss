// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class g2 {

    public final String a;
    public final Bundle b;
    public Bundle c;
    public final k2 d;

    public g2(k2 p0, String p1) {
        super();
        this.d = p0;
        k.d(p1);
        this.a = p1;
        Bundle var1 = new Bundle();
        this.b = var1;
        return;
    }

    public final Bundle a() {
        if (this.c != null) {
        } else {
            SharedPreferences var1 = this.d.m();
            String var2 = var1.getString(this.a, null);
            if (var2 != null) {
                Bundle var3 = new Bundle();
                JSONArray var4 = new JSONArray(var2);
                int var5 = var4.length();
                if (0 < var5) {
                    JSONObject var6 = var4.getJSONObject(0);
                    String var7 = var6.getString("n");
                    String var8 = var6.getString("t");
                    int var9 = var8.hashCode();
                    if (var9 != 100) {
                        if (var9 != 108) {
                            if (var9 != 115) {
                                if (var9 == 3352) { break; }
                                if (var9 == 3445) { break; }
                                boolean var10 = var8.equals("la");
                                if (!var10) { break; }
                                fd.a();
                                boolean var11 = this.d.q.Z.s(null, a1.R0);
                                if (!var11) { break; }
                                String var12 = var6.getString("v");
                                JSONArray var13 = new JSONArray(var12);
                                int var14 = var13.length();
                                if (0 >= var14) { break; }
                                long var15 = var13.optLong(0);
                                new long[var14][0] = var15;
                                continue;
                                var3.putLongArray(var7, new long[var14]);
                                boolean var16 = var8.equals("ia");
                                if (!var16) { break; }
                                fd.a();
                                boolean var17 = this.d.q.Z.s(null, a1.R0);
                                if (!var17) { break; }
                                String var18 = var6.getString("v");
                                JSONArray var19 = new JSONArray(var18);
                                int var20 = var19.length();
                                if (0 >= var20) { break; }
                                int var21 = var19.optInt(0);
                                new int[var20][0] = var21;
                                continue;
                                var3.putIntArray(var7, new int[var20]);
                            } else {
                                boolean var22 = var8.equals("s");
                                if (!var22) { break; }
                                String var23 = var6.getString("v");
                                var3.putString(var7, var23);
                                boolean var24 = var8.equals("l");
                                if (!var24) { break; }
                                String var25 = var6.getString("v");
                                long var26 = Long.parseLong(var25);
                                var3.putLong(var7, var26, var24);
                                boolean var27 = var8.equals("d");
                                if (!var27) { break; }
                                String var28 = var6.getString("v");
                                double var29 = Double.parseDouble(var28);
                                var3.putDouble(var7, var29, var27);
                                d3.m(this.d.q.o0);
                                this.d.q.o0.o0.b(var8, "Unrecognized persisted bundle type. Type");
                                d3.m(this.d.q.o0);
                                this.d.q.o0.o0.a("Error reading value from SharedPreferences. Value dropped");
                            }
                        }
                    }
                    continue;
                }
                this.c = var3;
                d3.m(this.d.q.o0);
                this.d.q.o0.o0.a("Error loading bundle from SharedPreferences. Values will be lost");
            }
            if (this.c == null) {
                this.c = this.b;
            }
        }
        k.g(this.c);
        Bundle var30 = new Bundle(this.c);
        return var30;
    }

    public final void b(Bundle p0) {
        if (p0 == null) {
            Bundle var1 = new Bundle();
        } else {
            Bundle var2 = new Bundle(p0);
        }
        SharedPreferences var3 = this.d.m();
        SharedPreferences$Editor var4 = var3.edit();
        int var5 = var2.size();
        if (var5 == 0) {
            SharedPreferences$Editor var6 = var4.remove(this.a);
        } else {
            JSONArray var7 = new JSONArray();
            Set var8 = var2.keySet();
            Iterator var9 = var8.iterator();
            boolean var10 = var9.hasNext();
            if (var10) {
                Object var11 = var9.next();
                Object var12 = var2.get(var11);
                if (var12 == null) { continue; }
                JSONObject var13 = new JSONObject();
                JSONObject var14 = var13.put("n", var11);
                fd.a();
                boolean var15 = this.d.q.Z.s(null, a1.R0);
                if (var15) {
                    if ((var12 instanceof String)) {
                        String var16 = var12.toString();
                        JSONObject var17 = var13.put("v", var16);
                        JSONObject var18 = var13.put("t", "s");
                    } else {
                        if ((var12 instanceof Long)) {
                            String var20 = var12.toString();
                            JSONObject var21 = var13.put("v", var20);
                            JSONObject var22 = var13.put("t", "l");
                        } else {
                            if ((var12 instanceof int[])) {
                                String var23 = Arrays.toString(var12);
                                JSONObject var24 = var13.put("v", var23);
                                JSONObject var25 = var13.put("t", "ia");
                            } else {
                                if (!(var12 instanceof long[])) { break; }
                                String var26 = Arrays.toString(var12);
                                JSONObject var27 = var13.put("v", var26);
                                JSONObject var28 = var13.put("t", "la");
                                if (!(var12 instanceof Double)) { break; }
                                String var29 = var12.toString();
                                JSONObject var30 = var13.put("v", var29);
                                JSONObject var31 = var13.put("t", "d");
                                d3.m(this.d.q.o0);
                                Class var32 = var12.getClass();
                                this.d.q.o0.o0.b(var32, "Cannot serialize bundle value to SharedPreferences. Type");
                                continue;
                                String var33 = var12.toString();
                                JSONObject var34 = var13.put("v", var33);
                                if (!(var12 instanceof String)) { break; }
                                JSONObject var35 = var13.put("t", "s");
                                if (!(var12 instanceof Long)) { break; }
                                JSONObject var36 = var13.put("t", "l");
                                if (!(var12 instanceof Double)) { break; }
                                JSONObject var37 = var13.put("t", "d");
                            }
                        }
                        JSONArray var38 = var7.put(var13);
                        continue;
                        d3.m(this.d.q.o0);
                        Class var39 = var12.getClass();
                        this.d.q.o0.o0.b(var39, "Cannot serialize bundle value to SharedPreferences. Type");
                        continue;
                    }
                }
                d3.m(this.d.q.o0);
                this.d.q.o0.o0.b(var19, "Cannot serialize bundle value to SharedPreferences");
                continue;
            }
            String var40 = var7.toString();
            SharedPreferences$Editor var41 = var4.putString(this.a, var40);
        }
        var4.apply();
        this.c = var2;
        return;
    }
}
