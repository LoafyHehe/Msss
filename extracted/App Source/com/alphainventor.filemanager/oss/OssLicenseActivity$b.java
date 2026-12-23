// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.oss.OssLicenseActivity$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.oss;

import android.app.Dialog;
import ax.g7.a;
import ax.v6.m0;

public class OssLicenseActivity$b extends m0 {

    private String B1;
    private String C1;

    public OssLicenseActivity$b() {
        super();
        return;
    }

    public static String l3(OssLicenseActivity$b p0) {
        return p0.B1;
    }

    public static OssLicenseActivity$b m3(a p0) {
        OssLicenseActivity$b var1 = new OssLicenseActivity$b();
        Bundle var2 = new Bundle();
        var2.putString("PROJECT", p0.q);
        var2.putString("URL", p0.X);
        var1.x2(var2);
        return var1;
    }

    public void i3() {
        super.i3();
        Bundle var1 = this.l0();
        if (var1 != null) {
            String var2 = var1.getString("URL");
            this.B1 = var2;
            String var3 = var1.getString("PROJECT");
            this.C1 = var3;
        }
        return;
    }

    public Dialog j3() {
        Context var1 = this.a();
        LayoutInflater var2 = LayoutInflater.from(var1);
        Context var3 = this.a();
        d$a var4 = new d$a(var3);
        View var5 = var2.inflate(2131558517, null, false);
        View var6 = var5.findViewById(2131363014);
        OssLicenseActivity$b$a var7 = new OssLicenseActivity$b$a(this);
        var6.setOnClickListener(var7);
        d$a var8 = var4.setTitle(this.C1);
        SpannableString var9 = new SpannableString(this.B1);
        boolean var10 = Linkify.addLinks(var9, 1);
        var6.setText(var9);
        d$a var11 = var4.setView(var5);
        var4.a.m = true;
        OssLicenseActivity$b$b var12 = new OssLicenseActivity$b$b(this);
        d$a var13 = var4.setPositiveButton(17039370, var12);
        d var14 = var4.create();
        return var14;
    }
}
