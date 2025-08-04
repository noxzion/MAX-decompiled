package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pm2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i22 Y;
    public final /* synthetic */ nn2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm2(i22 i22Var, nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i22Var;
        this.Z = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pm2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        a34 a34Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            nn2 nn2Var = this.Z;
            long jS = ((lqc) ((f03) nn2Var.z0.getValue())).s();
            i22 i22Var = this.Y;
            boolean zF = i22Var.b.f(jS);
            long j = i22Var.a;
            if (zF) {
                ul2.c.getClass();
                a34Var = new a34(":profile/attaches?id=" + j);
            } else {
                ul2 ul2Var = ul2.c;
                boolean zW = nn2Var.w();
                ul2Var.getClass();
                a34Var = new a34(":profile?id=" + j + "&type=local_chat&is_opened_from_dialog=" + zW);
            }
            hcd hcdVar = nn2Var.b1;
            this.X = 1;
            if (hcdVar.a(a34Var, this) == pu3Var) {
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
