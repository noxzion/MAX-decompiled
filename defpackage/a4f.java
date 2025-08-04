package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a4f extends l5e implements i26 {
    public int X;
    public final /* synthetic */ c4f Y;
    public final /* synthetic */ o10 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4f(c4f c4fVar, o10 o10Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.Y = c4fVar;
        this.Z = o10Var;
        this.w0 = j;
        this.x0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a4f) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a4f(this.Y, this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (this.Y.b(this.Z, this.w0, this.x0, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
