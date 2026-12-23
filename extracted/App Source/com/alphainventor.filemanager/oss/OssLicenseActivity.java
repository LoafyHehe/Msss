// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.oss.OssLicenseActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.oss;

import android.os.Bundle;
import android.widget.ListView;
import ax.g7.a;
import ax.m6.d;
import ax.q0.b;

public class OssLicenseActivity extends d {

    private ListView q;

    public OssLicenseActivity() {
        super();
        return;
    }

    public static void I(OssLicenseActivity p0, a p1) {
        p0.L(p1);
        return;
    }

    private void J() {
        View var1 = this.findViewById(2131362471);
        this.q = var1;
        OssLicenseActivity$a var2 = new OssLicenseActivity$a(this);
        var1.setOnItemClickListener(var2);
        List var3 = k.a();
        OssLicenseActivity$c var4 = new OssLicenseActivity$c(this, var3);
        this.q.setAdapter(var4);
        return;
    }

    private void L(a p0) {
        OssLicenseActivity$b var1 = OssLicenseActivity$b.m3(p0);
        FragmentManager var2 = this.getSupportFragmentManager();
        v.e0(var2, var1, "OSS", true);
        return;
    }

    public boolean isContentClipToPadding(boolean p0) {
        return false;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        if (!p1) {
            this.q.setClipToPadding(false);
            this.q.setPadding(0, 0, 0, p0.d);
        }
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558433);
        this.setTitle(2131952488);
        this.J();
        this.onSetContentView(true);
        return;
    }
}
