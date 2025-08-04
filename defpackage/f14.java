package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f14 extends l5e implements u16 {
    public final /* synthetic */ int X = 0;
    public int Y;
    public final /* synthetic */ m14 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(long j, m14 m14Var, Continuation continuation) {
        super(1, continuation);
        this.w0 = j;
        this.Z = m14Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.X) {
            case 0:
                return new f14(this.w0, this.Z, continuation).o(jue.a);
            default:
                return new f14(this.Z, this.w0, continuation).o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jue jueVar = jue.a;
        long j = this.w0;
        m14 m14Var = this.Z;
        pu3 pu3Var = pu3.a;
        switch (this.X) {
            case 0:
                int i = this.Y;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                    return jueVar;
                }
                wx3.H(obj);
                udd.p(m14.k, "cancelServerChatId %d", new Long(j));
                m14Var.g.e.l(j);
                l19 l19Var = (l19) m14Var.a.getValue();
                this.Y = 1;
                return ((x19) l19Var).d(j, this) == pu3Var ? pu3Var : jueVar;
            default:
                int i2 = this.Y;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wx3.H(obj);
                    return jueVar;
                }
                wx3.H(obj);
                d14 d14Var = m14Var.g;
                d14 d14Var2 = d14.f;
                boolean z = d14Var.b;
                zb9 zb9Var = d14Var.e;
                zb9Var.a(j);
                d14 d14Var3 = new d14(d14Var.a, z, zb9Var, d14Var.c, null);
                this.Y = 1;
                return m14.a(m14Var, d14Var3, this) == pu3Var ? pu3Var : jueVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(m14 m14Var, long j, Continuation continuation) {
        super(1, continuation);
        this.Z = m14Var;
        this.w0 = j;
    }
}
