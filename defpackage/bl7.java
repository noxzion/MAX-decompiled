package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final class bl7 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public bl7(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    public final cl7 a(pl7 pl7Var, tk7 tk7Var) {
        int i = 1;
        boolean z = tk7Var instanceof mz;
        t97 t97Var = this.b;
        t97 t97Var2 = this.a;
        if (!z) {
            return new cl7(pl7Var, (pwc) t97Var2.getValue(), (mbe) t97Var.getValue(), tk7Var);
        }
        pwc pwcVar = (pwc) t97Var2.getValue();
        mbe mbeVar = (mbe) t97Var.getValue();
        mz mzVar = (mz) tk7Var;
        ry ryVar = (ry) this.c.getValue();
        oz ozVar = new oz(pl7Var, pwcVar, mbeVar, mzVar);
        String str = mzVar.y0.r;
        if (str != null && str.length() != 0) {
            pwcVar.o(mzVar, new File(mzVar.y0.r));
            pl7Var.C(false);
            return ozVar;
        }
        udd.q("oz", "Start download attach");
        pl7Var.C(true);
        j8e j8eVarA = ryVar.a(mzVar.y0);
        j8eVarA.G(new j9(ozVar, i, mzVar), new rgc(4, ozVar));
        ozVar.Y = j8eVarA;
        return ozVar;
    }
}
