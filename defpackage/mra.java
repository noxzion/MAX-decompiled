package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mra extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ xra Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mra(xra xraVar, Continuation continuation) {
        super(2, continuation);
        this.Z = xraVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mra) n((Set) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mra mraVar = new mra(this.Z, continuation);
        mraVar.Y = obj;
        return mraVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Set set = (Set) this.Y;
            boolean zIsEmpty = set.isEmpty();
            xra xraVar = this.Z;
            if (zIsEmpty) {
                grd grdVar = xraVar.Z;
                iw4 iw4Var = iw4.a;
                grdVar.m(null, iw4Var);
                xraVar.x0.m(null, iw4Var);
            } else {
                ArrayList arrayList = new ArrayList(q23.H(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((aw2) ((bv2) xraVar.o.getValue())).m(((Number) it.next()).longValue()));
                }
                kf4 kf4Var = new kf4((pj5[]) o23.s0(arrayList).toArray(new pj5[0]), 3);
                lra lraVar = new lra(xraVar, null);
                this.X = 1;
                if (ez3.q(kf4Var, lraVar, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
