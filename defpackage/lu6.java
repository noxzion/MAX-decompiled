package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lu6 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ bv6 Y;
    public final /* synthetic */ o46 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu6(bv6 bv6Var, o46 o46Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bv6Var;
        this.Z = o46Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lu6(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        o46 o46Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            n46 n46Var = o46Var.a;
            this.X = 1;
            obj = bv6.a(n46Var, this.Y, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return o46.a(o46Var, ((Number) obj).intValue(), false, 13);
    }
}
