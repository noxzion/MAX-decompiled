package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wl1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ yl1 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl1(yl1 yl1Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = yl1Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wl1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wl1(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        yl1 yl1Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            bv2 bv2Var = (bv2) yl1Var.f.getValue();
            this.X = 1;
            obj = ((aw2) bv2Var).u(this.Z, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        long j = ((i22) obj).a;
        iq1 iq1Var = (iq1) yl1Var.e.getValue();
        po1 po1Var = yl1Var.b;
        String str = ((zw3) po1Var.b().getValue()).c;
        boolean z = ((zw3) po1Var.b().getValue()).h;
        iq1Var.getClass();
        iq1.c(iq1Var, "CHAT_OPENED", str, null, null, null, null, z, 60);
        hcd hcdVar = yl1Var.i;
        oc1.c.getClass();
        hcdVar.g(new a34(":chats?id=" + j + "&type=local"));
        return jue.a;
    }
}
