package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final class px9 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public static final Handler Y = new Handler(Looper.getMainLooper());
    public boolean X;
    public final View a;
    public final boolean b;
    public final s16 c;
    public ViewTreeObserver o;

    public px9(View view, boolean z, z65 z65Var) {
        this.a = view;
        this.b = z;
        this.c = z65Var;
        this.o = view.getViewTreeObserver();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean z = true;
        if (!this.X) {
            boolean zBooleanValue = ((Boolean) this.c.invoke()).booleanValue();
            if (zBooleanValue || this.b) {
                this.X = true;
                Y.post(new eq6(19, this));
            }
            z = zBooleanValue;
        }
        if (!z) {
            udd.H("OneShotOnPreDrawListener", "skipping frame", null);
        }
        return z;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.o = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.o.isAlive();
        View view2 = this.a;
        if (zIsAlive) {
            this.o.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
