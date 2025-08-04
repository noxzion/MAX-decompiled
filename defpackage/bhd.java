package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class bhd extends wr3 implements View.OnAttachStateChangeListener {
    public final boolean X;
    public boolean Y;
    public ViewGroup Z;
    public boolean o;
    public ur3 w0;

    public bhd() {
        this(true);
    }

    @Override // defpackage.wr3
    public final void a() {
        ur3 ur3Var = this.w0;
        if (ur3Var != null) {
            ur3Var.q();
        }
        this.w0 = null;
        ViewGroup viewGroup = this.Z;
        if (viewGroup != null) {
            viewGroup.removeOnAttachStateChangeListener(this);
        }
        this.Z = null;
    }

    @Override // defpackage.wr3
    public final wr3 b() {
        return new bhd(this.o);
    }

    @Override // defpackage.wr3
    public final boolean d() {
        return this.o;
    }

    @Override // defpackage.wr3
    public final boolean e() {
        return this.X;
    }

    @Override // defpackage.wr3
    public final void f(wr3 wr3Var, rr3 rr3Var) {
        this.Y = true;
    }

    @Override // defpackage.wr3
    public final void g(ViewGroup viewGroup, View view, View view2, boolean z, ur3 ur3Var) {
        if (this.Y) {
            return;
        }
        if (view != null && (!z || this.o)) {
            viewGroup.removeView(view);
        }
        if (view2 != null && view2.getParent() == null) {
            viewGroup.addView(view2);
        }
        if (viewGroup.getWindowToken() != null) {
            ur3Var.q();
            return;
        }
        this.w0 = ur3Var;
        this.Z = viewGroup;
        viewGroup.addOnAttachStateChangeListener(this);
    }

    @Override // defpackage.wr3
    public final void h(Bundle bundle) {
        this.o = bundle.getBoolean("SimpleSwapChangeHandler.removesFromViewOnPush");
    }

    @Override // defpackage.wr3
    public final void i(Bundle bundle) {
        bundle.putBoolean("SimpleSwapChangeHandler.removesFromViewOnPush", this.o);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        ur3 ur3Var = this.w0;
        if (ur3Var != null) {
            ur3Var.q();
        }
        this.w0 = null;
        ViewGroup viewGroup = this.Z;
        if (viewGroup != null) {
            viewGroup.removeOnAttachStateChangeListener(this);
        }
        this.Z = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    public bhd(boolean z) {
        this.o = z;
        this.X = true;
    }
}
