package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class u9 extends rd4 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u9(ah0 ah0Var, int i) {
        super(ah0Var);
        this.c = i;
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) throws IOException {
        switch (this.c) {
            case 0:
                ax4 ax4Var = (ax4) obj;
                ah0 ah0Var = this.b;
                if (ax4Var == null) {
                    ah0Var.g(i, null);
                    return;
                }
                if (!ax4.U(ax4Var)) {
                    ax4Var.S();
                }
                ah0Var.g(i, ax4Var);
                return;
            case 1:
                e13 e13Var = (e13) obj;
                if (ah0.b(i)) {
                    return;
                }
                this.b.g(i, e13Var);
                return;
            case 2:
                ax4 ax4Var2 = (ax4) obj;
                e13 e13VarO = null;
                try {
                    if (ax4.m0(ax4Var2) && ax4Var2 != null) {
                        e13VarO = e13.o(ax4Var2.a);
                    }
                    this.b.g(i, e13VarO);
                    return;
                } finally {
                    e13.S(e13VarO);
                }
            default:
                if (ah0.a(i)) {
                    this.b.g(i, null);
                    return;
                }
                return;
        }
    }
}
