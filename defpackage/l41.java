package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l41 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ r41 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l41(r41 r41Var, Continuation continuation) {
        super(2, continuation);
        this.Y = r41Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        l41 l41Var = (l41) n((c41) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        l41Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l41 l41Var = new l41(this.Y, continuation);
        l41Var.X = obj;
        return l41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        Object objW;
        wx3.H(obj);
        c41 c41Var = (c41) this.X;
        r41 r41Var = this.Y;
        grd grdVar = r41Var.o;
        do {
            value = grdVar.getValue();
            Map map = (Map) value;
            if (hhd.f(c41Var, n31.a) || hhd.f(c41Var, m31.a)) {
                objW = iw4.a;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put(Integer.valueOf(c41Var.getPriority()), c41Var);
                objW = ju7.W(linkedHashMap);
            }
        } while (!grdVar.b(value, objW));
        if ((c41Var instanceof ndf) && ((ndf) c41Var).b != null) {
            xs7.E(r41Var.a, null, null, new m41(c41Var, r41Var, null), 3);
        }
        return jue.a;
    }
}
