package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class amf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((amf) n((oia) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        amf amfVar = new amf(2, continuation);
        amfVar.Y = obj;
        return amfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        oia oiaVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            oia oiaVar2 = (oia) this.Y;
            if (oiaVar2 != oia.b) {
                return oiaVar2;
            }
            this.Y = oiaVar2;
            this.X = 1;
            if (ek8.q(600L, this) == pu3Var) {
                return pu3Var;
            }
            oiaVar = oiaVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oiaVar = (oia) this.Y;
            wx3.H(obj);
        }
        return oiaVar;
    }
}
