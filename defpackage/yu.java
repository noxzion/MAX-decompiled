package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yu extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fw Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ z63 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu(fw fwVar, long j, z63 z63Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fwVar;
        this.Z = j;
        this.w0 = z63Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yu) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yu(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            fw fwVar = this.Y;
            yt ytVar = fwVar.j;
            za6 za6Var = new za6(this.w0);
            this.X = 1;
            if (fwVar.u(ytVar, this.Z, za6Var, this) == pu3Var) {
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
