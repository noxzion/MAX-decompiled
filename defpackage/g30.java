package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g30 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ h30 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ m68 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g30(h30 h30Var, long j, m68 m68Var, Continuation continuation) {
        super(2, continuation);
        this.Y = h30Var;
        this.Z = j;
        this.w0 = m68Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g30) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g30(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Object objU;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ju3 ju3VarB = ((n3a) ((pae) this.Y.Z.getValue())).b();
            f30 f30Var = new f30(this.Y, this.Z, null);
            this.X = 1;
            objU = xs7.U(ju3VarB, f30Var, this);
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objU = obj;
        }
        vo8 vo8Var = (vo8) objU;
        if (vo8Var != null) {
            this.Y.z0 = this.Z;
            this.Y.A0 = vo8Var.x0;
            h30 h30Var = this.Y;
            h30Var.s(this.Z, this.w0, h30Var.A0);
        } else {
            this.Y.s(this.Z, this.w0, -1L);
        }
        return jue.a;
    }
}
