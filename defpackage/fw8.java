package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fw8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Long Y;
    public final /* synthetic */ gw8 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw8(Long l, gw8 gw8Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = l;
        this.Z = gw8Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fw8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fw8(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        gw8 gw8Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            Long l = this.Y;
            if (l == null) {
                return null;
            }
            b29 b29Var = (b29) gw8Var.a.getValue();
            long jLongValue = l.longValue();
            this.X = 1;
            obj = b29Var.a(jLongValue, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        vo8 vo8Var = (vo8) obj;
        if (vo8Var == null) {
            return null;
        }
        xm8 xm8VarA = rp8.a((rp8) gw8Var.b.getValue(), vo8Var);
        long j = xm8VarA.a.c;
        long j2 = this.w0;
        return new sq8(1, j2, xm8VarA, null, null, j2, j);
    }
}
