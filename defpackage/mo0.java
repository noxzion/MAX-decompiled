package defpackage;

import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final /* synthetic */ class mo0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mo0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.a) {
            case 0:
                ((oo0) this.b).c();
                break;
            default:
                i55 i55Var = (i55) this.b;
                if (!i55Var.B0 && i55Var.getMeasuredWidth() > 0) {
                    i55Var.b(i55Var.getMeasuredWidth());
                    i55Var.B0 = true;
                    i55Var.requestLayout();
                }
                if (i55Var.B0) {
                    i55Var.getViewTreeObserver().removeOnPreDrawListener(i55Var.F0);
                    i55Var.F0 = null;
                    break;
                }
                break;
        }
        return true;
    }
}
