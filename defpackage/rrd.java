package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public class rrd {
    public final View a;
    public final sy6 b;
    public final u16 c;
    public final int d;
    public nsf e;
    public int f;
    public boolean g;
    public final Rect h;
    public final Rect i;

    public /* synthetic */ rrd(View view, sy6 sy6Var, u16 u16Var) {
        this(view, sy6Var, u16Var, 7);
    }

    public final void a(qy6 qy6Var, up0 up0Var) {
        int iMax = Math.max(qy6Var.d, this.f);
        int iT = hr1.t(up0Var.a);
        if (iT != 0) {
            View view = this.a;
            if (iT == 1) {
                view.setTranslationY(-iMax);
                return;
            }
            if (iT == 2) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.h.bottom + iMax);
                return;
            }
            if (iT == 3) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), iMax);
                return;
            }
            if (iT != 4) {
                throw new NoWhenBranchMatchedException();
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = this.i.bottom + iMax;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public void b(nsf nsfVar, up0 up0Var) {
        a(nsfVar.a.f(this.d), up0Var);
    }

    public void c(nsf nsfVar) {
        sy6 sy6Var = this.b;
        int i = sy6Var.a;
        if (i != 0) {
            qy6 qy6VarF = nsfVar.a.f(this.d);
            int iT = hr1.t(i);
            if (iT != 0) {
                int i2 = qy6VarF.b;
                View view = this.a;
                if (iT == 1) {
                    view.setTranslationY(i2);
                } else if (iT == 2) {
                    view.setPadding(view.getPaddingLeft(), this.h.top + i2, view.getPaddingRight(), view.getPaddingBottom());
                } else if (iT == 3) {
                    view.setPadding(view.getPaddingLeft(), i2, view.getPaddingRight(), view.getPaddingBottom());
                } else {
                    if (iT != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = this.i.top + i2;
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }
        up0 up0Var = sy6Var.b;
        if (up0Var != null) {
            b(nsfVar, up0Var);
        }
        u16 u16Var = this.c;
        if (u16Var != null) {
            u16Var.invoke(nsfVar);
        }
    }

    public nsf d(nsf nsfVar) {
        return nsfVar;
    }

    public void e() {
        this.g = false;
    }

    public rrd(View view, sy6 sy6Var, u16 u16Var, int i) {
        this.a = view;
        this.b = sy6Var;
        this.c = u16Var;
        this.d = i;
        sic sicVar = new sic(12, this);
        this.h = new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        this.i = marginLayoutParams != null ? new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin) : new Rect(0, 0, 0, 0);
        WeakHashMap weakHashMap = eaf.a;
        t9f.u(view, sicVar);
        if (view.isAttachedToWindow()) {
            r9f.c(view);
            ty6.a.a(this);
        }
        view.addOnAttachStateChangeListener(new ck(9, this));
    }
}
