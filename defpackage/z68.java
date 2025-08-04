package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import one.me.keyboardmedia.MediaKeyboardWidget;

/* loaded from: classes.dex */
public final class z68 {
    public static final /* synthetic */ k77[] m;
    public final sgc a;
    public final View b;
    public final View c;
    public final s16 d;
    public final boolean e;
    public final yb7 f;
    public boolean g;
    public final s16 h;
    public AnimatorSet i;
    public final e3 j = hwf.t();
    public final int k = a24.X(100 * dh4.c().getDisplayMetrics().density);
    public boolean l;

    static {
        hc9 hc9Var = new hc9(z68.class, "keyboardObserverJob", "getKeyboardObserverJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        m = new k77[]{hc9Var};
    }

    public z68(sgc sgcVar, az1 az1Var, View view, s16 s16Var, boolean z, yb7 yb7Var, boolean z2, s16 s16Var2) {
        this.a = sgcVar;
        this.b = az1Var;
        this.c = view;
        this.d = s16Var;
        this.e = z;
        this.f = yb7Var;
        this.g = z2;
        this.h = s16Var2;
    }

    public final void a() {
        k77[] k77VarArr = m;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.j;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
        sgc sgcVar = this.a;
        if (sgcVar.n()) {
            sgcVar.C();
        }
    }

    public final ValueAnimator b(int i) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.c.getPaddingBottom(), i);
        valueAnimatorOfInt.addUpdateListener(new w68(this, 0));
        return valueAnimatorOfInt;
    }

    public final int c() {
        int i = e87.a;
        return e87.a(this.b.getContext());
    }

    public final MediaKeyboardWidget d() {
        vgc vgcVar = (vgc) o23.X(this.a.e());
        rr3 rr3Var = vgcVar != null ? vgcVar.a : null;
        if (rr3Var instanceof MediaKeyboardWidget) {
            return (MediaKeyboardWidget) rr3Var;
        }
        return null;
    }

    public final void e(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.a.n()) {
            boolean z2 = this.e;
            View view = this.b;
            if (!z2) {
                view.setTranslationY(view.getHeight());
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
                View view2 = this.c;
                view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), i);
                this.l = false;
                a();
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getTranslationY(), view.getHeight());
            AnimatorSet animatorSet = this.i;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            if (z) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                animatorSet2.playTogether(b(marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0), objectAnimatorOfFloat);
            } else {
                animatorSet2.play(objectAnimatorOfFloat);
            }
            animatorSet2.setDuration(200L);
            animatorSet2.addListener(new fh(animatorSet2, new v68(this, 1), 0));
            animatorSet2.start();
            this.i = animatorSet2;
        }
    }

    public final void f() {
        this.l = true;
        boolean z = this.e;
        View view = this.c;
        View view2 = this.b;
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, view2.getTranslationY(), 0.0f);
            int iC = c();
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i = iC + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            boolean z2 = view.getPaddingBottom() != i;
            AnimatorSet animatorSet = this.i;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            if (z2) {
                animatorSet2.playTogether(b(i), objectAnimatorOfFloat);
            } else {
                animatorSet2.play(objectAnimatorOfFloat);
            }
            animatorSet2.setDuration(200L);
            animatorSet2.addListener(new fh(animatorSet2, new v68(this, 0), 1));
            animatorSet2.start();
            this.i = animatorSet2;
        } else {
            int i2 = e87.a;
            boolean zB = e87.b(e87.c);
            d87 d87Var = (d87) this.d.invoke();
            if (d87Var != null) {
                d87Var.m();
            }
            if (zB) {
                eaf.l(view, new ff(view, this));
            } else {
                int iC2 = c();
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                int i3 = iC2 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
                boolean z3 = view.getPaddingBottom() != i3;
                view2.setTranslationY(0.0f);
                if (z3) {
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i3);
                }
            }
        }
        grd grdVar = e87.f;
        pj5 ik5Var = new ik5(grdVar, 24);
        if (((Boolean) grdVar.getValue()).booleanValue()) {
            ik5Var = new nl5(ik5Var, 0);
        }
        this.j.o1(this, m[0], e07.B(new ck5(ik5Var, new y68(this, null), 5), this.f));
    }
}
