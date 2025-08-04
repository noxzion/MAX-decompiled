package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class rvf implements tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pd b;
    public final /* synthetic */ yvf c;

    public /* synthetic */ rvf(pd pdVar, r90 r90Var, int i) {
        this.a = i;
        this.b = pdVar;
        this.c = r90Var;
    }

    @Override // defpackage.tn1
    public final String z(final sn1 sn1Var) {
        switch (this.a) {
            case 0:
                final pd pdVar = this.b;
                pdVar.getClass();
                final yvf yvfVar = this.c;
                final int i = 0;
                ((Executor) pdVar.c).execute(new Runnable() { // from class: svf
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                pdVar.f(sn1Var, yvfVar);
                                break;
                            default:
                                pdVar.f(sn1Var, yvfVar);
                                break;
                        }
                    }
                });
                return "setZoomRatio";
            default:
                final pd pdVar2 = this.b;
                pdVar2.getClass();
                final yvf yvfVar2 = this.c;
                final int i2 = 1;
                ((Executor) pdVar2.c).execute(new Runnable() { // from class: svf
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                pdVar2.f(sn1Var, yvfVar2);
                                break;
                            default:
                                pdVar2.f(sn1Var, yvfVar2);
                                break;
                        }
                    }
                });
                return "setLinearZoom";
        }
    }
}
