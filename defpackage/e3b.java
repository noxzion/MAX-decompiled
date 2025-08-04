package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e3b implements ls9 {
    public final fu1 a;
    public final vb9 b;
    public j3b c;
    public final io9 d;
    public j36 e;
    public boolean f = false;

    public e3b(fu1 fu1Var, vb9 vb9Var, io9 io9Var) {
        this.a = fu1Var;
        this.b = vb9Var;
        this.d = io9Var;
        synchronized (this) {
            this.c = (j3b) vb9Var.d();
        }
    }

    @Override // defpackage.ls9
    public final void a(Object obj) {
        gu1 gu1Var = (gu1) obj;
        gu1 gu1Var2 = gu1.CLOSING;
        j3b j3bVar = j3b.a;
        if (gu1Var == gu1Var2 || gu1Var == gu1.CLOSED || gu1Var == gu1.RELEASING || gu1Var == gu1.RELEASED) {
            b(j3bVar);
            if (this.f) {
                this.f = false;
                j36 j36Var = this.e;
                if (j36Var != null) {
                    j36Var.cancel(false);
                    this.e = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((gu1Var == gu1.OPENING || gu1Var == gu1.OPEN || gu1Var == gu1.PENDING_OPEN) && !this.f) {
            b(j3bVar);
            ArrayList arrayList = new ArrayList();
            fu1 fu1Var = this.a;
            j36 j36VarA = j36.a(hwf.f(new xz(this, fu1Var, arrayList, 23)));
            ss8 ss8Var = new ss8(19, this);
            mh4 mh4VarJ = pa2.j();
            j36VarA.getClass();
            oy1 oy1VarN = ct0.N(j36VarA, ss8Var, mh4VarJ);
            pt1 pt1Var = new pt1(2, this);
            oy1 oy1VarN2 = ct0.N(oy1VarN, new e3(pt1Var), pa2.j());
            this.e = oy1VarN2;
            ct0.a(oy1VarN2, new w4g(this, arrayList, fu1Var), pa2.j());
            this.f = true;
        }
    }

    public final void b(j3b j3bVar) {
        synchronized (this) {
            try {
                if (this.c.equals(j3bVar)) {
                    return;
                }
                this.c = j3bVar;
                Objects.toString(j3bVar);
                this.b.i(j3bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ls9
    public final void onError(Throwable th) {
        j36 j36Var = this.e;
        if (j36Var != null) {
            j36Var.cancel(false);
            this.e = null;
        }
        b(j3b.a);
    }
}
