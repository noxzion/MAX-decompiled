package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b08 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i08 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b08(i08 i08Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i08Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b08) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b08(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            return jue.a;
        }
        wx3.H(obj);
        i08 i08Var = this.Y;
        grd grdVar = i08Var.w0;
        bw bwVar = new bw(8, i08Var);
        this.X = 1;
        grdVar.c(new h42(new j7c(), 1, bwVar), this);
        return pu3Var;
    }
}
