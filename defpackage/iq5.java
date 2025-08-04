package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class iq5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Collection Y;
    public final /* synthetic */ rq5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq5(AbstractCollection abstractCollection, rq5 rq5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = abstractCollection;
        this.Z = rq5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((iq5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new iq5((AbstractCollection) this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ContextScope contextScopeA = n1g.a(this.b);
            Collection collection = this.Y;
            ArrayList arrayList = new ArrayList(q23.H(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(xs7.d(contextScopeA, null, new hq5(it.next(), null, this.Z), 3));
            }
            this.X = 1;
            obj = lp.c(arrayList, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return o23.T((Iterable) obj);
    }
}
