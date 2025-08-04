package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pk0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t97 Y;
    public final /* synthetic */ vk0 Z;
    public final /* synthetic */ t97 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk0(t97 t97Var, vk0 vk0Var, t97 t97Var2, Continuation continuation) {
        super(2, continuation);
        this.Y = t97Var;
        this.Z = vk0Var;
        this.w0 = t97Var2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pk0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pk0(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ik5 ik5Var = new ik5(((aw2) ((bv2) this.Y.getValue())).m(this.Z.a), 2);
            this.X = 1;
            obj = ez3.D(ik5Var, this);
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
        r59 r59Var = (r59) this.w0.getValue();
        this.X = 2;
        if (r59Var.o((i22) obj, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
