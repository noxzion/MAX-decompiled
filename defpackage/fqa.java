package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fqa extends l5e implements i26 {
    public int X;
    public final /* synthetic */ gqa Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqa(gqa gqaVar, Continuation continuation) {
        super(2, continuation);
        this.Y = gqaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fqa) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fqa(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            gqa gqaVar = this.Y;
            hcd hcdVar = gqaVar.g;
            bqa bqaVar = new bqa(gqaVar.a);
            this.X = 1;
            if (hcdVar.a(bqaVar, this) == pu3Var) {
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
