package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class pdc implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ udc b;

    public /* synthetic */ pdc(udc udcVar, int i) {
        this.a = i;
        this.b = udcVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                udc udcVar = this.b;
                yv8 yv8Var = udcVar.d;
                aecVar = udcVar.a;
                yz5 yz5VarF = yv8Var.f();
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
                udc udcVar2 = this.b;
                tdc tdcVar = udcVar2.h;
                aecVar = udcVar2.a;
                yz5 yz5VarF2 = tdcVar.f();
                try {
                    aecVar.c();
                    try {
                        yz5VarF2.n();
                        aecVar.r();
                        tdcVar.u(yz5VarF2);
                        return jue.a;
                    } finally {
                    }
                } catch (Throwable th2) {
                    tdcVar.u(yz5VarF2);
                    throw th2;
                }
        }
    }
}
