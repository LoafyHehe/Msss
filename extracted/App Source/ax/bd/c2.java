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
        JSONObject var1 = new JSONObject();
        PackageManager var2 = this.X.a.getPackageManager();
        ApplicationInfo var3 = this.X.a.getApplicationInfo();
        CharSequence var4 = var2.getApplicationLabel(var3);
        String var5 = var4.toString();
        JSONObject var6 = var1.put("app_name", var5);
        PackageManager var7 = this.X.a.getPackageManager();
        ApplicationInfo var8 = this.X.a.getApplicationInfo();
        Drawable var9 = var7.getApplicationIcon(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        int var13 = var9.getIntrinsicWidth();
        int var14 = var9.getIntrinsicHeight();
        Bitmap var15 = Bitmap.createBitmap(var13, var14, Bitmap$Config.ARGB_8888);
        Canvas var16 = new Canvas(var15);
        int var17 = var16.getWidth();
        int var18 = var16.getHeight();
        var9.setBounds(0, 0, var17, var18);
        var9.draw(var16);
        ByteArrayOutputStream var21 = new ByteArrayOutputStream();
        boolean var22 = var15.compress(Bitmap$CompressFormat.PNG, 100, var21);
        byte[] var23 = var21.toByteArray();
        String var24 = Base64.encodeToString(var23, 2);
        String var25 = String.valueOf(var24);
        String var26 = "data:image/png;base64,".concat(var25);
        JSONObject var27 = var1.put("app_icon", var26);
        JSONObject var28 = new JSONObject();
        HashMap var29 = this.X.h.a();
        Set var30 = var29.keySet();
        Iterator var31 = var30.iterator();
        boolean var32 = var31.hasNext();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 20]
        }
        Object var36 = var31.next();
        HashMap var37 = this.X.h.a();
        Object var38 = var37.get(var36);
        JSONObject var39 = var28.put(var36, var38);
        JSONObject var40 = var1.put("stored_infos_map", var28);
        String var41 = var1.toString();
        this.X.g.g.a("UMP_configureFormWithAppAssets", var41);
        return;
        if ("UMP_configureFormWithAppAssets".Z != null && "UMP_configureFormWithAppAssets".Z != 0) {
            // jump to target [offset 15]
        }
        d3.m("UMP_configureFormWithAppAssets".q.o0);
        "UMP_configureFormWithAppAssets".q.o0.o0.a("Failed to send storage consent settings to service");
        l9 var49 = "UMP_configureFormWithAppAssets".y("Failed to send storage consent settings to service");
        "UMP_configureFormWithAppAssets".Z.Y0(var49);
        "UMP_configureFormWithAppAssets".v();
        d3.m("UMP_configureFormWithAppAssets".q.o0.o0.o0);
        "UMP_configureFormWithAppAssets".q.o0.o0.o0.o0.b(var49, "Failed to send storage consent settings to the service");
        return;
        "Failed to send storage consent settings to the service".a.L();
        return;
    }
}
