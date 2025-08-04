package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h7b extends l5e implements i26 {
    public int X;
    public final /* synthetic */ q7b Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7b(q7b q7bVar, Continuation continuation) {
        super(2, continuation);
        this.Y = q7bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h7b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h7b(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        q7b q7bVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ap3 ap3Var = q7bVar.Z;
            this.X = 1;
            obj = ap3Var.d(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        long jN = ((tf3) obj).n();
        long j = q7bVar.c;
        jue jueVar = jue.a;
        if (jN == j) {
            taf.o(q7bVar.F0, new u6b(new hge(i8a.g1), null));
            return jueVar;
        }
        s8b.c.getClass();
        taf.o(q7bVar.E0, new a34(":profile?id=" + j + "&type=contact"));
        return jueVar;
    }
}
