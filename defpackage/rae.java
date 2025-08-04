package defpackage;

import java.io.File;
import java.util.Arrays;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class rae implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tae b;
    public final /* synthetic */ ea6 c;

    public /* synthetic */ rae(tae taeVar, ea6 ea6Var, int i) {
        this.a = i;
        this.b = taeVar;
        this.c = ea6Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        int i = 2;
        ea6 ea6Var = this.c;
        tae taeVar = this.b;
        switch (this.a) {
            case 0:
                sae saeVar = (sae) obj;
                taeVar.getClass();
                boolean z = saeVar.b;
                File file = saeVar.a;
                if (!z) {
                    udd.q("tae", "Hasn't tam emoji font file");
                    udd.q("tae", "Download font");
                    if (!tic.c(taeVar.x0)) {
                        udd.q("tae", "Font already downloading");
                        break;
                    } else {
                        t97 t97Var = taeVar.Z;
                        ((ed3) t97Var.getValue()).c(taeVar);
                        if (((ed3) t97Var.getValue()).b() == wd3.c) {
                            et9 et9Var = new et9(new u95(taeVar, file, i), 0);
                            lce lceVar = (lce) taeVar.a.getValue();
                            lceVar.getClass();
                            fv9 fv9VarO = new au9(et9Var, new ice(lceVar, 5, i), 6).o(5L, z3d.l);
                            mbe mbeVar = (mbe) taeVar.X.getValue();
                            mbeVar.getClass();
                            ov9 ov9VarR = fv9VarO.r(((nbe) mbeVar).a());
                            c97 c97Var = new c97(new xz(taeVar, file, ea6Var, 29), new rae(taeVar, ea6Var, i), z3d.i);
                            ov9VarR.a(c97Var);
                            taeVar.x0 = c97Var;
                            break;
                        } else {
                            if (ea6Var != null) {
                                ea6Var.N();
                            }
                            udd.R("tae", null, "Can't download now. Waiting for Wi-Fi", Arrays.copyOf(new Object[0], 0));
                            break;
                        }
                    }
                } else {
                    udd.q("tae", "Has tam emoji font file");
                    taeVar.d(file, ea6Var);
                    break;
                }
            case 1:
                ((r4a) ((g15) taeVar.Y.getValue())).c(new HandledException("Can't read emoji font", (Throwable) obj), true);
                if (ea6Var != null) {
                    ea6Var.N();
                }
                taeVar.y0 = null;
                break;
            default:
                ((r4a) ((g15) taeVar.Y.getValue())).c(new HandledException("Can't download emoji font", (Throwable) obj), true);
                if (ea6Var != null) {
                    ea6Var.N();
                }
                ((ed3) taeVar.Z.getValue()).e(taeVar);
                taeVar.y0 = null;
                break;
        }
    }
}
