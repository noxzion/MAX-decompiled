package defpackage;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u99 extends l5e implements i26 {
    public final /* synthetic */ w99 X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u99(w99 w99Var, long j, Continuation continuation) {
        super(2, continuation);
        this.X = w99Var;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        u99 u99Var = (u99) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        u99Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new u99(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Set setV0;
        List listA;
        wx3.H(obj);
        w99 w99Var = this.X;
        Set set = ((q99) w99Var.d.getValue()).b;
        boolean zIsEmpty = set.isEmpty();
        long j = this.Y;
        if (zIsEmpty) {
            setV0 = Collections.singleton(new Long(j));
        } else if (set.contains(new Long(j))) {
            setV0 = o23.v0(set);
            setV0.remove(new Long(j));
        } else {
            Long l = new Long(j);
            LinkedHashSet linkedHashSet = new LinkedHashSet(ju7.S(set.size() + 1));
            linkedHashSet.addAll(set);
            linkedHashSet.add(l);
            setV0 = linkedHashSet;
        }
        if (setV0.isEmpty()) {
            listA = hw4.a;
        } else {
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(new kea(rca.v, sca.h, phc.x));
            listA = hwf.a(lg7VarC);
        }
        w99Var.d.m(null, new q99(true, setV0, listA));
        return jue.a;
    }
}
