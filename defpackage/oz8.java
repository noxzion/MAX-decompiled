package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class oz8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ u1f Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz8(zz8 zz8Var, u1f u1fVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = u1fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((oz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new oz8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            okc okcVar = (okc) this.Y.f1.getValue();
            u1f u1fVar = this.Z;
            long j = u1fVar.a;
            String str = u1fVar.b;
            long j2 = u1fVar.d;
            long j3 = u1fVar.e;
            boolean z = u1fVar.f;
            this.X = 1;
            if (okcVar.a(j, str, j2, j3, z, this) == pu3Var) {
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
