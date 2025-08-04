package defpackage;

import java.io.File;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final /* synthetic */ class u95 implements q3e {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u95(Object obj, Serializable serializable, int i) {
        this.a = i;
        this.c = obj;
        this.b = serializable;
    }

    @Override // defpackage.q3e
    public final Object get() {
        switch (this.a) {
            case 0:
                w95 w95Var = (w95) this.c;
                w95Var.getClass();
                return w95Var.a(new rz3(w95Var, 3, (long[]) this.b));
            case 1:
                aa5 aa5Var = (aa5) this.c;
                aa5Var.getClass();
                sid sidVar = new sid();
                aa5Var.f.put(Long.valueOf(((gy9) aa5Var.a).f(4, (long[]) this.b)), sidVar);
                return sidVar;
            default:
                tae taeVar = (tae) this.c;
                fce fceVar = (fce) taeVar.b.getValue();
                ((j2b) ((g2b) taeVar.c.getValue())).b.getClass();
                qmc qmcVarB = ((nbe) ((mbe) taeVar.X.getValue())).b();
                fceVar.getClass();
                return new zl6((r7e) fceVar.a, (File) this.b, qmcVarB);
        }
    }
}
