package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class io1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ po1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io1(po1 po1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = po1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        io1 io1Var = (io1) n((le1) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        io1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        io1 io1Var = new io1(this.Y, continuation);
        io1Var.X = obj;
        return io1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        le1 le1Var = (le1) this.X;
        po1 po1Var = this.Y;
        if (po1Var.c().h) {
            po1Var.h(le1Var, true);
        } else {
            po1Var.i(po1Var.d().a.getId());
        }
        return jue.a;
    }
}
