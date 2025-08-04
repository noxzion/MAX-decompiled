package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class irc extends l5e implements i26 {
    public int X;
    public final /* synthetic */ jrc Y;
    public final /* synthetic */ jh0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irc(jrc jrcVar, jh0 jh0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = jrcVar;
        this.Z = jh0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((irc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new irc(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            erc ercVar = new erc(this.Z);
            this.X = 1;
            if (hcdVar.a(ercVar, this) == pu3Var) {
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
