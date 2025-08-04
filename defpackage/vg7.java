package defpackage;

/* loaded from: classes.dex */
public final class vg7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xg7 b;

    public /* synthetic */ vg7(xg7 xg7Var, int i) {
        this.a = i;
        this.b = xg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yo4 yo4Var = this.b.c;
                if (yo4Var != null) {
                    yo4Var.setListSelectionHidden(true);
                    yo4Var.requestLayout();
                    break;
                }
                break;
            default:
                xg7 xg7Var = this.b;
                yo4 yo4Var2 = xg7Var.c;
                if (yo4Var2 != null && yo4Var2.isAttachedToWindow() && xg7Var.c.getCount() > xg7Var.c.getChildCount() && xg7Var.c.getChildCount() <= xg7Var.B0) {
                    xg7Var.O0.setInputMethodMode(2);
                    xg7Var.g();
                    break;
                }
                break;
        }
    }
}
