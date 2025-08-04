package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fec extends l5e implements i26 {
    public int X;
    public final /* synthetic */ md4 Y;
    public final /* synthetic */ nec Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fec(md4 md4Var, nec necVar, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.Y = md4Var;
        this.Z = necVar;
        this.w0 = j;
        this.x0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fec(this.Y, this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            int iOrdinal = this.Y.ordinal();
            nec necVar = this.Z;
            if (iOrdinal == 0) {
                cw8 cw8VarD = necVar.d();
                this.X = 1;
                cw8VarD.getClass();
                if (r1g.h(cw8VarD.a, new zv8(cw8VarD, this.w0, this.x0, 0), this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                cw8 cw8VarD2 = necVar.d();
                this.X = 2;
                cw8VarD2.getClass();
                if (r1g.h(cw8VarD2.a, new zv8(cw8VarD2, this.w0, this.x0, 1), this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
