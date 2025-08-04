package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dgf extends l5e implements i26 {
    public final /* synthetic */ zgf X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgf(zgf zgfVar, Continuation continuation) {
        super(2, continuation);
        this.X = zgfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dgf dgfVar = (dgf) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dgfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dgf(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        e57 e57Var = this.X.l;
        if (e57Var instanceof dm0) {
            ((dm0) e57Var).b(new ehf(phf.X));
        } else if (e57Var instanceof hm0) {
            ((hm0) e57Var).b(new ehf(phf.Y));
        } else if (e57Var instanceof em0) {
            ((em0) e57Var).b(new bhf());
        }
        this.X.l = null;
        return jue.a;
    }
}
