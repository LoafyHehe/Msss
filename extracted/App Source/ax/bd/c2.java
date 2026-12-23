// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class c2 implements Runnable {

    public final Object X;
    public final byte q;

    public c2(e2 p0, boolean p1) {
        this.q = 0;
        super();
        this.X = p0;
        return;
    }

    public c2(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        JSONObject var1 = new JSONObject();
        PackageManager var2 = this.X.a.getPackageManager();
        ApplicationInfo var3 = this.X.a.getApplicationInfo();
        CharSequence var4 = var2.getApplicationLabel(var3);
        String var5 = var4.toString();
        JSONObject var6 = var1.put("app_name", var5);
        PackageManager var7 = this.X.a.getPackageManager();
        ApplicationInfo var8 = this.X.a.getApplicationInfo();
        Drawable var9 = var7.getApplicationIcon(var8);
        if (var9 == null) {
        } else {
            int var10 = var9.getIntrinsicWidth();
            int var11 = var9.getIntrinsicHeight();
            Bitmap var12 = Bitmap.createBitmap(var10, var11, Bitmap$Config.ARGB_8888);
            Canvas var13 = new Canvas(var12);
            int var14 = var13.getWidth();
            int var15 = var13.getHeight();
            var9.setBounds(0, 0, var14, var15);
            var9.draw(var13);
            ByteArrayOutputStream var16 = new ByteArrayOutputStream();
            boolean var17 = var12.compress(Bitmap$CompressFormat.PNG, 100, var16);
            byte[] var18 = var16.toByteArray();
            String var19 = Base64.encodeToString(var18, 2);
            String var20 = String.valueOf(var19);
            String var21 = "data:image/png;base64,".concat(var20);
        }
        JSONObject var22 = var1.put("app_icon", var21);
        JSONObject var23 = new JSONObject();
        HashMap var24 = this.X.h.a();
        Set var25 = var24.keySet();
        Iterator var26 = var25.iterator();
        boolean var27 = var26.hasNext();
        if (var27) {
            Object var28 = var26.next();
            HashMap var29 = this.X.h.a();
            Object var30 = var29.get(var28);
            JSONObject var31 = var23.put(var28, var30);
            continue;
        }
        JSONObject var32 = var1.put("stored_infos_map", var23);
        String var33 = var1.toString();
        this.X.g.g.a("UMP_configureFormWithAppAssets", var33);
        return;
        if ("UMP_configureFormWithAppAssets".Z == null) {
            d3.m("UMP_configureFormWithAppAssets".q.o0);
            "UMP_configureFormWithAppAssets".q.o0.o0.a("Failed to send storage consent settings to service");
        } else {
            l9 var34 = "UMP_configureFormWithAppAssets".y(this.X.g.g);
            "UMP_configureFormWithAppAssets".Z.Y0(var34);
            "UMP_configureFormWithAppAssets".v();
            d3.m("UMP_configureFormWithAppAssets".q.o0);
            "UMP_configureFormWithAppAssets".q.o0.o0.b(var35, "Failed to send storage consent settings to the service");
        }
        return;
        "UMP_configureFormWithAppAssets".a.L();
        return;
    }
}
