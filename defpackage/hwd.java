package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hwd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ lwd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(lwd lwdVar, Continuation continuation) {
        super(2, continuation);
        this.Z = lwdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hwd) n((wsc) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hwd hwdVar = new hwd(this.Z, continuation);
        hwdVar.Y = obj;
        return hwdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wsc wscVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wsc wscVar2 = (wsc) this.Y;
            String name = this.Z.getClass().getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, us8.k("Sets loader. Section with sets exist:", wscVar2 != null), null);
            }
            if ((wscVar2 instanceof oud) && ((List) this.Z.d.getValue()).isEmpty()) {
                phd phdVarC = ((lud) this.Z.a.getValue()).c(((oud) wscVar2).c);
                this.Y = wscVar2;
                this.X = 1;
                Object objD = e07.d(phdVarC, this);
                if (objD == pu3Var) {
                    return pu3Var;
                }
                wscVar = wscVar2;
                obj = objD;
            }
            return jue.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wscVar = (wsc) this.Y;
        wx3.H(obj);
        this.Z.f.updateAndGet(new zx0(11, wscVar));
        this.Z.d.m(null, (List) obj);
        return jue.a;
    }
}
