package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ma5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ma5(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                na5 na5Var = (na5) this.c;
                th thVar = na5Var.X;
                aec aecVar = na5Var.a;
                yz5 yz5VarF = thVar.f();
                yz5VarF.j(1, this.b);
                try {
                    aecVar.c();
                    try {
                        Integer numValueOf = Integer.valueOf(yz5VarF.n());
                        aecVar.r();
                        return numValueOf;
                    } finally {
                        aecVar.l();
                    }
                } finally {
                    thVar.u(yz5VarF);
                }
            case 1:
                xp9 xp9Var = (xp9) this.c;
                yv8 yv8Var = xp9Var.o;
                aec aecVar2 = xp9Var.a;
                yz5 yz5VarF2 = yv8Var.f();
                yz5VarF2.j(1, this.b);
                try {
                    aecVar2.c();
                    try {
                        yz5VarF2.n();
                        aecVar2.r();
                        yv8Var.u(yz5VarF2);
                        return jue.a;
                    } finally {
                        aecVar2.l();
                    }
                } catch (Throwable th) {
                    yv8Var.u(yz5VarF2);
                    throw th;
                }
            case 2:
                ur9 ur9Var = (ur9) this.c;
                yv8 yv8Var2 = ur9Var.c;
                aec aecVar3 = ur9Var.a;
                yz5 yz5VarF3 = yv8Var2.f();
                yz5VarF3.j(1, this.b);
                try {
                    aecVar3.c();
                    try {
                        Integer numValueOf2 = Integer.valueOf(yz5VarF3.n());
                        aecVar3.r();
                        return numValueOf2;
                    } finally {
                        aecVar3.l();
                    }
                } finally {
                    yv8Var2.u(yz5VarF3);
                }
            case 3:
                udc udcVar = (udc) this.c;
                yv8 yv8Var3 = udcVar.j;
                aec aecVar4 = udcVar.a;
                yz5 yz5VarF4 = yv8Var3.f();
                yz5VarF4.j(1, this.b);
                try {
                    aecVar4.c();
                    try {
                        yz5VarF4.n();
                        aecVar4.r();
                        yv8Var3.u(yz5VarF4);
                        return jue.a;
                    } finally {
                        aecVar4.l();
                    }
                } catch (Throwable th2) {
                    yv8Var3.u(yz5VarF4);
                    throw th2;
                }
            default:
                yxe yxeVar = (yxe) this.c;
                tdc tdcVar = yxeVar.d;
                aec aecVar5 = yxeVar.a;
                yz5 yz5VarF5 = tdcVar.f();
                yz5VarF5.j(1, this.b);
                try {
                    aecVar5.c();
                    try {
                        yz5VarF5.n();
                        aecVar5.r();
                        tdcVar.u(yz5VarF5);
                        return null;
                    } finally {
                        aecVar5.l();
                    }
                } catch (Throwable th3) {
                    tdcVar.u(yz5VarF5);
                    throw th3;
                }
        }
    }
}
