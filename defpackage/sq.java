package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sq extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ c32 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq(c32 c32Var, Continuation continuation) {
        super(2, continuation);
        this.Y = c32Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sq sqVar = (sq) n((sj2) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sqVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sq sqVar = new sq(this.Y, continuation);
        sqVar.X = obj;
        return sqVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.a((sj2) this.X);
        return jue.a;
    }
}
