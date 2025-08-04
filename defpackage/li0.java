package defpackage;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class li0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ni0 b;

    public /* synthetic */ li0(ni0 ni0Var, int i) {
        this.a = i;
        this.b = ni0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ni0 ni0Var = this.b;
                if (ni0Var.o > 0) {
                    SystemClock.uptimeMillis();
                }
                ni0Var.setVisibility(0);
                break;
            default:
                ni0 ni0Var2 = this.b;
                ((dn4) ni0Var2.getCurrentDrawable()).d(false, false, true);
                if ((ni0Var2.getProgressDrawable() == null || !ni0Var2.getProgressDrawable().isVisible()) && (ni0Var2.getIndeterminateDrawable() == null || !ni0Var2.getIndeterminateDrawable().isVisible())) {
                    ni0Var2.setVisibility(4);
                }
                ni0Var2.getClass();
                break;
        }
    }
}
