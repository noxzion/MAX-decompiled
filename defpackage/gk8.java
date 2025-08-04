package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gk8 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pk8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk8(pk8 pk8Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pk8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gk8) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gk8 gk8Var = new gk8(this.Z, continuation);
        gk8Var.Y = obj;
        return gk8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pk8 pk8Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            List list = (List) this.Y;
            zb9 zb9Var = new zb9(list.size());
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                pk8Var = this.Z;
                if (!zHasNext) {
                    break;
                }
                tf3 tf3Var = (tf3) it.next();
                ira iraVarA = !zb9Var.a(tf3Var.n()) ? null : ((mta) pk8Var.e.getValue()).a(tf3Var, false);
                if (iraVarA != null) {
                    arrayList.add(iraVarA);
                }
            }
            ((kn3) pk8Var.c.getValue()).c(arrayList, new xz6(14));
            hcd hcdVar = pk8Var.l;
            this.X = 1;
            if (hcdVar.a(arrayList, this) == pu3Var) {
                return pu3Var;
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
