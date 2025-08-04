package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ika extends l5e implements i26 {
    public int X;
    public final /* synthetic */ oka Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ika(oka okaVar, Continuation continuation) {
        super(2, continuation);
        this.Y = okaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ika) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ika(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        oka okaVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            km1 km1Var = okaVar.b;
            this.X = 1;
            obj = xs7.U(((n3a) ((pae) km1Var.c.getValue())).b(), new im1(km1Var, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        qja qjaVar = new qja(xja.a(), (vl1) obj);
        bka bkaVar = (bka) okaVar.w0.get();
        if (bkaVar == null) {
            okaVar.e(new bka(qjaVar));
        } else {
            okaVar.e(new bka(qjaVar, bkaVar.b, bkaVar.c, bkaVar.d, bkaVar.e, bkaVar.f, bkaVar.g, bkaVar.h));
        }
        okaVar.d();
        return jue.a;
    }
}
