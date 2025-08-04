package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j14 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ m14 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j14(long j, m14 m14Var, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
        this.Z = m14Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j14) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new j14(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            long j = this.Y;
            if (j > 0) {
                this.X = 1;
                if (ek8.q(j, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            wx3.H(obj);
        }
        m14 m14Var = this.Z;
        d14 d14Var = m14Var.g;
        this.X = 2;
        if (m14.a(m14Var, d14Var, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
