package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class zv8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ cw8 o;

    public /* synthetic */ zv8(cw8 cw8Var, long j, long j2, int i) {
        this.a = i;
        this.o = cw8Var;
        this.b = j;
        this.c = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                cw8 cw8Var = this.o;
                yv8 yv8Var = cw8Var.q;
                aecVar = cw8Var.a;
                yz5 yz5VarF = yv8Var.f();
                yz5VarF.j(1, this.b);
                yz5VarF.j(2, this.c);
                try {
                    aecVar.c();
                    try {
                        yz5VarF.n();
                        aecVar.r();
                        yv8Var.u(yz5VarF);
                        return jue.a;
                    } finally {
                    }
                } catch (Throwable th) {
                    yv8Var.u(yz5VarF);
                    throw th;
                }
            default:
                cw8 cw8Var2 = this.o;
                yv8 yv8Var2 = cw8Var2.r;
                aecVar = cw8Var2.a;
                yz5 yz5VarF2 = yv8Var2.f();
                yz5VarF2.j(1, this.b);
                yz5VarF2.j(2, this.c);
                try {
                    aecVar.c();
                    try {
                        yz5VarF2.n();
                        aecVar.r();
                        yv8Var2.u(yz5VarF2);
                        return jue.a;
                    } finally {
                    }
                } catch (Throwable th2) {
                    yv8Var2.u(yz5VarF2);
                    throw th2;
                }
        }
    }
}
