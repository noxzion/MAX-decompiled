package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y32 extends l5e implements i26 {
    public final /* synthetic */ o42 X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(o42 o42Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.X = o42Var;
        this.Y = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((y32) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new y32(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        o42 o42Var = this.X;
        i22 i22VarO = o42Var.o();
        jue jueVar = jue.a;
        if (i22VarO == null) {
            return jueVar;
        }
        (this.Y ? o42Var.u : o42Var.v).set(((gy9) ((pk) o42Var.o.getValue())).l(i22VarO.a, i22VarO.b.a, 0, null, true, null));
        return jueVar;
    }
}
