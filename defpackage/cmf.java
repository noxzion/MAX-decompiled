package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cmf extends l5e implements i26 {
    public final /* synthetic */ kmf X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmf(kmf kmfVar, Continuation continuation) {
        super(2, continuation);
        this.X = kmfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cmf cmfVar = (cmf) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cmfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cmf(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        oia oiaVar = oia.a;
        kmf kmfVar = this.X;
        kmfVar.H0.m(null, oiaVar);
        taf.o(kmfVar.O0, olf.a);
        iff iffVar = (iff) kmfVar.B0.getValue();
        jff jffVar = kmfVar.E0;
        if (jffVar != null) {
            iffVar.a(3, jffVar.a, jffVar.b, jffVar.c, jffVar.d, null);
        }
        return jue.a;
    }
}
