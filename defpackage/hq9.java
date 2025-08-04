package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hq9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kq9 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq9(kq9 kq9Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.Y = kq9Var;
        this.Z = j;
        this.w0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hq9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hq9(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            obj = this.Y.c(this.Z, this.w0, this);
            if (obj == pu3Var) {
                return pu3Var;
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
        if (((Boolean) obj).booleanValue()) {
            mr9 mr9Var = (mr9) this.Y.X.getValue();
            this.X = 2;
            if (mr9Var.g(this.Z, this.w0, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jue.a;
    }
}
