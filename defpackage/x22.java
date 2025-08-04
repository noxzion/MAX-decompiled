package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class x22 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ y22 Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x22(y22 y22Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = y22Var;
        this.Z = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((x22) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new x22(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            i22 i22VarQ = this.Y.q();
            if (i22VarQ == null) {
                return jueVar;
            }
            ContextScope contextScopeA = n1g.a(this.b);
            List list = this.Z;
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(xs7.d(contextScopeA, null, new w22(it.next(), null, this.Y, i22VarQ, list), 3));
            }
            this.X = 1;
            if (lp.c(arrayList, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
