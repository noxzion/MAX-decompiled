package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qx2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Throwable Y;
    public final /* synthetic */ km4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx2(km4 km4Var, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = km4Var;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        Throwable th = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                qx2 qx2Var = new qx2(this.Z, continuation, 0);
                qx2Var.Y = th;
                qx2Var.o(jue.a);
                throw null;
            default:
                qx2 qx2Var2 = new qx2(this.Z, continuation, 1);
                qx2Var2.Y = th;
                jue jueVar = jue.a;
                qx2Var2.o(jueVar);
                return jueVar;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                Throwable th = this.Y;
                udd.s((String) this.Z.a, "big_flow: fail", th);
                throw th;
            default:
                wx3.H(obj);
                Throwable th2 = this.Y;
                km4 km4Var = this.Z;
                if (th2 != null) {
                    udd.s((String) km4Var.a, "big_flow: completion", th2);
                } else {
                    udd.q((String) km4Var.a, "big_flow: completion");
                }
                return jue.a;
        }
    }
}
