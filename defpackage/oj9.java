package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class oj9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ rj9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj9(rj9 rj9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rj9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        oj9 oj9Var = (oj9) n((kwc) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        oj9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        oj9 oj9Var = new oj9(this.Y, continuation);
        oj9Var.X = obj;
        return oj9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kwc kwcVar = (kwc) this.X;
        jwc jwcVar = kwcVar.a;
        hwc hwcVar = jwcVar instanceof hwc ? (hwc) jwcVar : null;
        Long l = hwcVar != null ? new Long(hwcVar.c) : null;
        fxa fxaVar = kwcVar.b;
        dxa dxaVar = fxaVar instanceof dxa ? (dxa) fxaVar : null;
        Long l2 = dxaVar != null ? new Long(dxaVar.b) : null;
        if (l == null) {
            l = l2;
        }
        grd grdVar = this.Y.X;
        Iterable<mi9> iterable = (Iterable) grdVar.getValue();
        ArrayList arrayList = new ArrayList(q23.H(iterable, 10));
        for (mi9 mi9Var : iterable) {
            arrayList.add(mi9.y(mi9Var, l != null && mi9Var.a == l.longValue()));
        }
        grdVar.m(null, arrayList);
        return jue.a;
    }
}
