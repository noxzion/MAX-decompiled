package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lra extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ xra Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lra(xra xraVar, Continuation continuation) {
        super(2, continuation);
        this.Y = xraVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lra lraVar = (lra) n((Map) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lraVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lra lraVar = new lra(this.Y, continuation);
        lraVar.X = obj;
        return lraVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Map map = (Map) this.X;
        this.Y.Z.setValue(map);
        grd grdVar = this.Y.x0;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ju7.S(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            long jLongValue = ((Number) entry.getKey()).longValue();
            i22 i22Var = (i22) entry.getValue();
            long jE = i22Var.e();
            String strP = i22Var.p();
            String strF = i22Var.f(fj0.a, ej0.a);
            if (strF == null) {
                strF = "";
            }
            i22Var.i0();
            linkedHashMap.put(key, new kta(jLongValue, jE, i22Var.B0, strP, strF));
        }
        grdVar.m(null, linkedHashMap);
        return jue.a;
    }
}
