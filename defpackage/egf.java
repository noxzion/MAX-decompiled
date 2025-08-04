package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class egf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zgf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egf(zgf zgfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zgfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((egf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new egf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            e57 e57Var = this.Y.l;
            if (e57Var instanceof dm0) {
                this.X = 1;
                if (zgf.b(this.Y, (dm0) e57Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else if (e57Var instanceof hm0) {
                this.X = 2;
                if (zgf.d(this.Y, (hm0) e57Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else if (e57Var instanceof em0) {
                this.X = 3;
                if (zgf.c(this.Y, (em0) e57Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                e57 e57Var2 = this.Y.l;
                if (e57Var2 != null) {
                    e57Var2.b(new s0());
                }
            }
        } else {
            if (i != 1 && i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        this.Y.l = null;
        return jue.a;
    }
}
