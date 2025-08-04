package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class adb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ jdb Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adb(long j, jdb jdbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
        this.Z = jdbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((adb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new adb(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            if (this.Y == f8a.p0) {
                hba hbaVar = (hba) this.Z.Y.getValue();
                hbaVar.h(new hge(i8a.G1));
                hbaVar.j();
            }
            this.X = 1;
            if (ek8.q(250L, this) == pu3Var) {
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
