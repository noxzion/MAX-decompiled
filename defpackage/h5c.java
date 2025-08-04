package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h5c extends taf {
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final y4c b;
    public final Boolean c;
    public final po1 o;
    public final t0c w0;
    public final v11 x0;
    public final l05 y0;

    public h5c(y4c y4cVar, Boolean bool, po1 po1Var, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        Object value;
        e5c e5cVar;
        this.b = y4cVar;
        this.c = bool;
        this.o = po1Var;
        this.X = t97Var;
        this.Y = t97Var2;
        this.Z = t97Var3;
        Continuation continuation = null;
        grd grdVarA = hrd.a(null);
        this.w0 = new t0c(grdVarA);
        this.x0 = new v11(ez3.d0(ez3.z(new v11(po1Var.e(), po1Var.f(), new f5c(this, continuation, 0), 4)), this.a, ucd.a, yh1.g), ((doc) ((boc) t97Var2.getValue())).z0, new c3(this, continuation, 29), 4);
        this.y0 = new l05(0);
        do {
            value = grdVarA.getValue();
            int iOrdinal = this.b.ordinal();
            if (iOrdinal != 0) {
                u0a u0aVar = u0a.b;
                if (iOrdinal == 1) {
                    e5cVar = new e5c(new hge(r1a.t1), new hge(r1a.s1), new d5c(o1a.h1, new hge(r1a.q1), u0a.a), new d5c(o1a.i1, new hge(r1a.r1), u0aVar), mge.a, false);
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    hge hgeVar = new hge(r1a.p1);
                    d5c d5cVar = new d5c(o1a.a1, new hge(r1a.n1), u0aVar);
                    d5c d5cVar2 = new d5c(o1a.Z0, new hge(r1a.o1), u0aVar);
                    String str = ((k11) ((x11) this.o.f).k.getValue()).b;
                    e5cVar = new e5c(hgeVar, null, d5cVar, d5cVar2, new lge(str == null ? "" : str), true);
                }
            } else {
                e5cVar = null;
            }
        } while (!grdVarA.b(value, e5cVar));
        if (this.b == y4c.b) {
            ez3.N(new ck5(new u09(((doc) ((boc) this.Y.getValue())).Z, 23), new c5c(this, null), 5), this.a);
        }
    }
}
