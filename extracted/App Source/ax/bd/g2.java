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
        Bundle var5 = new Bundle();
        this.b = var5;
        return;
    }

    public final Bundle a() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 4]
        }
        SharedPreferences var4 = this.d.m();
        String var5 = var4.getString(this.a, 0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 269]
        }
        Bundle var9 = new Bundle();
        JSONArray var10 = new JSONArray(var5);
        int var11 = var10.length();
        if (0 >= var11) {
            // jump to target [offset 236]
        }
        JSONObject var15 = var10.getJSONObject(0);
        String var16 = var15.getString("n");
        String var17 = var15.getString("t");
        int var18 = var17.hashCode();
        if (var18 == 100) {
            // jump to target [offset 161]
        }
        if (var18 == 108) {
            // jump to target [offset 137]
        }
        if (var18 == 115) {
            // jump to target [offset 117]
        }
        if (var18 == 3352) {
            // jump to target [offset 61]
        }
        if (var18 == 3445) {
            // jump to target [offset 4]
        }
        boolean var34 = var17.equals("la");
        if (var34 == null || var34 == 0) {
            // jump to target [offset 155]
        }
        fd.a();
        boolean var39 = this.d.q.Z.s(0, a1.R0);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 167]
        }
        String var43 = var15.getString("v");
        JSONArray var44 = new JSONArray(var43);
        int var45 = var44.length();
        if (0 >= var45) {
            // jump to target [offset 11]
        }
        long var49 = var44.optLong(0);
        new long[var45][0] = var49;
        var9.putLongArray(var16, new long[var45]);
        boolean var52 = var44.equals("ia");
        if (var52 == null || var52 == 0) {
            // jump to target [offset 102]
        }
        fd.a();
        boolean var57 = this.d.q.Z.s(0, a1.R0);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 114]
        }
        String var61 = var45.getString(var49);
        JSONArray var62 = new JSONArray(var61);
        int var63 = var62.length();
        if (0 >= var63) {
            // jump to target [offset 11]
        }
        int var67 = var62.optInt(0);
        new int[var63][0] = var67;
        var9.putIntArray(var16, new int[var63]);
        boolean var70 = var62.equals("s");
        if (var70 == null || var70 == 0) {
            // jump to target [offset 50]
        }
        String var74 = var63.getString(var67);
        var9.putString(var16, var74);
        boolean var76 = var62.equals("l");
        if (var76 == null || var76 == 0) {
            // jump to target [offset 34]
        }
        String var80 = var74.getString(var67);
        long var81 = Long.parseLong(var80);
        var9.putLong(var16, var81, var76);
        boolean var83 = var81.equals("d");
        if (var83 == null || var83 == 0) {
            // jump to target [offset 14]
        }
        String var87 = var80.getString(var67);
        double var88 = Double.parseDouble(var87);
        var9.putDouble(var16, var88, var83);
        d3.m(this.d.q.o0);
        this.d.q.o0.o0.b(var88, "Unrecognized persisted bundle type. Type");
        d3.m(this.d.q.o0);
        this.d.q.o0.o0.a("Error reading value from SharedPreferences. Value dropped");
        this.c = var9;
        d3.m(this.d.q.o0);
        this.d.q.o0.o0.a("Error loading bundle from SharedPreferences. Values will be lost");
        if (this.c != null && this.c != 0) {
            // jump to target [offset 6]
        }
        this.c = this.b;
        k.g(this.c);
        Bundle var102 = new Bundle(this.c);
        return var102;
    }

    public final void b(Bundle p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        Bundle var4 = new Bundle();
        Bundle var5 = new Bundle(var4);
        SharedPreferences var6 = this.d.m();
        SharedPreferences$Editor var7 = var6.edit();
        int var8 = var5.size();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 7]
        }
        SharedPreferences$Editor var12 = var7.remove(this.a);
        JSONArray var13 = new JSONArray();
        Set var14 = var5.keySet();
        Iterator var15 = var14.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 218]
        }
        Object var20 = var15.next();
        Object var21 = var5.get(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset -16]
        }
        JSONObject var25 = new JSONObject();
        JSONObject var26 = var25.put("n", var20);
        fd.a();
        boolean var28 = this.d.q.Z.s(0, a1.R0);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 105]
        }
        if ((var21 instanceof String) == null || (var21 instanceof String) == 0) {
            // jump to target [offset 17]
        }
        String var35 = var21.toString();
        JSONObject var36 = var25.put("v", var35);
        JSONObject var37 = var25.put("t", "s");
        if ((var21 instanceof Long) == null || (var21 instanceof Long) == 0) {
            // jump to target [offset 13]
        }
        String var41 = var21.toString();
        JSONObject var42 = var25.put("v", var41);
        JSONObject var43 = var25.put("t", "l");
        if ((var21 instanceof int[]) == null || (var21 instanceof int[]) == 0) {
            // jump to target [offset 17]
        }
        String var47 = Arrays.toString(var21);
        JSONObject var48 = var25.put("v", var47);
        JSONObject var49 = var25.put("t", "ia");
        if ((var21 instanceof long[]) == null || (var21 instanceof long[]) == 0) {
            // jump to target [offset 17]
        }
        String var53 = Arrays.toString(var21);
        JSONObject var54 = var25.put("v", var53);
        JSONObject var55 = var25.put("t", "la");
        if ((var21 instanceof Double) == null || (var21 instanceof Double) == 0) {
            // jump to target [offset 13]
        }
        String var59 = var21.toString();
        JSONObject var60 = var25.put("v", var59);
        JSONObject var61 = var25.put("t", "d");
        d3.m(this.d.q.o0);
        Class var63 = var21.getClass();
        this.d.q.o0.o0.b(var63, "Cannot serialize bundle value to SharedPreferences. Type");
        String var65 = var63.toString();
        JSONObject var66 = var25.put("v", var65);
        if ((var63 instanceof String) == null || (var63 instanceof String) == 0) {
            // jump to target [offset 6]
        }
        JSONObject var70 = var25.put("t", "s");
        if ((var63 instanceof Long) == null || (var63 instanceof Long) == 0) {
            // jump to target [offset 6]
        }
        JSONObject var74 = var25.put("t", "l");
        if ((var63 instanceof Double) == null || (var63 instanceof Double) == 0) {
            // jump to target [offset 10]
        }
        JSONObject var78 = var25.put("t", "d");
        JSONArray var79 = var13.put(var25);
        d3.m(this.d.q.o0);
        Class var81 = var63.getClass();
        this.d.q.o0.o0.b(var81, "Cannot serialize bundle value to SharedPreferences. Type");
        d3.m(this.d.q.o0);
        this.d.q.o0.o0.b(this.d.q.o0.o0, "Cannot serialize bundle value to SharedPreferences");
        String var85 = var13.toString();
        SharedPreferences$Editor var86 = var7.putString(this.a, var85);
        var7.apply();
        this.c = var5;
        return;
    }
}
