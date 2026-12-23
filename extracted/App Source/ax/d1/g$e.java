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
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().o0 = 0;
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
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 32]
        }
        this.o0 = 1;
        Class var7 = Class.forName("com.android.internal.view.menu.MenuBuilder");
        this.Y = var7;
        array[idx] = Integer.TYPE;
        Method var10 = var7.getDeclaredMethod("removeItemAt", new Class[1]);
        this.Z = var10;
        this.n0 = 1;
        this.Y = 0;
        this.Z = 0;
        this.n0 = 0;
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 13]
        }
        boolean var19 = this.Y.isInstance(p1);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        Class var23 = p1.getClass();
        array[idx] = Integer.TYPE;
        Method var25 = var23.getDeclaredMethod("removeItemAt", new Class[1]);
        int var26 = p1.size();
        if (var26 < 0) {
            // jump to target [offset 40]
        }
        MenuItem var30 = p1.getItem(var26);
        Intent var31 = var30.getIntent();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 27]
        }
        Intent var35 = var30.getIntent();
        String var36 = var35.getAction();
        boolean var37 = "android.intent.action.PROCESS_TEXT".equals(var36);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 13]
        }
        Integer var41 = Integer.valueOf(var26);
        array[idx] = var41;
        Object var43 = var25.invoke(p1, new Object[1]);
        new ArrayList();
        if ((var1 instanceof Activity) != null && (var1 instanceof Activity) != 0) {
            // jump to target [offset 3]
        }
        new Intent();
        Intent var49 = new Intent().setAction(var41);
        Intent var50 = var49.setType("text/plain");
        List var51 = var2.queryIntentActivities(var50, 0);
        Iterator var52 = var51.iterator();
        boolean var53 = var52.hasNext();
        if (var53 == null || var53 == 0) {
            // jump to target [offset 44]
        }
        Object var57 = var52.next();
        String var58 = var1.getPackageName();
        boolean var59 = var58.equals(var57.activityInfo.packageName);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 3]
        }
        if (var57.activityInfo.exported != null && var57.activityInfo.exported != 0) {
            // jump to target [offset 3]
        }
        if (var57.activityInfo.permission == null || var57.activityInfo.permission == 0) {
            // jump to target [offset 8]
        }
        int var69 = var1.checkSelfPermission(var57.activityInfo.permission);
        if (var69 != null && var69 != 0) {
            // jump to target [offset -42]
        }
        boolean var73 = new ArrayList().add(var57);
        int var74 = new ArrayList().size();
        if (0 >= var74) {
            // jump to target [offset 77]
        }
        Object var78 = new ArrayList().get(0);
        CharSequence var79 = var78.loadLabel(var2);
        MenuItem var80 = p1.add(0, 0, var57, var79);
        new Intent();
        Intent var82 = new Intent().setAction(var41);
        Intent var83 = var82.setType("text/plain");
        if ((this.X instanceof Editable) == null || (this.X instanceof Editable) == 0) {
            // jump to target [offset 16]
        }
        boolean var87 = this.X.onCheckIsTextEditor();
        if (var87 == null || var87 == 0) {
            // jump to target [offset 10]
        }
        boolean var91 = this.X.isEnabled();
        if (var91 == null || var91 == 0) {
            // jump to target [offset 4]
        }
        Intent var95 = var83.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", 0);
        Intent var96 = var95.setClassName(var78.activityInfo.packageName, var78.activityInfo.name);
        MenuItem var97 = var80.setIntent(var96);
        var97.setShowAsAction(1);
        boolean var99 = this.q.onPrepareActionMode(p0, p1);
        return var99;
    }
}
