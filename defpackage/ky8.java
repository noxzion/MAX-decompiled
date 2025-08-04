package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ky8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ Long Z;
    public final /* synthetic */ String w0;
    public final /* synthetic */ eu0 x0;
    public final /* synthetic */ yt0 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky8(zz8 zz8Var, Long l, String str, eu0 eu0Var, yt0 yt0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = l;
        this.w0 = str;
        this.x0 = eu0Var;
        this.y0 = yt0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ky8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ky8(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            nxc nxcVar = this.Y.C0;
            long jLongValue = this.Z.longValue();
            this.X = 1;
            if (nxcVar.I(jLongValue, this.w0, this.x0, this.y0, this) == pu3Var) {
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
