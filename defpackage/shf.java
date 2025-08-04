package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class shf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gif Z;
    public final /* synthetic */ qff w0;
    public final /* synthetic */ phf x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public shf(qff qffVar, phf phfVar, gif gifVar, Continuation continuation) {
        super(2, continuation);
        this.Z = gifVar;
        this.w0 = qffVar;
        this.x0 = phfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((shf) n((String) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        shf shfVar = new shf(this.w0, this.x0, this.Z, continuation);
        shfVar.Y = obj;
        return shfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        phf phfVar = this.x0;
        gif gifVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            String str = (String) this.Y;
            r57 r57Var = gifVar.a;
            String str2 = this.w0.b;
            b2e b2eVar = c2e.Companion;
            tff tffVar = new tff(str2, str);
            r57Var.getClass();
            f57 f57Var = new f57(phfVar.a, r57Var.b(tff.Companion.serializer(), tffVar));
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
