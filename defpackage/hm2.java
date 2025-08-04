package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hm2 extends l5e implements i26 {
    public final /* synthetic */ nn2 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm2(nn2 nn2Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.X = nn2Var;
        this.Y = j;
        this.Z = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hm2 hm2Var = (hm2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hm2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hm2(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        t52 t52VarL = ((aw2) this.X.o).l();
        i22 i22VarB = t52VarL.B(this.Y);
        if (i22VarB != null) {
            t52VarL.l(this.Z, i22VarB);
            ((gy9) ((pk) t52VarL.p.get())).r(i22VarB.a);
        }
        return jue.a;
    }
}
