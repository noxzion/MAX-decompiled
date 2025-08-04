package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g6e extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ h6e Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6e(h6e h6eVar, Continuation continuation) {
        super(2, continuation);
        this.Z = h6eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g6e) n((wve) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g6e g6eVar = new g6e(this.Z, continuation);
        g6eVar.Y = obj;
        return g6eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wve wveVar = (wve) this.Y;
            if (wveVar.a()) {
                fwe fweVar = wveVar.a;
                int i2 = fweVar.c;
                boolean z = i2 == 6;
                h6e h6eVar = this.Z;
                if (z || sxe.a(i2)) {
                    this.X = 1;
                    if (h6eVar.h(fweVar, this) == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    this.X = 2;
                    if (h6eVar.f(wveVar, this) == pu3Var) {
                        return pu3Var;
                    }
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
