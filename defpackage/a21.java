package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a21 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ jj7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a21(jj7 jj7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = jj7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a21) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a21(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jj7 jj7Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            String string = ((lqc) jj7Var.y()).g.getString("user.callsToken", null);
            if (string == null || h0e.c0(string)) {
                jq1 jq1Var = (jq1) ((t97) jj7Var.c).getValue();
                this.X = 1;
                if (((mq1) jq1Var).a(this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return ((lqc) jj7Var.y()).g.getString("user.callsToken", null);
    }
}
