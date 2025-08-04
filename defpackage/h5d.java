package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h5d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i5d Y;
    public final /* synthetic */ n2f Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5d(i5d i5dVar, n2f n2fVar, Continuation continuation) {
        super(2, continuation);
        this.Y = i5dVar;
        this.Z = n2fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h5d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h5d(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = i5d.E0;
            i5d i5dVar = this.Y;
            qpc qpcVarR = i5dVar.r();
            qpcVarR.getClass();
            qpcVarR.l("app.media.video.compress", this.Z.name());
            this.X = 1;
            if (i5d.q(i5dVar, this) == pu3Var) {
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
