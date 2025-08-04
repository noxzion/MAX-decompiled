package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final /* synthetic */ class aye implements h73, yx7 {
    public final /* synthetic */ bye a;
    public final /* synthetic */ fwe b;

    public /* synthetic */ aye(bye byeVar, fwe fweVar) {
        this.a = byeVar;
        this.b = fweVar;
    }

    @Override // defpackage.h73
    public void b(x63 x63Var) {
        bye byeVar = this.a;
        fwe fweVar = this.b;
        byeVar.getClass();
        udd.q("bye", "removeUpload: upload=" + fweVar);
        synchronized (byeVar) {
            byeVar.a.c(fweVar).e(((zxe) byeVar.b.getValue()).c(fweVar)).a();
        }
        if (x63Var.h()) {
            return;
        }
        x63Var.b();
    }

    @Override // defpackage.yx7
    public void c(ex7 ex7Var) {
        wve wveVar;
        bye byeVar = this.a;
        fwe fweVar = this.b;
        byeVar.getClass();
        udd.q("bye", "getUpload: upload=" + fweVar);
        synchronized (byeVar) {
            try {
                wveVar = (wve) byeVar.a.d(fweVar).b();
            } catch (Exception unused) {
                wveVar = null;
            }
        }
        if (wveVar == null) {
            try {
                ax7 ax7VarD = ((zxe) byeVar.b.getValue()).d(fweVar);
                dye dyeVar = byeVar.a;
                Objects.requireNonNull(dyeVar);
                wveVar = (wve) new zx7(ax7VarD, new xle(7, dyeVar), z3d.j, z3d.i).b();
            } catch (Exception unused2) {
            }
        }
        if (ex7Var.h()) {
            return;
        }
        if (wveVar == null) {
            ex7Var.b();
        } else {
            ex7Var.a(wveVar);
        }
    }
}
