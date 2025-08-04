package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t7b extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ nea Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t7b(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        nea neaVar = (nea) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                t7b t7bVar = new t7b(3, continuation, 0);
                t7bVar.Y = neaVar;
                t7bVar.Z = pdaVar;
                jue jueVar = jue.a;
                t7bVar.o(jueVar);
                return jueVar;
            default:
                t7b t7bVar2 = new t7b(3, continuation, 1);
                t7bVar2.Y = neaVar;
                t7bVar2.Z = pdaVar;
                jue jueVar2 = jue.a;
                t7bVar2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().h);
                break;
            default:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().i);
                break;
        }
        return jue.a;
    }
}
