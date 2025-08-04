package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b71 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ e71 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b71(e71 e71Var, Continuation continuation) {
        super(2, continuation);
        this.Y = e71Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        b71 b71Var = (b71) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        b71Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b71 b71Var = new b71(this.Y, continuation);
        b71Var.X = ((Boolean) obj).booleanValue();
        return b71Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        List list;
        Object value;
        wx3.H(obj);
        if (this.X) {
            list = hw4.a;
        } else {
            pz4 pz4Var = g71.Y;
            ArrayList arrayList = new ArrayList(q23.H(pz4Var, 10));
            u1 u1Var = new u1(0, pz4Var);
            while (u1Var.hasNext()) {
                g71 g71Var = (g71) u1Var.next();
                arrayList.add(new h71(g71Var.ordinal(), g71Var.a, g71Var));
            }
            list = arrayList;
        }
        e71 e71Var = this.Y;
        grd grdVar = e71Var.x0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, sp1.a((sp1) value, list, ((Boolean) e71Var.Y.getValue()).booleanValue(), false, 4)));
        return jue.a;
    }
}
