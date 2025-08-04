package defpackage;

import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v99 extends l5e implements i26 {
    public Set X;
    public int Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ x99 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v99(long j, x99 x99Var, Continuation continuation) {
        super(2, continuation);
        this.Z = j;
        this.w0 = x99Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((v99) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new v99(this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Set setV0;
        Set set;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        x99 x99Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            long j = this.Z;
            if (j == -1) {
                return jueVar;
            }
            Set set2 = ((r99) x99Var.f.getValue()).a;
            if (set2.isEmpty()) {
                setV0 = Collections.singleton(new Long(j));
            } else if (set2.contains(new Long(j))) {
                setV0 = o23.v0(set2);
                setV0.remove(new Long(j));
            } else {
                Long l = new Long(j);
                LinkedHashSet linkedHashSet = new LinkedHashSet(ju7.S(set2.size() + 1));
                linkedHashSet.addAll(set2);
                linkedHashSet.add(l);
                setV0 = linkedHashSet;
            }
            this.X = setV0;
            this.Y = 1;
            Serializable serializableC = setV0.isEmpty() ? hw4.a : setV0.size() == 1 ? x99Var.c(((tw8) x99Var.c.getValue()).e(((Number) o23.U(setV0)).longValue()), this) : x99Var.b(setV0, this);
            if (serializableC == pu3Var) {
                return pu3Var;
            }
            Set set3 = setV0;
            obj = serializableC;
            set = set3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = this.X;
            wx3.H(obj);
        }
        x99Var.f.m(null, new r99((List) obj, set));
        return jueVar;
    }
}
