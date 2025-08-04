package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class to2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ mda Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ to2(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        mda mdaVar = (mda) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                to2 to2Var = new to2(3, continuation, 0);
                to2Var.Y = mdaVar;
                to2Var.Z = pdaVar;
                jue jueVar = jue.a;
                to2Var.o(jueVar);
                return jueVar;
            case 1:
                to2 to2Var2 = new to2(3, continuation, 1);
                to2Var2.Y = mdaVar;
                to2Var2.Z = pdaVar;
                jue jueVar2 = jue.a;
                to2Var2.o(jueVar2);
                return jueVar2;
            default:
                to2 to2Var3 = new to2(3, continuation, 2);
                to2Var3.Y = mdaVar;
                to2Var3.Z = pdaVar;
                jue jueVar3 = jue.a;
                to2Var3.o(jueVar3);
                return jueVar3;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.onThemeChanged(this.Z);
                break;
            case 1:
                wx3.H(obj);
                this.Y.onThemeChanged(this.Z);
                break;
            default:
                wx3.H(obj);
                this.Y.onThemeChanged(this.Z);
                break;
        }
        return jue.a;
    }
}
