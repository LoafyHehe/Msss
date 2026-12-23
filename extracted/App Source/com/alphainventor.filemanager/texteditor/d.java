// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.content.Intent;
import android.view.ActionMode;
import android.view.Menu;
import ax.cn.d;
import ax.cn.k0;
import ax.eo.b;
import ax.go.a1;
import ax.k.a;
import ax.k.c;
import ax.n.e;

final class d extends a1 {

    private final e M0;
    private final c N0;
    private long O0;
    private long P0;
    private int Q0;
    private int R0;
    private final b S0;
    private ActionMode T0;
    private final ActionMode$Callback U0;

    public d(e p0, b p1) {
        super(p1);
        this.Q0 = -1;
        d$c var1 = new d$c(this, null);
        this.U0 = var1;
        this.M0 = p0;
        this.S0 = p1;
        b var2 = new b(this);
        i0 var3 = p1.n2(d.class, var2);
        Object var4 = new Object();
        c var5 = new c(this, p1);
        c var6 = p0.registerForActivityResult(var4, var5);
        this.N0 = var6;
        return;
    }

    public static void N(d p0, d p1, k0 p2) {
        p0.X(p1, p2);
        return;
    }

    public static void O(d p0, b p1, a p2) {
        p0.Y(p1, p2);
        return;
    }

    public static boolean P(d p0) {
        boolean var1 = p0.W();
        return var1;
    }

    public static void Q(d p0, Menu p1) {
        p0.V(p1);
        return;
    }

    public static b R(d p0) {
        return p0.S0;
    }

    public static void S(d p0, Intent p1) {
        p0.Z(p1);
        return;
    }

    public static ActionMode T(d p0) {
        return p0.T0;
    }

    public static ActionMode U(d p0, ActionMode p1) {
        p0.T0 = p1;
        return p1;
    }

    private void V(Menu p0) {
        if (Build$VERSION.SDK_INT < 23) {
        } else {
            Intent var1 = new Intent("android.intent.action.PROCESS_TEXT");
            Intent var2 = var1.setType("text/plain");
            PackageManager var3 = this.M0.getPackageManager();
            List var4 = var3.queryIntentActivities(var2, 0);
            Iterator var5 = var4.iterator();
            boolean var6 = var5.hasNext();
            if (var6) {
                Object var7 = var5.next();
                if (var7.activityInfo == null) {
                    continue;
                }
                String var8 = this.M0.getPackageName();
                boolean var9 = var8.equals(var7.activityInfo.packageName);
                if (!var9) {
                    if (!var7.activityInfo.exported) { continue; }
                    if (var7.activityInfo.permission != null) {
                        int var10 = b.a(this.M0, var7.activityInfo.permission);
                        if (var10 != 0) {
                            continue;
                        }
                    }
                }
                Intent var11 = new Intent(var2);
                Intent var12 = var11.setClassName(var7.activityInfo.packageName, var7.activityInfo.name);
                CharSequence var13 = var7.loadLabel(var3);
                MenuItem var14 = p0.add(1, 0, 10, var13);
                MenuItem var15 = var14.setIntent(var12);
                var15.setShowAsAction(1);
                continue;
            }
        }
        return;
    }

    private boolean W() {
        l var1 = this.S0.getCursor();
        boolean var2 = var1.p();
        if (!var2) {
            boolean var3 = this.S0.Y0();
            if (var3) {
                boolean var4 = this.S0.E0();
                if (var4) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    private void X(d p0, k0 p1) {
        this.O0 = (this.O0 + 1L);
        return;
    }

    private void Y(b p0, a p1) {
        this.Q0 = -1;
        if (this.Q0 >= 0) {
            if (p1.q == -1) {
                if (p1.X != null) {
                    boolean var1 = p0.Y0();
                    if (var1) {
                        if (!var1) {
                            l var2 = p0.getCursor();
                            int var3 = var2.g();
                            if (var3 == this.Q0) {
                                l var4 = p0.getCursor();
                                int var5 = var4.l();
                                if (var5 == this.R0) { break; }
                                CharSequence var6 = p1.X.getCharSequenceExtra("android.intent.extra.PROCESS_TEXT");
                                if (var6 == null) { break; }
                                String var7 = var6.toString();
                                p0.J(var7, false, false);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private void Z(Intent p0) {
        l var1 = this.S0.getCursor();
        int var2 = var1.g();
        l var3 = this.S0.getCursor();
        int var4 = var3.l();
        if (var2 != var4) {
            if ((var4 - var2) > 100000) {
            } else {
                boolean var5 = this.S0.Y0();
                if (var5) {
                } else {
                }
                this.Q0 = -1;
                this.R0 = var4;
                this.P0 = this.O0;
                Intent var6 = new Intent(p0);
                g var7 = this.S0.getText();
                CharSequence var8 = var7.subSequence(var2, var4);
                String var9 = var8.toString();
                Intent var10 = var6.putExtra("android.intent.extra.PROCESS_TEXT", var9);
                boolean var11 = this.S0.Y0();
                Intent var12 = var10.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", (var11 ^ var11));
                this.d();
                this.N0.a(var12);
                return;
                this.Q0 = -1;
                Toast var13 = Toast.makeText(this.M0, 2131951934, 0);
                var13.show();
            }
        }
        return;
    }

    public void A() {
        boolean var1 = this.isEnabled();
        if (var1) {
            boolean var2 = this.S0.hasFocus();
            if (var2) {
                boolean var3 = this.S0.e1();
                if (!var3) {
                    a var4 = this.S0.getSnippetController();
                    boolean var5 = var4.i();
                    if (var5) {
                    } else {
                        boolean var6 = this.W();
                        if (!var6) {
                            this.d();
                            return;
                        }
                        if (this.T0 == null) {
                            if (Build$VERSION.SDK_INT >= 23) {
                                ActionMode var7 = d$b.a(this.S0, this.U0);
                                this.T0 = var7;
                                return;
                            }
                            ActionMode var8 = this.S0.startActionMode(this.U0);
                            this.T0 = var8;
                            return;
                        }
                        this.T0.invalidate();
                        if (this.T0 != null) {
                            if (Build$VERSION.SDK_INT >= 23) {
                                d$b.b(this.T0);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public void d() {
        if (this.T0 != null) {
            this.T0 = null;
            this.T0.finish();
        }
        return;
    }

    public boolean k() {
        if (this.T0 != null) {
            return true;
        }
        return false;
    }

    public void s() {
        this.A();
        return;
    }
}
