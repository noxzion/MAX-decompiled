package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rab extends l5e implements i26 {
    public int X;
    public final /* synthetic */ sab Y;
    public final /* synthetic */ iab Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rab(sab sabVar, iab iabVar, Continuation continuation) {
        super(2, continuation);
        this.Y = sabVar;
        this.Z = iabVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rab) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rab(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            sab sabVar = this.Y;
            hcd hcdVar = sabVar.a;
            jab jabVar = new jab(null, sab.a(sabVar, this.Z.b));
            this.X = 1;
            if (hcdVar.a(jabVar, this) == pu3Var) {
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
