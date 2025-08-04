package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ofb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofb(fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ofb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ofb(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        fgb fgbVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            h5b h5bVar = fgbVar.T0;
            this.X = 1;
            h5bVar.a(this);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        taf.o(fgbVar.E0, new web(new hge(l8a.E0), new kfb(fgbVar, 2)));
        return jueVar;
    }
}
