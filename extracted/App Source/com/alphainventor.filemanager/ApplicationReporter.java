// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 < 0) {
            return p0;
        }
        String var2 = p0.substring(0, var1);
        return var2;
    }

    public static void init(Context p0) {
        if (ApplicationReporter.sReporter == null) {
            ApplicationReporter var1 = new ApplicationReporter();
            var1.initializeService();
            boolean var2 = c.a();
            if (var2) {
                boolean var3 = c.g();
                if (var3) {
                } else {
                    u.p("SERVICE LOADER DOES NOT WORK!!!");
                    return;
                }
            }
        }
        if (ApplicationReporter.sAppContext == null) {
            if (p0 != null) {
                Context var4 = p0.getApplicationContext();
                ApplicationReporter.sAppContext = var4;
                boolean var5 = j.n(var4);
                c.k(var5);
            }
        }
        if (ApplicationReporter.sReporter != null) {
            if (ApplicationReporter.sAppContext != null) {
                ApplicationReporter.sReporter.j(ApplicationReporter.sAppContext);
            }
        }
        c.k(false);
        return;
    }

    public void initializeService() {
        boolean var1 = g.d();
        if (var1) {
            long var2 = System.currentTimeMillis();
            if (var1 > 0) {
            }
        }
        c var3 = c.f("cxfileexplorer", 2831, "2.8.3-mod", "cxfileApi21-release", "", false);
        ApplicationReporter.sReporter = var3;
        var3.l("96SB");
        return;
    }
}
