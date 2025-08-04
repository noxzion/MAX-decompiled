package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class pl8 implements Menu {
    public static final int[] N0 = {1, 4, 5, 3, 2, 0};
    public CharSequence B0;
    public Drawable C0;
    public View D0;
    public ul8 K0;
    public boolean M0;
    public nl8 X;
    public final ArrayList Y;
    public final ArrayList Z;
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean o;
    public boolean w0;
    public final ArrayList x0;
    public final ArrayList y0;
    public boolean z0;
    public int A0 = 0;
    public boolean E0 = false;
    public boolean F0 = false;
    public boolean G0 = false;
    public boolean H0 = false;
    public final ArrayList I0 = new ArrayList();
    public final CopyOnWriteArrayList J0 = new CopyOnWriteArrayList();
    public boolean L0 = false;

    public pl8(Context context) {
        boolean z = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.w0 = true;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = true;
        if (resources.getConfiguration().keyboard != 1 && gaf.b(ViewConfiguration.get(context))) {
            z = true;
        }
        this.o = z;
    }

    public final ul8 a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i6 = (N0[i5] << 16) | (65535 & i3);
        ul8 ul8Var = new ul8(this, i, i2, i3, i6, charSequence, this.A0);
        ArrayList arrayList = this.Y;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i4 = 0;
                break;
            }
            if (((ul8) arrayList.get(size)).o <= i6) {
                i4 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i4, ul8Var);
        p(true);
        return ul8Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            ul8 ul8VarA = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            ul8VarA.setIcon(resolveInfo.loadIcon(packageManager));
            ul8VarA.Z = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = ul8VarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(hm8 hm8Var, Context context) {
        this.J0.add(new WeakReference(hm8Var));
        hm8Var.k(context, this);
        this.z0 = true;
    }

    public final void c(boolean z) {
        if (this.H0) {
            return;
        }
        this.H0 = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.J0;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            hm8 hm8Var = (hm8) weakReference.get();
            if (hm8Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                hm8Var.f(this, z);
            }
        }
        this.H0 = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        ul8 ul8Var = this.K0;
        if (ul8Var != null) {
            d(ul8Var);
        }
        this.Y.clear();
        p(true);
    }

    public final void clearHeader() {
        this.C0 = null;
        this.B0 = null;
        this.D0 = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(ul8 ul8Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.J0;
        boolean zD = false;
        if (!copyOnWriteArrayList.isEmpty() && this.K0 == ul8Var) {
            w();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                hm8 hm8Var = (hm8) weakReference.get();
                if (hm8Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zD = hm8Var.d(ul8Var);
                    if (zD) {
                        break;
                    }
                }
            }
            v();
            if (zD) {
                this.K0 = null;
            }
        }
        return zD;
    }

    public boolean e(pl8 pl8Var, MenuItem menuItem) {
        nl8 nl8Var = this.X;
        return nl8Var != null && nl8Var.d(pl8Var, menuItem);
    }

    public boolean f(ul8 ul8Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.J0;
        boolean zH = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            hm8 hm8Var = (hm8) weakReference.get();
            if (hm8Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zH = hm8Var.h(ul8Var);
                if (zH) {
                    break;
                }
            }
        }
        v();
        if (zH) {
            this.K0 = ul8Var;
        }
        return zH;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ul8 ul8Var = (ul8) arrayList.get(i2);
            if (ul8Var.a == i) {
                return ul8Var;
            }
            if (ul8Var.hasSubMenu() && (menuItemFindItem = ul8Var.D0.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final ul8 g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.I0;
        arrayList.clear();
        h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (ul8) arrayList.get(0);
        }
        boolean zN = n();
        for (int i2 = 0; i2 < size; i2++) {
            ul8 ul8Var = (ul8) arrayList.get(i2);
            char c = zN ? ul8Var.y0 : ul8Var.w0;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zN && c == '\b' && i == 67))) {
                return ul8Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.Y.get(i);
    }

    public final void h(List list, int i, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.Y;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ul8 ul8Var = (ul8) arrayList.get(i2);
                if (ul8Var.hasSubMenu()) {
                    ul8Var.D0.h(list, i, keyEvent);
                }
                char c = zN ? ul8Var.y0 : ul8Var.w0;
                if ((modifiers & 69647) == ((zN ? ul8Var.z0 : ul8Var.x0) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zN && c == '\b' && i == 67)) && ul8Var.isEnabled()) {
                        list.add(ul8Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.M0) {
            return true;
        }
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ul8) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.z0) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.J0;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean zC = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                hm8 hm8Var = (hm8) weakReference.get();
                if (hm8Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zC |= hm8Var.c();
                }
            }
            ArrayList arrayList = this.x0;
            ArrayList arrayList2 = this.y0;
            if (zC) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i = 0; i < size; i++) {
                    ul8 ul8Var = (ul8) arrayListL.get(i);
                    if (ul8Var.f()) {
                        arrayList.add(ul8Var);
                    } else {
                        arrayList2.add(ul8Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.z0 = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return g(i, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public pl8 k() {
        return this;
    }

    public final ArrayList l() {
        boolean z = this.w0;
        ArrayList arrayList = this.Z;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.Y;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ul8 ul8Var = (ul8) arrayList2.get(i);
            if (ul8Var.isVisible()) {
                arrayList.add(ul8Var);
            }
        }
        this.w0 = false;
        this.z0 = true;
        return arrayList;
    }

    public boolean m() {
        return this.L0;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        return this.o;
    }

    public final void p(boolean z) {
        if (this.E0) {
            this.F0 = true;
            if (z) {
                this.G0 = true;
                return;
            }
            return;
        }
        if (z) {
            this.w0 = true;
            this.z0 = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.J0;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            hm8 hm8Var = (hm8) weakReference.get();
            if (hm8Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                hm8Var.i();
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        ul8 ul8VarG = g(i, keyEvent);
        boolean zQ = ul8VarG != null ? q(ul8VarG, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q(android.view.MenuItem r7, defpackage.hm8 r8, int r9) {
        /*
            r6 = this;
            ul8 r7 = (defpackage.ul8) r7
            r0 = 0
            if (r7 == 0) goto Lc4
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto Ld
            goto Lc4
        Ld:
            android.view.MenuItem$OnMenuItemClickListener r1 = r7.E0
            r2 = 1
            if (r1 == 0) goto L1a
            boolean r1 = r1.onMenuItemClick(r7)
            if (r1 == 0) goto L1a
        L18:
            r1 = r2
            goto L39
        L1a:
            pl8 r1 = r7.C0
            boolean r3 = r1.e(r1, r7)
            if (r3 == 0) goto L23
            goto L18
        L23:
            android.content.Intent r3 = r7.Z
            if (r3 == 0) goto L2d
            android.content.Context r1 = r1.a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L18
        L2d:
            o7 r1 = r7.P0
            if (r1 == 0) goto L38
            boolean r1 = r1.e()
            if (r1 == 0) goto L38
            goto L18
        L38:
            r1 = r0
        L39:
            o7 r3 = r7.P0
            if (r3 == 0) goto L45
            boolean r4 = r3.a()
            if (r4 == 0) goto L45
            r4 = r2
            goto L46
        L45:
            r4 = r0
        L46:
            boolean r5 = r7.e()
            if (r5 == 0) goto L58
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto Lc3
            r6.c(r2)
            goto Lc3
        L58:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L69
            if (r4 == 0) goto L61
            goto L69
        L61:
            r7 = r9 & 1
            if (r7 != 0) goto Lc3
            r6.c(r2)
            goto Lc3
        L69:
            r9 = r9 & 4
            if (r9 != 0) goto L70
            r6.c(r0)
        L70:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L84
            w0e r9 = new w0e
            android.content.Context r5 = r6.a
            r9.<init>(r5, r6, r7)
            r7.D0 = r9
            java.lang.CharSequence r5 = r7.X
            r9.setHeaderTitle(r5)
        L84:
            w0e r7 = r7.D0
            if (r4 == 0) goto L8b
            r3.f(r7)
        L8b:
            java.util.concurrent.CopyOnWriteArrayList r9 = r6.J0
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L94
            goto Lbd
        L94:
            if (r8 == 0) goto L9a
            boolean r0 = r8.b(r7)
        L9a:
            java.util.Iterator r8 = r9.iterator()
        L9e:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto Lbd
            java.lang.Object r3 = r8.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            hm8 r4 = (defpackage.hm8) r4
            if (r4 != 0) goto Lb6
            r9.remove(r3)
            goto L9e
        Lb6:
            if (r0 != 0) goto L9e
            boolean r0 = r4.b(r7)
            goto L9e
        Lbd:
            r1 = r1 | r0
            if (r1 != 0) goto Lc3
            r6.c(r2)
        Lc3:
            return r1
        Lc4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl8.q(android.view.MenuItem, hm8, int):boolean");
    }

    public final void r(hm8 hm8Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.J0;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            hm8 hm8Var2 = (hm8) weakReference.get();
            if (hm8Var2 == null || hm8Var2 == hm8Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((ul8) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((ul8) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = this.Y;
                    if (i3 < arrayList2.size()) {
                        arrayList2.remove(i3);
                    }
                }
                i2 = i4;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((ul8) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            ArrayList arrayList2 = this.Y;
            if (i2 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i2);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((w0e) item.getSubMenu()).s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ul8 ul8Var = (ul8) arrayList.get(i2);
            if (ul8Var.b == i) {
                ul8Var.M0 = (ul8Var.M0 & (-5)) | (z2 ? 4 : 0);
                ul8Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.L0 = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ul8 ul8Var = (ul8) arrayList.get(i2);
            if (ul8Var.b == i) {
                ul8Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ul8 ul8Var = (ul8) arrayList.get(i2);
            if (ul8Var.b == i) {
                int i3 = ul8Var.M0;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                ul8Var.M0 = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.Y.size();
    }

    public final void t(Bundle bundle) {
        int size = this.Y.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((w0e) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.D0 = view;
            this.B0 = null;
            this.C0 = null;
        } else {
            if (i > 0) {
                this.B0 = this.b.getText(i);
            } else if (charSequence != null) {
                this.B0 = charSequence;
            }
            if (i2 > 0) {
                this.C0 = gq3.b(this.a, i2);
            } else if (drawable != null) {
                this.C0 = drawable;
            }
            this.D0 = null;
        }
        p(false);
    }

    public final void v() {
        this.E0 = false;
        if (this.F0) {
            this.F0 = false;
            p(this.G0);
        }
    }

    public final void w() {
        if (this.E0) {
            return;
        }
        this.E0 = true;
        this.F0 = false;
        this.G0 = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        ul8 ul8VarA = a(i, i2, i3, charSequence);
        w0e w0eVar = new w0e(this.a, this, ul8VarA);
        ul8VarA.D0 = w0eVar;
        w0eVar.setHeaderTitle(ul8VarA.X);
        return w0eVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }
}
