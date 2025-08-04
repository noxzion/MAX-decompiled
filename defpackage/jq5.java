package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jq5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ rq5 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq5(rq5 rq5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rq5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jq5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jq5(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ep5 ep5Var = this.Y.E0;
            Iterable iterable = (Iterable) this.Y.C0.get();
            ArrayList arrayList = new ArrayList(q23.H(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(new Long(((i22) it.next()).b.a));
            }
            AbstractCollection abstractCollectionI = arrayList;
            abstractCollectionI = arrayList;
            if (this.Y.b != null && ep5Var != null) {
                abstractCollectionI = z3d.I(ep5Var.z0, arrayList);
            }
            ju3 ju3VarB = ((n3a) this.Y.o).b();
            iq5 iq5Var = new iq5(abstractCollectionI, this.Y, null);
            this.X = 1;
            obj = xs7.U(ju3VarB, iq5Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        taf.o(this.Y.B0, new tp5((List) obj));
        return jue.a;
    }
}
