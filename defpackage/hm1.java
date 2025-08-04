package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hm1 extends l5e implements i26 {
    public final /* synthetic */ Set X;
    public final /* synthetic */ km1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm1(bs bsVar, km1 km1Var, Continuation continuation) {
        super(2, continuation);
        this.X = bsVar;
        this.Y = km1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hm1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hm1((bs) this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Set set = this.X;
        boolean zIsEmpty = set.isEmpty();
        iw4 iw4Var = iw4.a;
        if (zIsEmpty) {
            return iw4Var;
        }
        di3 di3Var = ((ap3) this.Y.b.getValue()).a;
        di3Var.b();
        yr yrVar = new yr(0);
        di3Var.a.forEach(new n52((bs) set, 2, yrVar));
        if (yrVar.isEmpty()) {
            return iw4Var;
        }
        yr yrVar2 = new yr(yrVar.c);
        Iterator it = ((tr) yrVar.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            tf3 tf3Var = (tf3) entry.getValue();
            Long l = new Long(jLongValue);
            String strD = tf3Var.d();
            if (strD == null) {
                strD = "";
            }
            long jN = tf3Var.n();
            yrVar2.put(l, new cze(jN, strD, tf3Var.m(), tf3Var.w(), tf3Var.p(fj0.o)));
        }
        return yrVar2;
    }
}
