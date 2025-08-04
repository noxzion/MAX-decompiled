package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gj3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hj3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj3(hj3 hj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gj3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gj3(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        hj3 hj3Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            if (!hj3Var.B.get()) {
                return jueVar;
            }
            w86 w86Var = (w86) hj3Var.A.getValue();
            this.X = 1;
            obj = ((sce) ((d8a) w86Var.a.getValue()).a.getValue()).e(new bm9(dfa.m2, 7), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        Long l = ((e9c) obj).c;
        hj3.p(hj3Var, l != null ? l.longValue() : 0L);
        return jueVar;
    }
}
