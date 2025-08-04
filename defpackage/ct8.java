package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ct8 implements Callable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long o;

    public ct8(et8 et8Var, long j, long j2, String str) {
        this.X = et8Var;
        this.c = j;
        this.o = j2;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                et8 et8Var = (et8) this.X;
                th thVar = et8Var.c;
                aec aecVar = et8Var.a;
                yz5 yz5VarF = thVar.f();
                yz5VarF.j(1, this.c);
                yz5VarF.j(2, this.o);
                String str = this.b;
                if (str == null) {
                    yz5VarF.W(3);
                } else {
                    yz5VarF.f(3, str);
                }
                try {
                    aecVar.c();
                    try {
                        yz5VarF.n();
                        aecVar.r();
                        thVar.u(yz5VarF);
                        return null;
                    } finally {
                        aecVar.l();
                    }
                } catch (Throwable th) {
                    thVar.u(yz5VarF);
                    throw th;
                }
            default:
                xff xffVar = (xff) this.X;
                tdc tdcVar = xffVar.d;
                aec aecVar2 = xffVar.a;
                yz5 yz5VarF2 = tdcVar.f();
                String str2 = this.b;
                if (str2 == null) {
                    yz5VarF2.W(1);
                } else {
                    yz5VarF2.f(1, str2);
                }
                yz5VarF2.j(2, this.c);
                yz5VarF2.j(3, this.o);
                try {
                    aecVar2.c();
                    try {
                        Integer numValueOf = Integer.valueOf(yz5VarF2.n());
                        aecVar2.r();
                        return numValueOf;
                    } finally {
                        aecVar2.l();
                    }
                } finally {
                    tdcVar.u(yz5VarF2);
                }
        }
    }

    public ct8(xff xffVar, String str, long j, long j2) {
        this.X = xffVar;
        this.b = str;
        this.c = j;
        this.o = j2;
    }
}
