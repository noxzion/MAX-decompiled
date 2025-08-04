package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l14 extends l5e implements u16 {
    public int X;
    public final /* synthetic */ m14 Y;
    public final /* synthetic */ cb5 Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l14(m14 m14Var, cb5 cb5Var, boolean z, Continuation continuation) {
        super(1, continuation);
        this.Y = m14Var;
        this.Z = cb5Var;
        this.w0 = z;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        return new l14(this.Y, this.Z, this.w0, (Continuation) obj).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            m14 m14Var = this.Y;
            d14 d14Var = m14Var.g;
            cb5 cb5Var = this.Z;
            long j = cb5Var.a;
            zb9 zb9Var = d14Var.e;
            zb9Var.a(j);
            d14 d14Var2 = new d14(d14Var.a, this.w0, zb9Var, d14Var.c, cb5Var);
            this.X = 1;
            if (m14.a(m14Var, d14Var2, this) == pu3Var) {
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
