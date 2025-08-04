package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rle implements hm8 {
    public pl8 a;
    public ul8 b;
    public final /* synthetic */ Toolbar c;

    public rle(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // defpackage.hm8
    public final boolean b(w0e w0eVar) {
        return false;
    }

    @Override // defpackage.hm8
    public final boolean c() {
        return false;
    }

    @Override // defpackage.hm8
    public final boolean d(ul8 ul8Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.A0;
        if (callback instanceof i23) {
            ((i23) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.A0);
        toolbar.removeView(toolbar.z0);
        toolbar.A0 = null;
        ArrayList arrayList = toolbar.W0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        ul8Var.R0 = false;
        ul8Var.C0.p(false);
        toolbar.x();
        return true;
    }

    @Override // defpackage.hm8
    public final void f(pl8 pl8Var, boolean z) {
    }

    @Override // defpackage.hm8
    public final boolean h(ul8 ul8Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.z0.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.z0);
            }
            toolbar.addView(toolbar.z0);
        }
        View actionView = ul8Var.getActionView();
        toolbar.A0 = actionView;
        this.b = ul8Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.A0);
            }
            sle sleVarH = Toolbar.h();
            sleVarH.a = (toolbar.F0 & 112) | 8388611;
            sleVarH.b = 2;
            toolbar.A0.setLayoutParams(sleVarH);
            toolbar.addView(toolbar.A0);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((sle) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.W0.add(childAt);
            }
        }
        toolbar.requestLayout();
        ul8Var.R0 = true;
        ul8Var.C0.p(false);
        KeyEvent.Callback callback = toolbar.A0;
        if (callback instanceof i23) {
            ((i23) callback).onActionViewExpanded();
        }
        toolbar.x();
        return true;
    }

    @Override // defpackage.hm8
    public final void i() {
        if (this.b != null) {
            pl8 pl8Var = this.a;
            if (pl8Var != null) {
                int size = pl8Var.Y.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            d(this.b);
        }
    }

    @Override // defpackage.hm8
    public final void k(Context context, pl8 pl8Var) {
        ul8 ul8Var;
        pl8 pl8Var2 = this.a;
        if (pl8Var2 != null && (ul8Var = this.b) != null) {
            pl8Var2.d(ul8Var);
        }
        this.a = pl8Var;
    }
}
