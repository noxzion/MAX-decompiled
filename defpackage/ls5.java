package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ls5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ os5 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls5(os5 os5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = os5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ls5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ls5(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ep5 ep5Var;
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            os5 os5Var = this.Y;
            xye xyeVar = os5Var.x0;
            if (xyeVar != null && (ep5Var = xyeVar.a) != null && (str = ep5Var.a) != null) {
                v72 v72Var = os5Var.b;
                this.X = 1;
                if (((b92) v72Var).c(str, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
