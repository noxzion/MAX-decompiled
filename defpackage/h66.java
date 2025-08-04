package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h66 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ o46 Y;
    public final /* synthetic */ m66 Z;
    public final /* synthetic */ o46 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h66(o46 o46Var, m66 m66Var, o46 o46Var2, Continuation continuation) {
        super(2, continuation);
        this.Y = o46Var;
        this.Z = m66Var;
        this.w0 = o46Var2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h66) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h66(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        m66 m66Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            o46 o46Var = this.Y;
            if (o46Var != null) {
                gl7 gl7Var = m66Var.X;
                int i2 = m66Var.C0.b;
                this.X = 1;
                bv6 bv6Var = (bv6) gl7Var;
                Object objU = xs7.U(((n3a) bv6Var.c).b().plus(bv6Var.b), new av6(bv6Var, o46Var.a, i2, null), this);
                if (objU != pu3Var) {
                    objU = jueVar;
                }
                if (objU == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        m66Var.L0 = taf.n(m66Var, ((n3a) m66Var.s()).e().plus(m66Var.o), null, new t56(m66Var, this.w0, null), 2);
        return jueVar;
    }
}
