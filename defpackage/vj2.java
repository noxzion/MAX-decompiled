package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vj2 extends l5e implements i26 {
    public final /* synthetic */ dk2 X;
    public final /* synthetic */ i22 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj2(dk2 dk2Var, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.X = dk2Var;
        this.Y = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vj2 vj2Var = (vj2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vj2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vj2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dk2 dk2Var = this.X;
        dk2Var.getClass();
        i22 i22Var = this.Y;
        if (i22Var.G()) {
            o62 o62Var = i22Var.b;
            if (o62Var.g()) {
                ((gy9) ((pk) dk2Var.p.getValue())).j(o62Var.a);
            }
        }
        return jue.a;
    }
}
