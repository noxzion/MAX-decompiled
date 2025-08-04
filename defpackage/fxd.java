package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fxd extends l5e implements i26 {
    public final /* synthetic */ gxd X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxd(gxd gxdVar, long j, int i, Continuation continuation) {
        super(2, continuation);
        this.X = gxdVar;
        this.Y = j;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fxd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fxd(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object next;
        wx3.H(obj);
        gxd gxdVar = this.X;
        Iterator it = ((Iterable) gxdVar.X.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            dtc dtcVar = (dtc) next;
            if ((dtcVar instanceof btc) && ((btc) dtcVar).a == this.Y) {
                break;
            }
        }
        btc btcVar = next instanceof btc ? (btc) next : null;
        jue jueVar = jue.a;
        if (btcVar == null) {
            return jueVar;
        }
        int i = rca.k;
        l05 l05Var = gxdVar.Z;
        String str = btcVar.X;
        int i2 = this.Z;
        if (i2 == i) {
            taf.o(l05Var, new l6d(str));
        } else if (i2 == rca.l) {
            taf.o(l05Var, new m6d(str));
        } else if (i2 == rca.i) {
            hhd.q(gxdVar.b, str);
            p6d p6dVar = hhd.y() ? new p6d(phc.u, new hge(sca.g)) : null;
            if (p6dVar != null) {
                taf.o(l05Var, p6dVar);
            }
        } else if (i2 == rca.j) {
            gxdVar.C0 = Long.valueOf(btcVar.a);
            taf.o(l05Var, new n6d(new hge(sca.k), new hge(sca.j), p23.B(new kc3(rca.b, new hge(sca.h), 1, false), new kc3(rca.a, new hge(sca.i), 2, false))));
        }
        return jueVar;
    }
}
