// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.ApplicationReporter (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager;

import android.content.Context;
import ax.jm.c;
import com.socialnmobile.commons.reporter.ReporterService;

public class ApplicationReporter implements ReporterService {

    static final String EVENT_COLLECTOR_URL = "";
    static Context sAppContext;
    static c sReporter;

    public ApplicationReporter() {
        super();
        return;
    }

    private String getParentPackage(String p0) {
        int var1 = p0.lastIndexOf(".");
        if (var1 >= 0) {
            // jump to target [offset 3]
        }
        return p0;
        String var6 = p0.substring(0, var1);
        return var6;
    }

    public static void init(Context p0) {
        if (ApplicationReporter.sReporter != null && ApplicationReporter.sReporter != 0) {
            // jump to target [offset 29]
        }
        ApplicationReporter var4 = new ApplicationReporter();
        var4.initializeService();
        boolean var6 = c.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 15]
        }
        boolean var10 = c.g();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        u.p("SERVICE LOADER DOES NOT WORK!!!");
        return;
        if (ApplicationReporter.sAppContext != null && ApplicationReporter.sAppContext != 0) {
            // jump to target [offset 17]
        }
        if ("SERVICE LOADER DOES NOT WORK!!!" == null || "SERVICE LOADER DOES NOT WORK!!!" == 0) {
            // jump to target [offset 15]
        }
        Context var22 = "SERVICE LOADER DOES NOT WORK!!!".getApplicationContext();
        ApplicationReporter.sAppContext = var22;
        boolean var24 = j.n(var22);
        c.k(var24);
        if (ApplicationReporter.sReporter == null || ApplicationReporter.sReporter == 0) {
            // jump to target [offset 9]
        }
        if (ApplicationReporter.sAppContext == null || ApplicationReporter.sAppContext == 0) {
            // jump to target [offset 5]
        }
        ApplicationReporter.sReporter.j(ApplicationReporter.sAppContext);
        c.k(0);
        return;
    }

    public void initializeService() {
        boolean var1 = g.d();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        long var5 = System.currentTimeMillis();
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        c var9 = c.f("cxfileexplorer", 2831, "2.8.3-mod", "cxfileApi21-release", "", 0);
        ApplicationReporter.sReporter = var9;
        var9.l("96SB");
        return;
    }
}
