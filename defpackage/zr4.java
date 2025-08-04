package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zr4 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ bs4 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr4(bs4 bs4Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bs4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zr4 zr4Var = (zr4) n((es4) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zr4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zr4 zr4Var = new zr4(this.Y, continuation);
        zr4Var.X = obj;
        return zr4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        Object value;
        x7b x7bVar;
        grd grdVar2;
        Object value2;
        wx3.H(obj);
        es4 es4Var = (es4) this.X;
        bs4 bs4Var = this.Y;
        es4 es4Var2 = (es4) bs4Var.i.getValue();
        boolean z = false;
        boolean z2 = es4Var2 != null && es4Var2.a(es4Var);
        es4 es4Var3 = bs4Var.k;
        if (es4Var3 != null && es4Var3.b(es4Var)) {
            z = true;
        }
        bs4Var.k = es4Var;
        do {
            grdVar = bs4Var.b;
            value = grdVar.getValue();
            x7bVar = (x7b) grdVar.getValue();
        } while (!grdVar.b(value, x7bVar != null ? x7b.a(x7bVar, null, z2, 111) : null));
        if (z) {
            do {
                grdVar2 = bs4Var.c;
                value2 = grdVar2.getValue();
            } while (!grdVar2.b(value2, bs4Var.f().a(bs4Var)));
        }
        return jue.a;
    }
}
