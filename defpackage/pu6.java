package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pu6 extends l5e implements i26 {
    public bv6 X;
    public int Y;
    public int Z;
    public final /* synthetic */ bv6 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu6(bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pu6(this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        bv6 bv6Var;
        int i;
        pu3 pu3Var = pu3.a;
        int i2 = this.Z;
        try {
            if (i2 == 0) {
                wx3.H(obj);
                bv6Var = this.w0;
                String str = bv6.I0;
                if (!((qna) bv6Var.X.getValue()).c()) {
                    throw new IllegalStateException("storage permissions not granted".toString());
                }
                j46 j46Var = j46.a;
                this.X = bv6Var;
                this.Z = 1;
                obj = bv6.a(j46Var, bv6Var, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.Y;
                    wx3.H(obj);
                    return new lcc(new Integer(i + ((Number) obj).intValue()));
                }
                bv6Var = this.X;
                wx3.H(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            l46 l46Var = l46.a;
            this.X = null;
            this.Y = iIntValue;
            this.Z = 2;
            Object objA = bv6.a(l46Var, bv6Var, this);
            if (objA == pu3Var) {
                return pu3Var;
            }
            obj = objA;
            i = iIntValue;
            return new lcc(new Integer(i + ((Number) obj).intValue()));
        } catch (Throwable th) {
            return new jcc(th);
        }
    }
}
