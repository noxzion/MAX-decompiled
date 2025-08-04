package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class agb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fgb Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agb(fgb fgbVar, long j, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
        this.Z = j;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((agb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new agb(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            h5b h5bVar = this.Y.T0;
            this.X = 1;
            if (h5bVar.v(this.Z, this.w0, this) == pu3Var) {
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
