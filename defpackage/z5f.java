package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z5f extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ a6f Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5f(a6f a6fVar, Continuation continuation) {
        super(2, continuation);
        this.Y = a6fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z5f z5fVar = (z5f) n((t6f) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z5fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        z5f z5fVar = new z5f(this.Y, continuation);
        z5fVar.X = obj;
        return z5fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        a6f.i(this.Y, (t6f) this.X);
        return jue.a;
    }
}
