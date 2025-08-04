package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class bg5 implements nn1 {
    public final /* synthetic */ AtomicBoolean X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ sm6 Z;
    public final /* synthetic */ lac a;
    public final /* synthetic */ fm6 b;
    public final /* synthetic */ m2d c;
    public final /* synthetic */ File o;
    public final /* synthetic */ lg8 w0;
    public final /* synthetic */ int x0;
    public final /* synthetic */ dg5 y0;
    public final /* synthetic */ gg5 z0;

    public bg5(gg5 gg5Var, lac lacVar, qm6 qm6Var, m2d m2dVar, File file, AtomicBoolean atomicBoolean, String str, sm6 sm6Var, lg8 lg8Var, int i, dg5 dg5Var) {
        this.z0 = gg5Var;
        this.a = lacVar;
        this.b = qm6Var;
        this.c = m2dVar;
        this.o = file;
        this.X = atomicBoolean;
        this.Y = str;
        this.Z = sm6Var;
        this.w0 = lg8Var;
        this.x0 = i;
        this.y0 = dg5Var;
    }

    @Override // defpackage.nn1
    public final void j(y0c y0cVar, xbc xbcVar) {
        f1c f1cVar = xbcVar.Z;
        try {
            String str = null;
            if (!xbcVar.m() || f1cVar == null) {
                zpe zpeVar = this.z0.c;
                int i = xbcVar.o;
                bd bdVar = (bd) zpeVar.a.getValue();
                if (!bdVar.a().c()) {
                    bdVar.g("HTTP_ERROR", String.valueOf(i));
                }
                gg5.a(this.z0, this.c, true, String.valueOf(xbcVar.o));
                int i2 = xbcVar.o;
                this.z0.getClass();
                try {
                    String strA = xbcVar.Y.a("X-Reason");
                    if (strA != null) {
                        str = strA;
                    }
                } catch (Exception unused) {
                }
                am6 am6VarO = pa2.o(i2, str);
                udd.q("gg5", "error uploading, e: " + am6VarO);
                this.z0.getClass();
                if (pa2.g.equals(am6VarO) || pa2.e.equals(am6VarO)) {
                    gg5 gg5Var = this.z0;
                    qm6 qm6Var = (qm6) this.b;
                    gg5Var.getClass();
                    gg5.f(qm6Var);
                } else if (pa2.c.equals(am6VarO) && this.X.compareAndSet(false, true)) {
                    long jE = gg5.e(xbcVar);
                    if (jE > 0) {
                        gg5 gg5Var2 = this.z0;
                        String str2 = this.c.a;
                        m2d m2dVar = new m2d();
                        m2dVar.f = gg5Var2.c.b();
                        m2dVar.a = str2;
                        y0c y0cVarB = ((qw9) this.z0.b.getValue()).b(this.z0.b(this.o, this.Y, this.Z, this.w0, jE, m2dVar, (qm6) this.b, this.x0));
                        dg5 dg5Var = this.y0;
                        synchronized (dg5Var) {
                            if (!dg5Var.b) {
                                dg5Var.a = y0cVarB;
                                y0cVarB.e(this);
                            }
                        }
                    } else {
                        gg5 gg5Var3 = this.z0;
                        qm6 qm6Var2 = (qm6) this.b;
                        gg5Var3.getClass();
                        qm6Var2.b("upload failed", am6VarO);
                    }
                } else {
                    gg5 gg5Var4 = this.z0;
                    qm6 qm6Var3 = (qm6) this.b;
                    gg5Var4.getClass();
                    qm6Var3.b("upload failed", am6VarO);
                }
            } else {
                gg5 gg5Var5 = this.z0;
                fm6 fm6Var = this.b;
                File file = this.o;
                gg5Var5.getClass();
                if (fm6Var != null) {
                    String strU = f1cVar.U();
                    long length = file.length();
                    qm6 qm6Var4 = (qm6) fm6Var;
                    if (!qm6Var4.w0.get()) {
                        qm6Var4.Y.b(new v82(qm6Var4, strU, length, 2));
                    }
                }
                gg5.a(this.z0, this.c, false, null);
            }
            if (f1cVar != null) {
                f1cVar.close();
            }
        } catch (Throwable th) {
            if (f1cVar != null) {
                try {
                    f1cVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.nn1
    public final void r(y0c y0cVar, IOException iOException) {
        lg8 lg8Var = gg5.d;
        udd.u("gg5", iOException, "onFailure %s", this.a);
        gg5 gg5Var = this.z0;
        bd bdVar = (bd) gg5Var.c.a.getValue();
        if (!bdVar.a().c()) {
            bdVar.g("HTTP_ERROR", iOException.getClass().getSimpleName());
        }
        udd.s("gg5", "onFailure", null);
        boolean z = iOException instanceof FileNotFoundException;
        fm6 fm6Var = this.b;
        if (z) {
            ((qm6) fm6Var).b("file not found", pa2.m);
        } else if ("FILE_ZERO_LENGTH".equals(iOException.getMessage())) {
            ((qm6) fm6Var).b("file is zero length", pa2.n);
        } else {
            String string = iOException.toString();
            qm6 qm6Var = (qm6) fm6Var;
            am6 am6Var = pa2.l;
            if (string != null) {
                am6Var = new am6(-1, "UNKNOWN_ERROR", string);
            }
            qm6Var.b("upload failed", am6Var);
        }
        gg5.a(gg5Var, this.c, true, iOException.getMessage());
    }
}
