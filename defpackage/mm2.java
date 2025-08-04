package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mm2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nn2 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm2(nn2 nn2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = nn2Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mm2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            nn2 nn2Var = this.Y;
            ((aw2) nn2Var.o).l().Q(this.Z);
            q65 q65Var = nn2Var.b;
            q65Var.a.f(q65Var);
            hcd hcdVar = nn2Var.b1;
            v03 v03Var = v03.b;
            this.X = 1;
            if (hcdVar.a(v03Var, this) == pu3Var) {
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
