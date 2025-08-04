package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mh3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ yh3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh3(yh3 yh3Var, Continuation continuation) {
        super(2, continuation);
        this.Z = yh3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mh3) n((j8b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mh3 mh3Var = new mh3(this.Z, continuation);
        mh3Var.Y = obj;
        return mh3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            j8b j8bVar = (j8b) this.Y;
            if (j8bVar instanceof g8b) {
                Long l = ((g8b) j8bVar).a;
                yh3 yh3Var = this.Z;
                long j = yh3Var.p.get();
                if (l == null || l.longValue() != j) {
                    return jueVar;
                }
                hcd hcdVar = yh3Var.e;
                v03 v03Var = v03.b;
                this.X = 1;
                if (hcdVar.a(v03Var, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
