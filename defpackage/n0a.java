package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public final class n0a extends LinearLayout implements mhe {
    public static final gk9 b;
    public static final /* synthetic */ k77[] c;
    public final yj a;

    static {
        hc9 hc9Var = new hc9(n0a.class, "isBlurEnabled", "isBlurEnabled()Ljava/lang/Boolean;");
        m7c.a.getClass();
        c = new k77[]{hc9Var};
        b = new gk9(14);
    }

    public n0a(Context context) {
        super(context, null);
        this.a = new yj(18, this);
        setOrientation(0);
        setElevation(16.0f * dh4.c().getDisplayMetrics().density);
    }

    public final void a(pda pdaVar, Boolean bool) {
        Context context = getContext();
        nd0 nd0VarB = pdaVar.b();
        Boolean bool2 = Boolean.TRUE;
        Drawable drawableA = x87.a(context, nd0VarB.g, 2.0f, hhd.f(bool, bool2));
        if (!hhd.f(bool, bool2)) {
            drawableA.setAlpha(255);
        }
        setBackground(drawableA);
    }

    public final int getSelectedItemId() {
        u1 u1Var = new u1(4, this);
        while (u1Var.hasNext()) {
            View view = (View) u1Var.next();
            if (view.isSelected()) {
                Object objE = hhd.E(view, wqb.tag_tab_item);
                m0a m0aVar = objE instanceof m0a ? (m0a) objE : null;
                if (m0aVar != null) {
                    return m0aVar.c;
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qy6 qy6VarF = nsf.f(this, getRootWindowInsets()).a.f(2);
        int i3 = 0;
        while (true) {
            if (!(i3 < getChildCount())) {
                float f = 8;
                setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), getPaddingBottom());
                b.getClass();
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingTop() + getPaddingBottom() + gk9.e(this), 1073741824));
                return;
            }
            int i4 = i3 + 1;
            View childAt = getChildAt(i3);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = a24.X((qy6VarF.d > 0 ? 4 : 12) * dh4.c().getDisplayMetrics().density);
            childAt.setLayoutParams(layoutParams2);
            i3 = i4;
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        k77 k77Var = c[0];
        a(pdaVar, (Boolean) this.a.b);
        int i = 0;
        while (true) {
            if (!(i < getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ((sp0) childAt).w();
            i = i2;
        }
    }

    public final void setBlurEnabled(Boolean bool) {
        this.a.o1(this, c[0], bool);
    }
}
