package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class gr1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ul7 b;

    public /* synthetic */ gr1(ul7 ul7Var, int i) {
        this.a = i;
        this.b = ul7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ul7 ul7Var = this.b;
                if (!((AtomicBoolean) ul7Var.b).getAndSet(true)) {
                    ((lr1) ((nu7) ul7Var.c).b).c.execute(new gr1(ul7Var, 1));
                    break;
                }
                break;
            default:
                ul7 ul7Var2 = this.b;
                if (((lr1) ((nu7) ul7Var2.c).b).W0 == 8) {
                    ((lr1) ((nu7) ul7Var2.c).b).toString();
                    ((lr1) ((nu7) ul7Var2.c).b).F(7);
                    ((lr1) ((nu7) ul7Var2.c).b).w0.b();
                    break;
                } else {
                    lr1 lr1Var = (lr1) ((nu7) ul7Var2.c).b;
                    int i = lr1Var.W0;
                    lr1Var.toString();
                    break;
                }
        }
    }
}
