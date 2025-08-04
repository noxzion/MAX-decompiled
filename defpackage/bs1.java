package defpackage;

import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class bs1 implements tn1, au {
    public final /* synthetic */ int a;
    public final /* synthetic */ es1 b;

    public /* synthetic */ bs1(es1 es1Var, int i) {
        this.a = i;
        this.b = es1Var;
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        switch (this.a) {
            case 1:
                bp5 bp5Var = this.b.a.h;
                return zq1.t(bp5Var.a.e, 5) != 5 ? as6.c : hwf.f(new eb4(bp5Var, true, 1));
            case 2:
                es1 es1Var = this.b;
                es1Var.getClass();
                return hwf.f(new bs1(es1Var, 0));
            case 3:
                bp5 bp5Var2 = this.b.a.h;
                bp5Var2.getClass();
                return hwf.f(new r34(27, bp5Var2));
            default:
                ak0 ak0Var = new ak0(13);
                es1 es1Var2 = this.b;
                ScheduledExecutorService scheduledExecutorService = es1Var2.c;
                long millis = TimeUnit.NANOSECONDS.toMillis(es1.f);
                as1 as1Var = new as1(ak0Var);
                zq1 zq1Var = es1Var2.a;
                zq1Var.p(as1Var);
                dr1 dr1Var = new dr1(zq1Var, 4, as1Var);
                vn1 vn1Var = as1Var.b;
                vn1Var.b.c(dr1Var, zq1Var.c);
                return hwf.f(new vd4(vn1Var, scheduledExecutorService, millis));
        }
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        es1 es1Var = this.b;
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = (TorchFlashRequiredFor3aUpdateQuirk) es1Var.e.b;
        boolean z = false;
        if (torchFlashRequiredFor3aUpdateQuirk != null) {
            if (!(zq1.t(torchFlashRequiredFor3aUpdateQuirk.a, 5) == 5)) {
                z = true;
            }
        }
        if (!z) {
            sn1Var.b(null);
            return "EnableTorchInternal";
        }
        es1Var.a.r(true);
        sn1Var.b(null);
        return "EnableTorchInternal";
    }
}
