package defpackage;

import android.view.View;
import java.util.BitSet;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class kk1 extends chd implements zk1 {
    public final al1 J0;

    public kk1(ik1 ik1Var, al1 al1Var) {
        super(ik1Var);
        this.J0 = al1Var;
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        zb1 zb1Var = (zb1) pg7Var;
        al1 al1Var = this.J0;
        al1Var.a.add(this);
        x(al1Var.b);
        ik1 ik1Var = (ik1) this.a;
        ik1Var.setOpponents(zb1Var.b);
        ik1Var.G(zb1Var.c, zb1Var.o);
        x(al1Var.b);
    }

    @Override // defpackage.chd
    public final void B(pg7 pg7Var, Object obj) {
        zb1 zb1Var = (zb1) pg7Var;
        yb1 yb1Var = obj instanceof yb1 ? (yb1) obj : null;
        View view = this.a;
        if (yb1Var != null) {
            BitSet bitSet = (BitSet) yb1Var.b;
            if (bitSet.get(0)) {
                ((ik1) view).setOpponents(zb1Var.b);
            }
            if (bitSet.get(1)) {
                ((ik1) view).G(zb1Var.c, zb1Var.o);
                return;
            }
            return;
        }
        al1 al1Var = this.J0;
        al1Var.a.add(this);
        x(al1Var.b);
        ik1 ik1Var = (ik1) view;
        ik1Var.setOpponents(zb1Var.b);
        ik1Var.G(zb1Var.c, zb1Var.o);
        x(al1Var.b);
    }

    @Override // defpackage.zk1
    public final void x(yk1 yk1Var) {
        int i = yk1Var != null ? yk1Var.a : 0;
        int i2 = i == 0 ? -1 : jk1.$EnumSwitchMapping$0[hr1.t(i)];
        if (i2 != -1) {
            View view = this.a;
            if (i2 == 1) {
                ik1 ik1Var = (ik1) view;
                ik1Var.setStatus(null);
                ik1Var.setTitle(null);
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ik1 ik1Var2 = (ik1) view;
                ik1Var2.setTitle(yk1Var.b);
                ik1Var2.setStatus(yk1Var.c);
            }
        }
    }
}
