package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cna extends l5e implements i26 {
    public final /* synthetic */ dna X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cna(dna dnaVar, Continuation continuation) {
        super(2, continuation);
        this.X = dnaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cna cnaVar = (cna) n((rj5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cnaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cna(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dna dnaVar = this.X;
        dnaVar.a.registerActivityLifecycleCallbacks(dnaVar.c);
        return jue.a;
    }
}
