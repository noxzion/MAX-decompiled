package defpackage;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class yo5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ bp5 b;
    public final /* synthetic */ long c;

    public /* synthetic */ yo5(int i, long j, bp5 bp5Var) {
        this.a = i;
        this.b = bp5Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bp5 bp5Var = this.b;
                bp5Var.getClass();
                bp5Var.b.execute(new yo5(3, this.c, bp5Var));
                break;
            case 1:
                bp5 bp5Var2 = this.b;
                bp5Var2.getClass();
                bp5Var2.b.execute(new yo5(2, this.c, bp5Var2));
                break;
            case 2:
                bp5 bp5Var3 = this.b;
                if (this.c == bp5Var3.k) {
                    bp5Var3.b();
                    break;
                }
                break;
            default:
                bp5 bp5Var4 = this.b;
                if (this.c == bp5Var4.k) {
                    bp5Var4.m = false;
                    ScheduledFuture scheduledFuture = bp5Var4.j;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        bp5Var4.j = null;
                    }
                    sn1 sn1Var = bp5Var4.t;
                    if (sn1Var != null) {
                        sn1Var.b(new cp5(false));
                        bp5Var4.t = null;
                        break;
                    }
                }
                break;
        }
    }
}
