// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.g$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

public final class g$e implements ActionMode$Callback {

    public final TextView X;
    public Class Y;
    public Method Z;
    public boolean n0;
    public boolean o0;
    public final ActionMode$Callback q;

    public g$e(ActionMode$Callback p0, TextView p1) {
        super();
        this.q = p0;
        this.X = p1;
        this.o0 = false;
        return;
    }

    public final boolean onActionItemClicked(ActionMode p0, MenuItem p1) {
        boolean var1 = this.q.onActionItemClicked(p0, p1);
        return var1;
    }

    public final boolean onCreateActionMode(ActionMode p0, Menu p1) {
        boolean var1 = this.q.onCreateActionMode(p0, p1);
        return var1;
    }

    public final void onDestroyActionMode(ActionMode p0) {
        this.q.onDestroyActionMode(p0);
        return;
    }

    public final boolean onPrepareActionMode(ActionMode p0, Menu p1) {
        Context var1 = this.X.getContext();
        PackageManager var2 = var1.getPackageManager();
        if (!this.o0) {
            this.o0 = true;
            Class var3 = Class.forName("com.android.internal.view.menu.MenuBuilder");
            this.Y = var3;
            new Class[1][0] = Integer.TYPE;
            Method var4 = var3.getDeclaredMethod("removeItemAt", new Class[1]);
            this.Z = var4;
            this.n0 = true;
            this.Y = null;
            this.Z = null;
            this.n0 = false;
        }
        if (this.n0) {
            boolean var5 = this.Y.isInstance(p1);
            if (var5) {
            } else {
                Class var6 = p1.getClass();
                new Class[1][0] = Integer.TYPE;
                Method var7 = var6.getDeclaredMethod("removeItemAt", new Class[1]);
            }
        }
        int var8 = p1.size();
        if ((var8 - 1) >= 0) {
            MenuItem var9 = p1.getItem((var8 - 1));
            Intent var10 = var9.getIntent();
            if (var10 != null) {
                Intent var11 = var9.getIntent();
                String var12 = var11.getAction();
                boolean var13 = "android.intent.action.PROCESS_TEXT".equals(var12);
                if (var13) {
                    Integer var14 = Integer.valueOf((var8 - 1));
                    new Object[1][0] = var14;
                    Object var15 = var7.invoke(p1, new Object[1]);
                }
            }
            continue;
        }
        ArrayList var16 = new ArrayList();
        if (!(var1 instanceof Activity)) {
        } else {
            Intent var17 = new Intent();
            Intent var18 = var17.setAction("android.intent.action.PROCESS_TEXT");
            Intent var19 = var18.setType("text/plain");
            List var20 = var2.queryIntentActivities(var19, 0);
            Iterator var21 = var20.iterator();
            boolean var22 = var21.hasNext();
            if (var22) {
                Object var23 = var21.next();
                String var24 = var1.getPackageName();
                boolean var25 = var24.equals(var23.activityInfo.packageName);
                if (var25) {
                } else {
                    if (!var23.activityInfo.exported) {
                        continue;
                    }
                    if (var23.activityInfo.permission != null) {
                        int var26 = var1.checkSelfPermission(var23.activityInfo.permission);
                        if (var26 != 0) { continue; }
                    }
                }
                boolean var27 = var16.add(var23);
                continue;
            }
        }
        int var28 = var16.size();
        if (0 < var28) {
            Object var29 = var16.get(0);
            CharSequence var30 = var29.loadLabel(var2);
            MenuItem var31 = p1.add(0, 0, (r9 + 0), var30);
            Intent var32 = new Intent();
            Intent var33 = var32.setAction("android.intent.action.PROCESS_TEXT");
            Intent var34 = var33.setType("text/plain");
            if ((this.X instanceof Editable)) {
                boolean var35 = this.X.onCheckIsTextEditor();
                if (var35) {
                    boolean var36 = this.X.isEnabled();
                    if (var36) {
                    } else {
                    }
                }
            }
            Intent var37 = var34.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", (0 ^ 1));
            Intent var38 = var37.setClassName(var29.activityInfo.packageName, var29.activityInfo.name);
            MenuItem var39 = var31.setIntent(var38);
            var39.setShowAsAction(1);
            continue;
        }
        boolean var40 = this.q.onPrepareActionMode(p0, p1);
        return var40;
    }
}
