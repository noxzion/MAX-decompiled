package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nfb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfb(fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nfb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nfb(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        fgb fgbVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            h5b h5bVar = fgbVar.T0;
            this.X = 1;
            obj = h5bVar.n(this);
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
        jue jueVar = jue.a;
        if (i22Var == null) {
            return jueVar;
        }
        taf.o(fgbVar.F0, new odb(i22Var.a));
        return jueVar;
    }
}
