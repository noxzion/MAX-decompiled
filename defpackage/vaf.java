package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class vaf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ waf Z;
    public final /* synthetic */ i26 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vaf(waf wafVar, i26 i26Var, Continuation continuation) {
        super(2, continuation);
        this.Z = wafVar;
        this.w0 = i26Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vaf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vaf vafVar = new vaf(this.Z, this.w0, continuation);
        vafVar.Y = obj;
        return vafVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws TamErrorException {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        waf wafVar = this.Z;
        try {
            if (i == 0) {
                wx3.H(obj);
                ou3 ou3Var = (ou3) this.Y;
                if (!((ed3) wafVar.b.getValue()).f()) {
                    throw new TamErrorException(new lae("io.exception", "io connection error", null));
                }
                i26 i26Var = this.w0;
                this.X = 1;
                if (i26Var.invoke(ou3Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
        } catch (TamErrorException e) {
            hcd hcdVar = wafVar.c;
            Object objInvoke = wafVar.a.invoke(e);
            this.X = 2;
            if (hcdVar.a(objInvoke, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jue.a;
    }
}
