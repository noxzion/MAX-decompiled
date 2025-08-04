package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class dx1 extends zl8 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int Q0 = asb.abc_cascading_menu_item_layout;
    public View D0;
    public View E0;
    public int F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public int J0;
    public boolean L0;
    public gm8 M0;
    public ViewTreeObserver N0;
    public PopupWindow.OnDismissListener O0;
    public boolean P0;
    public final int X;
    public final boolean Y;
    public final Handler Z;
    public final Context b;
    public final int c;
    public final int o;
    public final ArrayList w0 = new ArrayList();
    public final ArrayList x0 = new ArrayList();
    public final tn y0 = new tn(2, this);
    public final ck z0 = new ck(1, this);
    public final za6 A0 = new za6(this);
    public int B0 = 0;
    public int C0 = 0;
    public boolean K0 = false;

    public dx1(Context context, View view, int i, int i2, boolean z) {
        this.b = context;
        this.D0 = view;
        this.o = i;
        this.X = i2;
        this.Y = z;
        this.F0 = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(anb.abc_config_prefDialogWidth));
        this.Z = new Handler();
    }

    @Override // defpackage.ped
    public final boolean a() {
        ArrayList arrayList = this.x0;
        return arrayList.size() > 0 && ((cx1) arrayList.get(0)).a.O0.isShowing();
    }

    @Override // defpackage.hm8
    public final boolean b(w0e w0eVar) {
        Iterator it = this.x0.iterator();
        while (it.hasNext()) {
            cx1 cx1Var = (cx1) it.next();
            if (w0eVar == cx1Var.b) {
                cx1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!w0eVar.hasVisibleItems()) {
            return false;
        }
        l(w0eVar);
        gm8 gm8Var = this.M0;
        if (gm8Var != null) {
            gm8Var.x(w0eVar);
        }
        return true;
    }

    @Override // defpackage.hm8
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ped
    public final void dismiss() {
        ArrayList arrayList = this.x0;
        int size = arrayList.size();
        if (size > 0) {
            cx1[] cx1VarArr = (cx1[]) arrayList.toArray(new cx1[size]);
            for (int i = size - 1; i >= 0; i--) {
                cx1 cx1Var = cx1VarArr[i];
                if (cx1Var.a.O0.isShowing()) {
                    cx1Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.hm8
    public final void e(gm8 gm8Var) {
        this.M0 = gm8Var;
    }

    @Override // defpackage.hm8
    public final void f(pl8 pl8Var, boolean z) {
        ArrayList arrayList = this.x0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (pl8Var == ((cx1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((cx1) arrayList.get(i2)).b.c(false);
        }
        cx1 cx1Var = (cx1) arrayList.remove(i);
        cx1Var.b.r(this);
        boolean z2 = this.P0;
        fm8 fm8Var = cx1Var.a;
        if (z2) {
            cm8.b(fm8Var.O0, null);
            fm8Var.O0.setAnimationStyle(0);
        }
        fm8Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.F0 = ((cx1) arrayList.get(size2 - 1)).c;
        } else {
            this.F0 = this.D0.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((cx1) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        gm8 gm8Var = this.M0;
        if (gm8Var != null) {
            gm8Var.f(pl8Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.N0;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.N0.removeGlobalOnLayoutListener(this.y0);
            }
            this.N0 = null;
        }
        this.E0.removeOnAttachStateChangeListener(this.z0);
        this.O0.onDismiss();
    }

    @Override // defpackage.ped
    public final void g() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.w0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((pl8) it.next());
        }
        arrayList.clear();
        View view = this.D0;
        this.E0 = view;
        if (view != null) {
            boolean z = this.N0 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.N0 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.y0);
            }
            this.E0.addOnAttachStateChangeListener(this.z0);
        }
    }

    @Override // defpackage.hm8
    public final void i() {
        Iterator it = this.x0.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((cx1) it.next()).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ml8) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.ped
    public final yo4 j() {
        ArrayList arrayList = this.x0;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((cx1) rf0.e(arrayList, 1)).a.c;
    }

    @Override // defpackage.zl8
    public final void l(pl8 pl8Var) {
        pl8Var.b(this, this.b);
        if (a()) {
            v(pl8Var);
        } else {
            this.w0.add(pl8Var);
        }
    }

    @Override // defpackage.zl8
    public final void n(View view) {
        if (this.D0 != view) {
            this.D0 = view;
            this.C0 = Gravity.getAbsoluteGravity(this.B0, view.getLayoutDirection());
        }
    }

    @Override // defpackage.zl8
    public final void o(boolean z) {
        this.K0 = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        cx1 cx1Var;
        ArrayList arrayList = this.x0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                cx1Var = null;
                break;
            }
            cx1Var = (cx1) arrayList.get(i);
            if (!cx1Var.a.O0.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (cx1Var != null) {
            cx1Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.zl8
    public final void p(int i) {
        if (this.B0 != i) {
            this.B0 = i;
            this.C0 = Gravity.getAbsoluteGravity(i, this.D0.getLayoutDirection());
        }
    }

    @Override // defpackage.zl8
    public final void q(int i) {
        this.G0 = true;
        this.I0 = i;
    }

    @Override // defpackage.zl8
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.O0 = onDismissListener;
    }

    @Override // defpackage.zl8
    public final void s(boolean z) {
        this.L0 = z;
    }

    @Override // defpackage.zl8
    public final void t(int i) {
        this.H0 = true;
        this.J0 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(defpackage.pl8 r17) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx1.v(pl8):void");
    }
}
