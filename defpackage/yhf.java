package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yhf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ gif Y;
    public final /* synthetic */ jif Z;
    public final /* synthetic */ phf w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yhf(phf phfVar, gif gifVar, jif jifVar, Continuation continuation) {
        super(2, continuation);
        this.Y = gifVar;
        this.Z = jifVar;
        this.w0 = phfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yhf) n((jue) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yhf(this.w0, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        phf phfVar = this.w0;
        gif gifVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            r57 r57Var = gifVar.a;
            d2e d2eVar = new d2e(c2e.X, this.Z.b);
            r57Var.getClass();
            f57 f57Var = new f57(phfVar.a, r57Var.b(d2e.Companion.serializer(), d2eVar));
            this.X = 1;
            if (gifVar.g.o(f57Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        gif.e(gifVar, phfVar.a);
        return jue.a;
    }
}
