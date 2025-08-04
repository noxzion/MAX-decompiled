package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i7 implements hm8 {
    public boolean A0;
    public boolean B0;
    public int C0;
    public int D0;
    public int E0;
    public boolean F0;
    public final SparseBooleanArray G0;
    public f7 H0;
    public f7 I0;
    public q36 J0;
    public g7 K0;
    public final lhd L0;
    public gm8 X;
    public final int Y;
    public final int Z;
    public final Context a;
    public Context b;
    public pl8 c;
    public final LayoutInflater o;
    public jm8 w0;
    public h7 x0;
    public Drawable y0;
    public boolean z0;

    public i7(Context context) {
        int i = asb.abc_action_menu_layout;
        int i2 = asb.abc_action_menu_item_layout;
        this.a = context;
        this.o = LayoutInflater.from(context);
        this.Y = i;
        this.Z = i2;
        this.G0 = new SparseBooleanArray();
        this.L0 = new lhd(1, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [im8] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(ul8 ul8Var, View view, ViewGroup viewGroup) {
        View actionView = ul8Var.getActionView();
        if (actionView == null || ul8Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof im8 ? (im8) view : (im8) this.o.inflate(this.Z, viewGroup, false);
            actionMenuItemView.d(ul8Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.w0);
            if (this.K0 == null) {
                this.K0 = new g7(this);
            }
            actionMenuItemView2.setPopupCallback(this.K0);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(ul8Var.R0 ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof k7)) {
            actionView.setLayoutParams(ActionMenuView.e(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hm8
    public final boolean b(w0e w0eVar) {
        boolean z;
        if (!w0eVar.hasVisibleItems()) {
            return false;
        }
        w0e w0eVar2 = w0eVar;
        while (true) {
            pl8 pl8Var = w0eVar2.O0;
            if (pl8Var == this.c) {
                break;
            }
            w0eVar2 = (w0e) pl8Var;
        }
        ViewGroup viewGroup = (ViewGroup) this.w0;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof im8) && ((im8) childAt).getItemData() == w0eVar2.P0) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        w0eVar.P0.getClass();
        int size = w0eVar.Y.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            MenuItem item = w0eVar.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        f7 f7Var = new f7(this, this.b, w0eVar, view);
        this.I0 = f7Var;
        f7Var.h = z;
        zl8 zl8Var = f7Var.j;
        if (zl8Var != null) {
            zl8Var.o(z);
        }
        f7 f7Var2 = this.I0;
        if (!f7Var2.b()) {
            if (f7Var2.f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            f7Var2.d(0, 0, false, false);
        }
        gm8 gm8Var = this.X;
        if (gm8Var != null) {
            gm8Var.x(w0eVar);
        }
        return true;
    }

    @Override // defpackage.hm8
    public final boolean c() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        pl8 pl8Var = this.c;
        if (pl8Var != null) {
            arrayListL = pl8Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = this.E0;
        int i3 = this.D0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.w0;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            ul8 ul8Var = (ul8) arrayListL.get(i4);
            int i7 = ul8Var.N0;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (this.F0 && ul8Var.R0) {
                i2 = 0;
            }
            i4++;
        }
        if (this.A0 && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.G0;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            ul8 ul8Var2 = (ul8) arrayListL.get(i9);
            int i11 = ul8Var2.N0;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = ul8Var2.b;
            if (z3) {
                View viewA = a(ul8Var2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                ul8Var2.g(z);
            } else if ((i11 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i12);
                boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                if (z5) {
                    View viewA2 = a(ul8Var2, null, viewGroup);
                    viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewA2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z5 &= i3 + i10 > 0;
                }
                if (z5 && i12 != 0) {
                    sparseBooleanArray.put(i12, true);
                } else if (z4) {
                    sparseBooleanArray.put(i12, false);
                    for (int i13 = 0; i13 < i9; i13++) {
                        ul8 ul8Var3 = (ul8) arrayListL.get(i13);
                        if (ul8Var3.b == i12) {
                            if (ul8Var3.f()) {
                                i8++;
                            }
                            ul8Var3.g(false);
                        }
                    }
                }
                if (z5) {
                    i8--;
                }
                ul8Var2.g(z5);
            } else {
                ul8Var2.g(false);
                i9++;
                i = 2;
                z = true;
            }
            i9++;
            i = 2;
            z = true;
        }
        return z;
    }

    @Override // defpackage.hm8
    public final boolean d(ul8 ul8Var) {
        return false;
    }

    @Override // defpackage.hm8
    public final void e(gm8 gm8Var) {
        this.X = gm8Var;
    }

    @Override // defpackage.hm8
    public final void f(pl8 pl8Var, boolean z) {
        g();
        f7 f7Var = this.I0;
        if (f7Var != null && f7Var.b()) {
            f7Var.j.dismiss();
        }
        gm8 gm8Var = this.X;
        if (gm8Var != null) {
            gm8Var.f(pl8Var, z);
        }
    }

    public final boolean g() {
        Object obj;
        q36 q36Var = this.J0;
        if (q36Var != null && (obj = this.w0) != null) {
            ((View) obj).removeCallbacks(q36Var);
            this.J0 = null;
            return true;
        }
        f7 f7Var = this.H0;
        if (f7Var == null) {
            return false;
        }
        if (f7Var.b()) {
            f7Var.j.dismiss();
        }
        return true;
    }

    @Override // defpackage.hm8
    public final boolean h(ul8 ul8Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hm8
    public final void i() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.w0;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            pl8 pl8Var = this.c;
            if (pl8Var != null) {
                pl8Var.i();
                ArrayList arrayListL = this.c.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    ul8 ul8Var = (ul8) arrayListL.get(i2);
                    if (ul8Var.f()) {
                        View childAt = viewGroup.getChildAt(i);
                        ul8 itemData = childAt instanceof im8 ? ((im8) childAt).getItemData() : null;
                        View viewA = a(ul8Var, childAt, viewGroup);
                        if (ul8Var != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.w0).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.x0) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.w0).requestLayout();
        pl8 pl8Var2 = this.c;
        if (pl8Var2 != null) {
            pl8Var2.i();
            ArrayList arrayList2 = pl8Var2.x0;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                o7 o7Var = ((ul8) arrayList2.get(i3)).P0;
            }
        }
        pl8 pl8Var3 = this.c;
        if (pl8Var3 != null) {
            pl8Var3.i();
            arrayList = pl8Var3.y0;
        }
        if (this.A0 && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((ul8) arrayList.get(0)).R0;
            } else if (size3 > 0) {
                z = true;
            }
        }
        if (z) {
            if (this.x0 == null) {
                this.x0 = new h7(this, this.a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.x0.getParent();
            if (viewGroup3 != this.w0) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.x0);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.w0;
                h7 h7Var = this.x0;
                actionMenuView.getClass();
                k7 k7VarC = ActionMenuView.c();
                k7VarC.a = true;
                actionMenuView.addView(h7Var, k7VarC);
            }
        } else {
            h7 h7Var2 = this.x0;
            if (h7Var2 != null) {
                Object parent = h7Var2.getParent();
                Object obj = this.w0;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.x0);
                }
            }
        }
        ((ActionMenuView) this.w0).setOverflowReserved(this.A0);
    }

    public final boolean j() {
        f7 f7Var = this.H0;
        return f7Var != null && f7Var.b();
    }

    @Override // defpackage.hm8
    public final void k(Context context, pl8 pl8Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = pl8Var;
        Resources resources = context.getResources();
        if (!this.B0) {
            this.A0 = true;
        }
        int i = 2;
        this.C0 = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.E0 = i;
        int measuredWidth = this.C0;
        if (this.A0) {
            if (this.x0 == null) {
                h7 h7Var = new h7(this, this.a);
                this.x0 = h7Var;
                if (this.z0) {
                    h7Var.setImageDrawable(this.y0);
                    this.y0 = null;
                    this.z0 = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.x0.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.x0.getMeasuredWidth();
        } else {
            this.x0 = null;
        }
        this.D0 = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        pl8 pl8Var;
        if (!this.A0 || j() || (pl8Var = this.c) == null || this.w0 == null || this.J0 != null) {
            return false;
        }
        pl8Var.i();
        if (pl8Var.y0.isEmpty()) {
            return false;
        }
        q36 q36Var = new q36((Object) this, (Object) new f7(this, this.b, this.c, this.x0), false, 1);
        this.J0 = q36Var;
        ((View) this.w0).post(q36Var);
        return true;
    }
}
