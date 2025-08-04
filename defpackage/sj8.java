package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sj8 extends l5e implements i26 {
    public final /* synthetic */ uj8 X;
    public final /* synthetic */ Collection Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj8(uj8 uj8Var, Collection collection, Continuation continuation) {
        super(2, continuation);
        this.X = uj8Var;
        this.Y = collection;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sj8 sj8Var = (sj8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sj8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sj8(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Set setSingleton;
        wx3.H(obj);
        uj8 uj8Var = this.X;
        Iterator it = myc.L(new es(2, (Iterable) uj8Var.B0.a.getValue()), new e98(2, this.Y)).iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((ei8) it.next()).a);
            if (it.hasNext()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(lValueOf);
                while (it.hasNext()) {
                    linkedHashSet.add(Long.valueOf(((ei8) it.next()).a));
                }
                setSingleton = linkedHashSet;
            } else {
                setSingleton = Collections.singleton(lValueOf);
            }
        } else {
            setSingleton = qw4.a;
        }
        uj8Var.y0 = setSingleton;
        ri8 ri8Var = new ri8(uj8Var.b, uj8Var.c, setSingleton);
        xi8 xi8Var = uj8Var.Y;
        xi8Var.getClass();
        xs7.E(xi8Var.b, null, null, new wi8(xi8Var, ri8Var, null), 3);
        return jue.a;
    }
}
