package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class pp1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ rp1 b;

    public /* synthetic */ pp1(rp1 rp1Var, int i) {
        this.a = i;
        this.b = rp1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                rp1 rp1Var = this.b;
                rp1Var.getClass();
                rp1Var.c = new qp1();
                new File(((mg5) rp1Var.E0).b(), "call_history_state").delete();
                break;
            case 1:
                rp1 rp1Var2 = this.b;
                rp1Var2.e();
                if (rp1Var2.Z == 0) {
                    boolean z3 = rp1Var2.c.b != 0;
                    udd.q("rp1", "sync: from: " + rp1Var2.c.b + " forward: " + z3);
                    gy9 gy9Var = (gy9) rp1Var2.A0;
                    rp1Var2.Z = gy9.v(gy9Var, new j2f(((j2b) gy9Var.z()).a.n(), rp1Var2.c.b, z3));
                    break;
                }
                break;
            case 2:
                Iterator it = this.b.Y.iterator();
                while (it.hasNext()) {
                    w61 w61Var = (w61) it.next();
                    udd.q("CallHistoryPageViewModel", "loaded history for type=" + w61Var.b);
                    w61Var.t();
                }
                break;
            case 3:
                rp1 rp1Var3 = this.b;
                rp1Var3.F0.d(rp1Var3);
                break;
            case 4:
                rp1 rp1Var4 = this.b;
                rp1Var4.F0.f(rp1Var4);
                break;
            default:
                rp1 rp1Var5 = this.b;
                if (!rp1Var5.a) {
                    rp1Var5.e();
                    if (rp1Var5.c.a.a != 0 || rp1Var5.c.a.b != 0 || !rp1Var5.c.X) {
                        ArrayList arrayListM = rp1Var5.B0.m(rp1Var5.c.a.a, rp1Var5.c.a.b);
                        udd.q("rp1", "loadInitial: loaded from db: " + arrayListM.size() + " messages");
                        rp1Var5.b(rp1Var5.o.size(), arrayListM);
                        rp1Var5.a = true;
                        rp1Var5.b = arrayListM.isEmpty();
                        rp1Var5.f();
                        if (rp1Var5.c.o) {
                            rp1Var5.g(new t50(rp1Var5, z ? 1 : 0, 5));
                            break;
                        }
                    } else {
                        rp1Var5.g(new pp1(rp1Var5, z2 ? 1 : 0));
                        break;
                    }
                }
                break;
        }
    }
}
