package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zxd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kyd Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxd(kyd kydVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = kydVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zxd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zxd(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        kyd kydVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = kyd.G0;
            j73 j73VarD = ((l95) kydVar.w0.getValue()).d(this.Z, false);
            this.X = 1;
            if (e07.c(j73VarD, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        taf.o(kydVar.E0, new p6d(phc.x, new hge(sca.l)));
        return jue.a;
    }
}
