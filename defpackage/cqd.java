package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cqd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ dqd Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqd(dqd dqdVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = dqdVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cqd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cqd(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        dqd dqdVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            bv2 bv2Var = (bv2) dqdVar.X.getValue();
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
        i22 i22Var = (i22) obj;
        if (i22Var != null) {
            taf.o(dqdVar.A0, mpd.c.Z1(i22Var.a));
        }
        return jue.a;
    }
}
