package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xx8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx8(zz8 zz8Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xx8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xx8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        zz8 zz8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = zz8.I1;
            b29 b29VarY = zz8Var.y();
            this.X = 1;
            obj = b29VarY.a(this.Z, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jueVar;
            }
            wx3.H(obj);
        }
        vo8 vo8Var = (vo8) obj;
        if (vo8Var == null) {
            return jueVar;
        }
        if (vo8Var.l(j10.c)) {
            this.X = 2;
            if (zz8.s(zz8Var, vo8Var, this) == pu3Var) {
                return pu3Var;
            }
        } else if (vo8Var.l(j10.o)) {
            this.X = 3;
            if (zz8.t(zz8Var, vo8Var, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jueVar;
    }
}
