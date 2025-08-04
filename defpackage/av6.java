package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class av6 extends l5e implements i26 {
    public final /* synthetic */ bv6 X;
    public final /* synthetic */ n46 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av6(bv6 bv6Var, n46 n46Var, int i, Continuation continuation) {
        super(2, continuation);
        this.X = bv6Var;
        this.Y = n46Var;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((av6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new av6(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bv6 bv6Var = this.X;
        ConcurrentHashMap concurrentHashMap = bv6Var.E0;
        n46 n46Var = this.Y;
        List list = (List) concurrentHashMap.get(n46Var);
        jue jueVar = jue.a;
        if (list == null) {
            return jueVar;
        }
        int i = n46Var instanceof m46 ? 40 : this.Z;
        if (list.size() <= i) {
            return jueVar;
        }
        bv6Var.E0.put(n46Var, list.subList(0, i));
        return jueVar;
    }
}
