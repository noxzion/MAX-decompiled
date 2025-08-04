package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sq2 extends l5e implements u16 {
    public final /* synthetic */ kr2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq2(kr2 kr2Var, Continuation continuation) {
        super(1, continuation);
        this.X = kr2Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        sq2 sq2Var = new sq2(this.X, (Continuation) obj);
        jue jueVar = jue.a;
        sq2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kr2 kr2Var = this.X;
        ArrayList arrayListE = kr2Var.a.e();
        boolean z = o23.f0(arrayListE) instanceof qg6;
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListE.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof pi2) {
                arrayList.add(next);
            }
        }
        ArrayList arrayListI0 = o23.i0(kr2Var.A0, o23.m0(arrayList, new zo4(14)));
        hq2 hq2Var = new hq2(arrayListI0, z);
        String str = kr2Var.D0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, wn6.h(arrayListI0.size(), "emitHistory "), null);
        }
        kr2Var.B0.m(null, hq2Var);
        kr2Var.y0.set(arrayListE.isEmpty() && !z);
        return jue.a;
    }
}
