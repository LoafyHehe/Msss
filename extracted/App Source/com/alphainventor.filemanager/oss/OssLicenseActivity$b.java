// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        Bundle var2 = this.l0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        String var6 = var2.getString("URL");
        this.B1 = var6;
        String var8 = var2.getString("PROJECT");
        this.C1 = var8;
        return;
    }

    public Dialog j3() {
        Context var1 = this.a();
        LayoutInflater var2 = LayoutInflater.from(var1);
        Context var3 = this.a();
        d$a var4 = new d$a(var3);
        View var5 = var2.inflate(2131558517, 0, 0);
        View var6 = var5.findViewById(2131363014);
        OssLicenseActivity$b$a var7 = new OssLicenseActivity$b$a(this);
        var6.setOnClickListener(var7);
        d$a var9 = var4.setTitle(this.C1);
        SpannableString var10 = new SpannableString(this.B1);
        boolean var11 = Linkify.addLinks(var10, 1);
        var6.setText(var10);
        d$a var13 = var4.setView(var5);
        var4.a.m = 1;
        OssLicenseActivity$b$b var15 = new OssLicenseActivity$b$b(this);
        d$a var16 = var4.setPositiveButton(17039370, var15);
        d var17 = var4.create();
        return var17;
    }
}
