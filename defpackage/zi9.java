package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zi9 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ fm Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi9(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        fm fmVar = (fm) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                zi9 zi9Var = new zi9(3, continuation, 0);
                zi9Var.Y = fmVar;
                zi9Var.Z = pdaVar;
                jue jueVar = jue.a;
                zi9Var.o(jueVar);
                return jueVar;
            default:
                zi9 zi9Var2 = new zi9(3, continuation, 1);
                zi9Var2.Y = fmVar;
                zi9Var2.Z = pdaVar;
                jue jueVar2 = jue.a;
                zi9Var2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().i);
                break;
            default:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().h);
                break;
        }
        return jue.a;
    }
}
