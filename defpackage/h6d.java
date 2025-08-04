package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h6d extends l5e implements i26 {
    public final /* synthetic */ k6d X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6d(k6d k6dVar, Continuation continuation) {
        super(2, continuation);
        this.X = k6dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        h6d h6dVar = (h6d) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        h6dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h6d(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        Object value;
        LinkedHashMap linkedHashMap;
        wx3.H(obj);
        k6d k6dVar = this.X;
        ap3 ap3Var = (ap3) k6dVar.o.getValue();
        ap3Var.getClass();
        List<tf3> listJ = ap3Var.a.j(di3.r, di3.u);
        kn3 kn3Var = (kn3) k6dVar.Y.getValue();
        kn3Var.getClass();
        Collections.sort(listJ, new i63(2, kn3Var));
        do {
            grdVar = k6dVar.x0;
            value = grdVar.getValue();
            int iS = ju7.S(q23.H(listJ, 10));
            if (iS < 16) {
                iS = 16;
            }
            linkedHashMap = new LinkedHashMap(iS);
            for (tf3 tf3Var : listJ) {
                Long l = new Long(tf3Var.n());
                long jN = tf3Var.n();
                String strP = tf3Var.p(fj0.b);
                String strD = tf3Var.d();
                if (strD == null) {
                    strD = "";
                }
                linkedHashMap.put(l, new sn0(jN, strP, strD, tf3Var.m()));
            }
        } while (!grdVar.b(value, linkedHashMap));
        return jue.a;
    }
}
