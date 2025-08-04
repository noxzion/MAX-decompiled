package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class xd8 implements je8, ke8 {
    public final /* synthetic */ me8 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ xd8(me8 me8Var, int i, int i2) {
        this.a = me8Var;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.ke8
    public void b(qza qzaVar, ic8 ic8Var, List list) {
        int i = this.b;
        me8 me8Var = this.a;
        qzaVar.s0(list, me8Var.J0(ic8Var, qzaVar, i), me8Var.J0(ic8Var, qzaVar, this.c));
    }

    @Override // defpackage.je8
    public void g(qza qzaVar, ic8 ic8Var) {
        int i = this.b;
        me8 me8Var = this.a;
        qzaVar.U(me8Var.J0(ic8Var, qzaVar, i), me8Var.J0(ic8Var, qzaVar, this.c));
    }
}
