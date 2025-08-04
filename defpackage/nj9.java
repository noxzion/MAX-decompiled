package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nj9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ rj9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj9(rj9 rj9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rj9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nj9) n((y2b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nj9 nj9Var = new nj9(this.Y, continuation);
        nj9Var.X = obj;
        return nj9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        y2b y2bVar = (y2b) this.X;
        jue jueVar = jue.a;
        if (y2bVar == null) {
            return jueVar;
        }
        mi9 mi9Var = y2bVar.c;
        this.Y.C0.setValue(y2bVar.a);
        this.Y.X.setValue(y2bVar.b);
        if (mi9Var == null) {
            return jueVar;
        }
        this.Y.o = mi9Var;
        this.Y.c.d(mi9Var);
        return jueVar;
    }
}
