package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class fs1 implements tn1, au {
    public final /* synthetic */ int a;
    public final /* synthetic */ gs1 b;

    public /* synthetic */ fs1(gs1 gs1Var, int i) {
        this.a = i;
        this.b = gs1Var;
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        switch (this.a) {
            case 1:
                gs1 gs1Var = this.b;
                if (!gs1Var.f) {
                    return as6.c;
                }
                bp5 bp5Var = gs1Var.a.h;
                bp5Var.getClass();
                return hwf.f(new r34(27, bp5Var));
            default:
                ak0 ak0Var = new ak0(14);
                gs1 gs1Var2 = this.b;
                ScheduledExecutorService scheduledExecutorService = gs1Var2.e;
                long millis = TimeUnit.NANOSECONDS.toMillis(gs1.g);
                as1 as1Var = new as1(ak0Var);
                zq1 zq1Var = gs1Var2.a;
                zq1Var.p(as1Var);
                dr1 dr1Var = new dr1(zq1Var, 4, as1Var);
                vn1 vn1Var = as1Var.b;
                vn1Var.b.c(dr1Var, zq1Var.c);
                return hwf.f(new vd4(vn1Var, scheduledExecutorService, millis));
        }
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        this.b.a.j.a(sn1Var, true);
        return "TorchOn";
    }
}
