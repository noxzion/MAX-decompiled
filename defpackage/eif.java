package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class eif extends l5e implements i26 {
    public int X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ sif Z;
    public final /* synthetic */ gif w0;
    public final /* synthetic */ phf x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eif(String str, sif sifVar, gif gifVar, phf phfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = str;
        this.Z = sifVar;
        this.w0 = gifVar;
        this.x0 = phfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((eif) n((jue) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new eif(this.Y, this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        phf phfVar = this.x0;
        gif gifVar = this.w0;
        if (i == 0) {
            wx3.H(obj);
            String str = this.Y;
            d2e d2eVar = new d2e((str == null || str.length() == 0) ? c2e.c : c2e.b, this.Z.b);
            us0 us0Var = gifVar.g;
            String str2 = phfVar.a;
            r57 r57Var = gifVar.a;
            r57Var.getClass();
            f57 f57Var = new f57(str2, r57Var.b(d2e.Companion.serializer(), d2eVar));
            this.X = 1;
            if (us0Var.o(f57Var, this) == pu3Var) {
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
