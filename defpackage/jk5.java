package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jk5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ pj5 Y;
    public final /* synthetic */ d5b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk5(pj5 pj5Var, d5b d5bVar, Continuation continuation) {
        super(2, continuation);
        this.Y = pj5Var;
        this.Z = d5bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jk5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jk5(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wj5 wj5Var = new wj5(this.Z, 1);
            this.X = 1;
            if (this.Y.c(wj5Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
