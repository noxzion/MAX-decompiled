package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class rra extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ xra Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rra(xra xraVar, Continuation continuation) {
        super(2, continuation);
        this.Z = xraVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rra) n((wia) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rra rraVar = new rra(this.Z, continuation);
        rraVar.Y = obj;
        return rraVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        xra xraVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            wia wiaVar = (wia) this.Y;
            String str2 = (String) wiaVar.a;
            List list = (List) wiaVar.b;
            if (h0e.c0(str2)) {
                xraVar.D0.m(null, xra.J0);
                return jue.a;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((prc) obj2).a == 1) {
                    arrayList.add(obj2);
                }
            }
            ContextScope contextScopeA = n1g.a(this.b);
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(xs7.d(contextScopeA, null, new qra(it.next(), null, xraVar), 3));
            }
            this.Y = str2;
            this.X = 1;
            obj = lp.c(arrayList2, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.Y;
            wx3.H(obj);
        }
        xraVar.D0.m(null, new tra(str, (List) obj));
        return jue.a;
    }
}
