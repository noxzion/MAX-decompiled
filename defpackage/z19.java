package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z19 extends l5e implements u16 {
    public int X;
    public final /* synthetic */ b29 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ ym8 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z19(b29 b29Var, long j, ym8 ym8Var, Continuation continuation) {
        super(1, continuation);
        this.Y = b29Var;
        this.Z = j;
        this.w0 = ym8Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        return new z19(this.Y, this.Z, this.w0, (Continuation) obj).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ym8 ym8Var = this.w0;
        b29 b29Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            long j = ym8Var.a;
            this.X = 1;
            obj = b29Var.a.j(this.Z, j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                if (i == 3) {
                    wx3.H(obj);
                }
                if (i == 4) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        vo8 vo8Var = (vo8) obj;
        if (vo8Var != null) {
            return vo8Var;
        }
        ym8 ym8Var2 = this.w0;
        long j2 = ym8Var2.Y;
        if (j2 == 0) {
            long jE = b29Var.a.e(this.Z, ((Number) b29Var.b.getValue()).longValue(), ym8Var2);
            this.X = 2;
            obj = b29Var.a(jE, this);
            return obj == pu3Var ? pu3Var : obj;
        }
        nec necVar = b29Var.a;
        cw8 cw8VarD = necVar.d();
        long j3 = this.Z;
        jp8 jp8VarH = cw8VarD.h(j3, j2);
        vo8 vo8VarB = jp8VarH != null ? necVar.b(jp8VarH) : null;
        if (vo8VarB == null) {
            long jE2 = b29Var.a.e(this.Z, ((Number) b29Var.b.getValue()).longValue(), this.w0);
            this.X = 4;
            obj = b29Var.a(jE2, this);
            return obj == pu3Var ? pu3Var : obj;
        }
        s59 s59Var = bp8.b;
        nec necVar2 = b29Var.a;
        necVar2.getClass();
        necVar2.o(ym8Var, j3, false, null);
        ro8 ro8Var = new ro8(vo8VarB, fu7.g(ym8Var.w0, (zpc) b29Var.c.getValue()), 1);
        long j4 = vo8VarB.b;
        necVar2.n(j4, ro8Var);
        this.X = 3;
        obj = b29Var.a(j4, this);
        return obj == pu3Var ? pu3Var : obj;
    }
}
