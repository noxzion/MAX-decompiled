package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e7b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ q7b Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7b(q7b q7bVar, Continuation continuation) {
        super(2, continuation);
        this.Y = q7bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        e7b e7bVar = (e7b) n((z6b) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        e7bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        e7b e7bVar = new e7b(this.Y, continuation);
        e7bVar.X = obj;
        return e7bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.B0.setValue((z6b) this.X);
        return jue.a;
    }
}
