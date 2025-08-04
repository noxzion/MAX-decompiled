package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dz8 extends l5e implements i26 {
    public final /* synthetic */ zz8 X;
    public final /* synthetic */ List Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz8(zz8 zz8Var, List list, Continuation continuation) {
        super(2, continuation);
        this.X = zz8Var;
        this.Y = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dz8(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Long l;
        wx3.H(obj);
        zz8 zz8Var = this.X;
        i22 i22Var = (i22) zz8Var.r1.a.getValue();
        jue jueVar = jue.a;
        if (i22Var != null && (l = (Long) o23.X(this.Y)) != null) {
            long jLongValue = l.longValue();
            if (i22Var.X != null) {
                taf.n(zz8Var, ((n3a) zz8Var.Y).b(), null, new xz8(zz8Var, i22Var.a, jLongValue, i22Var.b.a, null), 2);
            }
        }
        return jueVar;
    }
}
