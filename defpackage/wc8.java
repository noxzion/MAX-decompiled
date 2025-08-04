package defpackage;

import android.os.RemoteException;

/* loaded from: classes.dex */
public final /* synthetic */ class wc8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ cd8 b;

    public /* synthetic */ wc8(cd8 cd8Var, int i) {
        this.a = i;
        this.b = cd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cd8 cd8Var = this.b;
                ad8 ad8Var = cd8Var.u;
                if (ad8Var != null) {
                    cd8Var.s.r0(ad8Var);
                    return;
                }
                return;
            case 1:
                cd8 cd8Var2 = this.b;
                wwc wwcVar = cd8Var2.v;
                if (wwcVar != null) {
                    ((vd8) wwcVar.b).f(cd8Var2.k, false);
                    return;
                }
                return;
            case 2:
                cd8 cd8Var3 = this.b;
                synchronized (cd8Var3.a) {
                    try {
                        if (cd8Var3.x) {
                            return;
                        }
                        final n2d n2dVarK = cd8Var3.s.K();
                        if (!cd8Var3.c.hasMessages(1) && am7.b(n2dVarK, cd8Var3.r.c)) {
                            nxc nxcVar = cd8Var3.g.e;
                            ws6 ws6VarT = nxcVar.t();
                            for (int i = 0; i < ws6VarT.size(); i++) {
                                final ic8 ic8Var = (ic8) ws6VarT.get(i);
                                final boolean zN = nxcVar.N(ic8Var, 16);
                                final boolean zN2 = nxcVar.N(ic8Var, 17);
                                cd8Var3.b(ic8Var, new bd8() { // from class: xc8
                                    @Override // defpackage.bd8
                                    public final void a(hc8 hc8Var, int i2) {
                                        int i3 = ic8Var.c;
                                        hc8Var.j(i2, n2dVarK, zN, zN2, i3);
                                    }
                                });
                            }
                            try {
                                cd8Var3.h.h.j(0, n2dVarK, true, true, 0);
                            } catch (RemoteException e) {
                                ez3.B("Exception in using media1 API", e);
                            }
                        }
                        cd8Var3.t();
                        return;
                    } finally {
                    }
                }
            default:
                this.b.t();
                return;
        }
    }
}
