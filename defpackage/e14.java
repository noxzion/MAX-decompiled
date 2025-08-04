package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e14 extends l5e implements u16 {
    public final /* synthetic */ int X;
    public int Y;
    public final /* synthetic */ m14 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e14(m14 m14Var, Continuation continuation, int i) {
        super(1, continuation);
        this.X = i;
        this.Z = m14Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.X) {
            case 0:
                return new e14(this.Z, continuation, 0).o(jue.a);
            case 1:
                return new e14(this.Z, continuation, 1).o(jue.a);
            case 2:
                return new e14(this.Z, continuation, 2).o(jue.a);
            default:
                return new e14(this.Z, continuation, 3).o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                pu3 pu3Var = pu3.a;
                int i = this.Y;
                if (i == 0) {
                    wx3.H(obj);
                    udd.q(m14.k, "cancelAll");
                    d14 d14Var = d14.f;
                    m14 m14Var = this.Z;
                    m14Var.g = d14Var;
                    l19 l19Var = (l19) m14Var.a.getValue();
                    this.Y = 1;
                    if (((x19) l19Var).c(this) == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            case 1:
                pu3 pu3Var2 = pu3.a;
                int i2 = this.Y;
                if (i2 == 0) {
                    wx3.H(obj);
                    m14 m14Var2 = this.Z;
                    d14 d14Var2 = m14Var2.g;
                    d14 d14Var3 = new d14(d14Var2.a, d14Var2.b, d14Var2.e, d14Var2.c, null);
                    this.Y = 1;
                    if (m14.a(m14Var2, d14Var3, this) == pu3Var2) {
                        return pu3Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            case 2:
                pu3 pu3Var3 = pu3.a;
                int i3 = this.Y;
                if (i3 == 0) {
                    wx3.H(obj);
                    m14 m14Var3 = this.Z;
                    d14 d14Var4 = m14Var3.g;
                    d14 d14Var5 = new d14(d14Var4.a, d14Var4.b, d14Var4.e, d14Var4.c, null);
                    this.Y = 1;
                    if (m14.a(m14Var3, d14Var5, this) == pu3Var3) {
                        return pu3Var3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
            default:
                pu3 pu3Var4 = pu3.a;
                int i4 = this.Y;
                if (i4 == 0) {
                    wx3.H(obj);
                    m14 m14Var4 = this.Z;
                    d14 d14Var6 = new d14(false, false, m14Var4.g.e, true, null);
                    this.Y = 1;
                    if (m14.a(m14Var4, d14Var6, this) == pu3Var4) {
                        return pu3Var4;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                }
                return jue.a;
        }
    }
}
