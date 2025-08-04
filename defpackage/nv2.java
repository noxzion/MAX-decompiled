package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final /* synthetic */ class nv2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;

    public /* synthetic */ nv2(Object obj, long j, int i) {
        this.a = i;
        this.b = obj;
        this.c = j;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                t52 t52VarL = ((aw2) this.b).l();
                long j = this.c;
                i22 i22VarE = t52VarL.E(j);
                if (i22VarE != null && (i22VarE.A() || i22VarE.O())) {
                    return i22VarE;
                }
                return t52VarL.b(n62.a, Collections.singletonList(Long.valueOf(j)), null, null);
            case 1:
                return ((aw2) this.b).l().y(this.c);
            default:
                long j2 = this.c;
                xdc xdcVar = (xdc) this.b;
                yp2 yp2VarC = xdcVar.c();
                aec aecVar = yp2VarC.a;
                aecVar.c();
                try {
                    yp2.c(yp2VarC, j2);
                    aecVar.r();
                    aecVar.l();
                    ((cw8) xdcVar.d.getValue()).e(j2);
                    pkc pkcVar = (pkc) xdcVar.c.getValue();
                    aec aecVar2 = pkcVar.a;
                    aecVar2.b();
                    tdc tdcVar = pkcVar.c;
                    yz5 yz5VarF = tdcVar.f();
                    yz5VarF.j(1, j2);
                    try {
                        aecVar2.c();
                        try {
                            yz5VarF.n();
                            aecVar2.r();
                            tdcVar.u(yz5VarF);
                            return jue.a;
                        } finally {
                            aecVar2.l();
                        }
                    } catch (Throwable th) {
                        tdcVar.u(yz5VarF);
                        throw th;
                    }
                } catch (Throwable th2) {
                    aecVar.l();
                    throw th2;
                }
        }
    }
}
