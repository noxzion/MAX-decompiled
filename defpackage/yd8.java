package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class yd8 implements je8, ke8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ me8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yd8(me8 me8Var, int i, int i2) {
        this.a = i2;
        this.b = me8Var;
        this.c = i;
    }

    @Override // defpackage.ke8
    public void b(qza qzaVar, ic8 ic8Var, List list) {
        switch (this.a) {
            case 1:
                qzaVar.d0(this.b.J0(ic8Var, qzaVar, this.c), list);
                break;
            case 2:
                me8 me8Var = this.b;
                me8Var.getClass();
                int size = list.size();
                int i = this.c;
                if (size != 1) {
                    qzaVar.s0(list, me8Var.J0(ic8Var, qzaVar, i), me8Var.J0(ic8Var, qzaVar, i + 1));
                    break;
                } else {
                    qzaVar.A0(me8Var.J0(ic8Var, qzaVar, i), (l68) list.get(0));
                    break;
                }
            default:
                qzaVar.d0(this.b.J0(ic8Var, qzaVar, this.c), list);
                break;
        }
    }

    @Override // defpackage.je8
    public void g(qza qzaVar, ic8 ic8Var) {
        switch (this.a) {
            case 0:
                qzaVar.Z(this.b.J0(ic8Var, qzaVar, this.c));
                break;
            default:
                qzaVar.S(this.b.J0(ic8Var, qzaVar, this.c));
                break;
        }
    }
}
