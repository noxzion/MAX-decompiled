package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class uff implements Callable {
    public final /* synthetic */ xff X;
    public final /* synthetic */ boolean a = true;
    public final /* synthetic */ boolean b = true;
    public final /* synthetic */ long c;
    public final /* synthetic */ long o;

    public uff(xff xffVar, long j, long j2) {
        this.X = xffVar;
        this.c = j;
        this.o = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        xff xffVar = this.X;
        tdc tdcVar = xffVar.e;
        aec aecVar = xffVar.a;
        yz5 yz5VarF = tdcVar.f();
        yz5VarF.j(1, this.a ? 1L : 0L);
        yz5VarF.j(2, this.b ? 1L : 0L);
        yz5VarF.j(3, this.c);
        yz5VarF.j(4, this.o);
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
            tdcVar.u(yz5VarF);
        }
    }
}
