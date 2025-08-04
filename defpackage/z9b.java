package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z9b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hab Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9b(hab habVar, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z9b z9bVar = (z9b) n((v9b) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z9bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        z9b z9bVar = new z9b(this.Y, continuation);
        z9bVar.X = obj;
        return z9bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.Y.B0, (v9b) this.X);
        return jue.a;
    }
}
