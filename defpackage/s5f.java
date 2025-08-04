package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s5f extends l5e implements i26 {
    public final /* synthetic */ b6f X;
    public final /* synthetic */ h5f Y;
    public final /* synthetic */ v2f Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5f(b6f b6fVar, h5f h5fVar, v2f v2fVar, Continuation continuation) {
        super(2, continuation);
        this.X = b6fVar;
        this.Y = h5fVar;
        this.Z = v2fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        s5f s5fVar = (s5f) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        s5fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new s5f(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        h5f h5fVar = this.Y;
        this.X.c(h5fVar.a, h5fVar, this.Z);
        return jue.a;
    }
}
