package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fif extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gif Z;
    public final /* synthetic */ phf w0;
    public final /* synthetic */ sif x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fif(gif gifVar, phf phfVar, sif sifVar, Continuation continuation) {
        super(2, continuation);
        this.Z = gifVar;
        this.w0 = phfVar;
        this.x0 = sifVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fif) n((Throwable) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fif fifVar = new fif(this.Z, this.w0, this.x0, continuation);
        fifVar.Y = obj;
        return fifVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Throwable th = (Throwable) this.Y;
            List list = gif.i;
            gif gifVar = this.Z;
            gifVar.getClass();
            o57 o57VarF = gif.f(th);
            m53 m53VarG = gifVar.g();
            String str = this.x0.b;
            this.X = 1;
            if (m53VarG.a(gifVar.g, o57VarF, this.w0, str, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
