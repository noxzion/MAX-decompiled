package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t5f extends l5e implements i26 {
    public final /* synthetic */ b6f X;
    public final /* synthetic */ vo8 Y;
    public final /* synthetic */ h5f Z;
    public final /* synthetic */ v2f w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5f(b6f b6fVar, vo8 vo8Var, h5f h5fVar, v2f v2fVar, Continuation continuation) {
        super(2, continuation);
        this.X = b6fVar;
        this.Y = vo8Var;
        this.Z = h5fVar;
        this.w0 = v2fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        t5f t5fVar = (t5f) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        t5fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new t5f(this.X, this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.c(this.Y.b, this.Z, this.w0);
        return jue.a;
    }
}
