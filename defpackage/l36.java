package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final /* synthetic */ class l36 implements Callable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ l36(sn1 sn1Var, ch7 ch7Var, long j) {
        this.c = sn1Var;
        this.o = ch7Var;
        this.b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        p10 p10Var;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((sn1) this.c).d(new TimeoutException("Future[" + ((ch7) this.o) + "] is not done within " + this.b + " ms.")));
            default:
                nec necVar = (nec) this.c;
                cw8 cw8VarD = necVar.d();
                long j = this.b;
                jp8 jp8VarC = cw8VarD.c(j);
                int iM = 0;
                if (jp8VarC == null) {
                    return 0;
                }
                jj7 jj7Var = jp8VarC.m;
                if (jj7Var != null) {
                    p10Var = jj7Var.I();
                } else {
                    p10Var = new p10();
                    p10Var.a = hw4.a;
                }
                int iB = p10Var.b() + (p10Var.b != null ? 1 : 0);
                ((of3) this.o).accept(p10Var);
                int iB2 = p10Var.b() + (p10Var.b == null ? 0 : 1);
                if (iB > 0 || iB2 > 0) {
                    jj7 jj7VarC = p10Var.c();
                    iM = necVar.d().m(new eve(j, jj7VarC, fu7.c(jj7VarC)));
                }
                return Integer.valueOf(iM);
        }
    }

    public /* synthetic */ l36(nec necVar, long j, of3 of3Var) {
        this.c = necVar;
        this.b = j;
        this.o = of3Var;
    }
}
