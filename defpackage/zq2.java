package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zq2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kr2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq2(kr2 kr2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = kr2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zq2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zq2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.Y.y0.set(true);
            this.Y.A0.clear();
            this.Y.a.h.clear();
            kr2 kr2Var = this.Y;
            kr2Var.a.j = kr2Var;
            kr2 kr2Var2 = this.Y;
            this.X = 1;
            if (kr2Var2.d(this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        this.Y.z0.set(false);
        return jue.a;
    }
}
