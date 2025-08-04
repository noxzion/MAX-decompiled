package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class rm6 extends ms9 {
    public static final /* synthetic */ int Z = 0;
    public final String X;
    public final qmc Y;
    public final t97 a;
    public final int b;
    public final String c;
    public final String o;

    public rm6(t97 t97Var, int i, String str, String str2, String str3, qmc qmcVar) {
        this.a = t97Var;
        this.b = i;
        this.c = str;
        this.o = str2;
        this.X = str3;
        this.Y = qmcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        String strConcat;
        sm6 sm6VarB;
        long jG;
        String str;
        qm6 qm6Var;
        dg5 dg5Var = null;
        qm6 qm6Var2 = new qm6(bw9Var, this.a, this.b, this.c, this.o, this.X, this.Y.a());
        bw9Var.d(qm6Var2);
        if (qm6Var2.w0.get()) {
            return;
        }
        gm6 gm6Var = (gm6) qm6Var2.a.getValue();
        int i = qm6Var2.b;
        String str2 = qm6Var2.c;
        String str3 = qm6Var2.o;
        String str4 = qm6Var2.X;
        gg5 gg5Var = (gg5) gm6Var;
        gg5Var.getClass();
        udd.q("gg5", "upload");
        File file = new File(str2);
        if (!file.exists()) {
            qm6Var2.b("file not found", pa2.m);
        } else if (file.length() == 0) {
            qm6Var2.b("file is zero length", pa2.n);
        } else {
            int iT = hr1.t(i);
            if (iT == 0) {
                strConcat = "HTTP_UPLOAD_IMAGE";
            } else if (iT == 1) {
                strConcat = "HTTP_UPLOAD_AUDIO";
            } else if (iT == 2) {
                strConcat = "HTTP_UPLOAD_VIDEO";
            } else if (iT != 3) {
                if (i == 1) {
                    str = "PHOTO";
                } else if (i == 2) {
                    str = "AUDIO";
                } else if (i == 3) {
                    str = "VIDEO";
                } else if (i == 4) {
                    str = "FILE";
                } else {
                    if (i != 5) {
                        throw null;
                    }
                    str = "STICKER";
                }
                strConcat = "HTTP_UPLOAD_".concat(str);
            } else {
                strConcat = "HTTP_UPLOAD_FILE";
            }
            m2d m2dVar = new m2d();
            m2dVar.f = gg5Var.c.b();
            m2dVar.a = strConcat;
            int iT2 = hr1.t(i);
            lg8 lg8Var = iT2 != 0 ? (iT2 == 1 || iT2 == 2 || iT2 == 3 || iT2 == 4) ? gg5.d : null : gg5.e;
            try {
                u93 u93Var = new u93();
                u93Var.j(null, str4);
                sm6VarB = u93Var.b();
            } catch (IllegalArgumentException unused) {
                sm6VarB = null;
            }
            if (sm6VarB == null) {
                udd.s("gg5", "url is not valid - try to get new url from server", null);
                gg5.f(qm6Var2);
            } else {
                if (i == 5) {
                    jG = 0;
                } else {
                    jG = "upload failed";
                    try {
                        jG = i == 1 ? gg5Var.g(sm6VarB) : gg5Var.d(sm6VarB);
                    } catch (eg5 e) {
                        qm6 qm6Var3 = qm6Var2;
                        qm6Var3.b(jG, e.a);
                        qm6Var = qm6Var3;
                    } catch (IOException e2) {
                        qm6 qm6Var4 = qm6Var2;
                        String string = e2.toString();
                        am6 am6Var = pa2.l;
                        if (string != null) {
                            am6Var = new am6(-1, "UNKNOWN_ERROR", string);
                        }
                        qm6Var4.b(jG, am6Var);
                        qm6Var = qm6Var4;
                    }
                }
                if (jG >= 0) {
                    qm6 qm6Var5 = qm6Var2;
                    lac lacVarB = gg5Var.b(file, str3, sm6VarB, lg8Var, jG, m2dVar, qm6Var2, i);
                    y0c y0cVarB = ((qw9) gg5Var.b.getValue()).b(lacVarB);
                    dg5 dg5Var2 = new dg5();
                    dg5Var2.b = false;
                    dg5Var2.a = y0cVarB;
                    y0cVarB.e(new bg5(gg5Var, lacVarB, qm6Var5, m2dVar, file, new AtomicBoolean(), str3, sm6VarB, lg8Var, i, dg5Var2));
                    dg5Var = dg5Var2;
                    qm6Var = qm6Var5;
                    qm6Var.set(dg5Var);
                }
                udd.s("gg5", "url expired - try to get new url from server", null);
                gg5.f(qm6Var2);
            }
        }
        qm6Var = qm6Var2;
        qm6Var.set(dg5Var);
    }
}
