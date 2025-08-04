package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vfb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vfb(fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vfb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vfb(this.Y, continuation);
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
            obj = h5bVar.t(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        cfb cfbVar = (cfb) obj;
        if (cfbVar != null) {
            taf.o(fgbVar.E0, cfbVar);
        }
        return jue.a;
    }
}
