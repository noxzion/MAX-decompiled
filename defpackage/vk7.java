package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vk7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ wk7 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk7(wk7 wk7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = wk7Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vk7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vk7(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        String str = this.Z;
        wk7 wk7Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            o46 o46Var = (o46) wk7Var.g.get(str);
            if (o46Var == null) {
                return jueVar;
            }
            gl7 gl7Var = wk7Var.c;
            this.X = 1;
            if (((bv6) gl7Var).d(o46Var, 40, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        wk7Var.a.c(new xk7(str));
        return jueVar;
    }
}
