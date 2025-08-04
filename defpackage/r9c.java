package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class r9c implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t97 b;

    public /* synthetic */ r9c(int i, t97 t97Var) {
        this.a = i;
        this.b = t97Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        t97 t97Var = this.b;
        switch (this.a) {
            case 0:
                return (ScheduledExecutorService) ((x4a) t97Var.getValue()).n.getValue();
            case 1:
                return new k3d((cde) t97Var.getValue());
            case 2:
                lg7 lg7VarC = hwf.c();
                lg7VarC.add(f4d.X);
                lg7VarC.add(f4d.Y);
                lg7VarC.add(f4d.Z);
                if (((vqc) ((xzc) t97Var.getValue())).u()) {
                    lg7VarC.add(f4d.w0);
                }
                lg7VarC.add(f4d.c);
                return hwf.a(lg7VarC);
            case 3:
                return new y15((ScheduledExecutorService) ((x4a) t97Var.getValue()).n.getValue(), true);
            case 4:
                x4a x4aVar = (x4a) t97Var.getValue();
                x4aVar.getClass();
                k77 k77Var = x4a.p[3];
                ExecutorService executorServiceD = x4aVar.d(x4aVar.i);
                oid oidVar = cnc.a;
                return new y15(executorServiceD, false);
            case 5:
                return new y15((ScheduledExecutorService) ((x4a) t97Var.getValue()).l.getValue(), true);
            case 6:
                return new y15((ScheduledExecutorService) ((x4a) t97Var.getValue()).m.getValue(), true);
            case 7:
                x4a x4aVar2 = (x4a) t97Var.getValue();
                return new y15(x4aVar2.h(x4aVar2.e(0, "upload", 2, 5), "upload"), true);
            case 8:
                return ((x4a) t97Var.getValue()).f(5, "srvc-rqst");
            case 9:
                return ((x4a) t97Var.getValue()).g();
            case 10:
                return ((xr0) t97Var.getValue()).a(16384);
            case 11:
                return new dye((bec) t97Var.getValue());
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ((yya) t97Var.getValue()).get();
            default:
                w4 w4Var = ((kff) t97Var.getValue()).a;
                return new ckf(w4Var.d(tt0.class), w4Var.d(pae.class));
        }
    }
}
