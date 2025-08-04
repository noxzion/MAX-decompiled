package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mu6 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ bv6 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu6(bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.Z = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mu6 mu6Var = new mu6(this.Z, continuation);
        mu6Var.Y = obj;
        return mu6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        bv6 bv6Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.Y;
            this.Y = ou3Var;
            this.X = 1;
            obj = xs7.U(((n3a) bv6Var.c).b(), new eu6(bv6Var, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return o23.m0((Iterable) obj, new d15(2, bv6Var));
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(q23.H(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(xs7.d(ou3Var, ((n3a) bv6Var.c).b(), new lu6(bv6Var, (o46) it.next(), null), 2));
        }
        this.Y = null;
        this.X = 2;
        obj = lp.c(arrayList, this);
        if (obj == pu3Var) {
            return pu3Var;
        }
        return o23.m0((Iterable) obj, new d15(2, bv6Var));
    }
}
