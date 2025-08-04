package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class l9f implements View.OnAttachStateChangeListener {
    public lv1 X;
    public no0 Y;
    public boolean a;
    public boolean b;
    public boolean c;
    public int o;

    public static View a(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() == 0) {
            return viewGroup;
        }
        View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
        return childAt instanceof ViewGroup ? a((ViewGroup) childAt) : childAt;
    }

    public final void b() {
        if (!this.a || !this.b || this.c || this.o == 3) {
            return;
        }
        this.o = 3;
        this.X.s();
    }

    public final void c(boolean z) {
        boolean z2 = this.o == 2;
        if (z) {
            this.o = 2;
        } else {
            this.o = 1;
        }
        lv1 lv1Var = this.X;
        if (!z2 || z) {
            lv1Var.v(z);
        } else {
            lv1Var.B();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.a) {
            return;
        }
        this.a = true;
        bae baeVar = new bae(3, this);
        if (!(view instanceof ViewGroup)) {
            this.b = true;
            b();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() == 0) {
            this.b = true;
            b();
        } else {
            this.Y = new no0(this, baeVar);
            a(viewGroup).addOnAttachStateChangeListener(this.Y);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.a = false;
        if (this.b) {
            this.b = false;
            c(false);
        }
    }
}
