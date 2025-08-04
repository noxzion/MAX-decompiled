package defpackage;

import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public abstract class sw5 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public rw5 X;
    public rw5 Y;
    public boolean Z;
    public final float a;
    public final int b;
    public final int c;
    public final View o;
    public int w0;
    public final int[] x0 = new int[2];

    public sw5(View view) {
        this.o = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.b = tapTimeout;
        this.c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        rw5 rw5Var = this.Y;
        View view = this.o;
        if (rw5Var != null) {
            view.removeCallbacks(rw5Var);
        }
        rw5 rw5Var2 = this.X;
        if (rw5Var2 != null) {
            view.removeCallbacks(rw5Var2);
        }
    }

    public abstract ped b();

    public abstract boolean c();

    public boolean d() {
        ped pedVarB = b();
        if (pedVarB == null || !pedVarB.a()) {
            return true;
        }
        pedVarB.dismiss();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw5.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.Z = false;
        this.w0 = -1;
        rw5 rw5Var = this.X;
        if (rw5Var != null) {
            this.o.removeCallbacks(rw5Var);
        }
    }
}
