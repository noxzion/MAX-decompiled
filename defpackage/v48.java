package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class v48 implements y48, bd8 {
    public final /* synthetic */ eya a;

    public /* synthetic */ v48(eya eyaVar) {
        this.a = eyaVar;
    }

    @Override // defpackage.bd8
    public void a(hc8 hc8Var, int i) {
        hc8Var.h(i, this.a);
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) {
        boolean z;
        if (o48Var.isConnected()) {
            eya eyaVar = o48Var.s;
            eya eyaVar2 = this.a;
            if (oze.a(eyaVar, eyaVar2)) {
                return;
            }
            o48Var.s = eyaVar2;
            eya eyaVar3 = o48Var.t;
            o48Var.t = o48.i(o48Var.r, eyaVar2);
            if (!r3.equals(eyaVar3)) {
                e8c e8cVar = o48Var.p;
                e8c e8cVarA = t33.a(o48Var.o, o48Var.q, o48Var.t);
                o48Var.p = e8cVarA;
                z = !e8cVarA.equals(e8cVar);
                o48Var.h.f(13, new b48(o48Var, 19));
            } else {
                z = false;
            }
            if (z) {
                o48Var.a.o(new b48(o48Var, 0));
            }
        }
    }
}
