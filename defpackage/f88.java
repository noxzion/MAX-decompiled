package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final /* synthetic */ class f88 implements Runnable {
    public final /* synthetic */ Bundle X;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ ue b;
    public final /* synthetic */ r38 c;
    public final /* synthetic */ String o;

    public /* synthetic */ f88(ue ueVar, r38 r38Var, String str, Bundle bundle) {
        this.b = ueVar;
        this.c = r38Var;
        this.o = str;
        this.X = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        v1d v1dVar;
        switch (this.a) {
            case 0:
                ue ueVar = this.b;
                ((e88) ueVar.d).getClass();
                ((y44) ueVar.g).execute(new f88(ueVar, this.c, this.o, this.X));
                break;
            default:
                this.b.getClass();
                r38 r38Var = this.c;
                r38Var.K();
                q38 q38Var = r38Var.c;
                rue it = (!q38Var.isConnected() ? w1d.b : q38Var.Q0()).a.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    str = this.o;
                    if (zHasNext) {
                        v1dVar = (v1d) it.next();
                        if (v1dVar.a != 0 || !v1dVar.b.equals(str)) {
                        }
                    } else {
                        v1dVar = null;
                    }
                }
                if (v1dVar != null) {
                    r38Var.K();
                    w1d w1dVarQ0 = !q38Var.isConnected() ? w1d.b : q38Var.Q0();
                    w1dVarQ0.getClass();
                    if (w1dVarQ0.a.contains(v1dVar)) {
                        v1d v1dVar2 = new v1d(str, this.X);
                        Bundle bundle = Bundle.EMPTY;
                        r38Var.K();
                        ch7 ch7VarS0 = q38Var.isConnected() ? q38Var.S0(v1dVar2, bundle) : swb.A(new p2d(-100));
                        ch7VarS0.c(new p36(ch7VarS0, 0, new kh6(str)), lh4.a);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f88(ue ueVar, kc8 kc8Var, String str, Bundle bundle, r38 r38Var) {
        this.b = ueVar;
        this.o = str;
        this.X = bundle;
        this.c = r38Var;
    }
}
