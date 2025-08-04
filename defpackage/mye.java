package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class mye {
    public pye d;
    public pye e;
    public pye f;
    public va0 g;
    public pye h;
    public Rect i;
    public hu1 k;
    public hu1 l;
    public k5f m;
    public final HashSet a = new HashSet();
    public final Object b = new Object();
    public int c = 2;
    public Matrix j = new Matrix();
    public c2d n = c2d.a();
    public c2d o = c2d.a();

    public mye(pye pyeVar) {
        this.e = pyeVar;
        this.f = pyeVar;
    }

    public void A(Matrix matrix) {
        this.j = new Matrix(matrix);
    }

    public final boolean B(int i) {
        Size size;
        int iB = ((br6) this.f).B(-1);
        if (iB != -1 && iB == i) {
            return false;
        }
        oye oyeVarL = l(this.e);
        br6 br6Var = (br6) oyeVarL.r();
        int iB2 = br6Var.B(-1);
        if (iB2 == -1 || iB2 != i) {
            ((hp6) oyeVarL).e(i);
        }
        if (iB2 != -1 && i != -1 && iB2 != i) {
            if (Math.abs(z3d.O(i) - z3d.O(iB2)) % 180 == 90 && (size = (Size) br6Var.d(br6.F, null)) != null) {
                ((hp6) oyeVarL).d(new Size(size.getHeight(), size.getWidth()));
            }
        }
        this.e = oyeVarL.r();
        hu1 hu1VarC = c();
        if (hu1VarC == null) {
            this.f = this.e;
            return true;
        }
        this.f = o(hu1VarC.p(), this.d, this.h);
        return true;
    }

    public void C(Rect rect) {
        this.i = rect;
    }

    public final void D(hu1 hu1Var) {
        z();
        synchronized (this.b) {
            try {
                hu1 hu1Var2 = this.k;
                if (hu1Var == hu1Var2) {
                    this.a.remove(hu1Var2);
                    this.k = null;
                }
                hu1 hu1Var3 = this.l;
                if (hu1Var == hu1Var3) {
                    this.a.remove(hu1Var3);
                    this.l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = null;
        this.i = null;
        this.f = this.e;
        this.d = null;
        this.h = null;
    }

    public final void E(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.n = (c2d) list.get(0);
        if (list.size() > 1) {
            this.o = (c2d) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (xc4 xc4Var : ((c2d) it.next()).b()) {
                if (xc4Var.j == null) {
                    xc4Var.j = getClass();
                }
            }
        }
    }

    public final void a(hu1 hu1Var, hu1 hu1Var2, pye pyeVar, pye pyeVar2) {
        synchronized (this.b) {
            this.k = hu1Var;
            this.l = hu1Var2;
            this.a.add(hu1Var);
            if (hu1Var2 != null) {
                this.a.add(hu1Var2);
            }
        }
        this.d = pyeVar;
        this.h = pyeVar2;
        this.f = o(hu1Var.p(), this.d, this.h);
        s();
    }

    public final int b() {
        return ((Integer) ((br6) this.f).d(br6.D, -1)).intValue();
    }

    public final hu1 c() {
        hu1 hu1Var;
        synchronized (this.b) {
            hu1Var = this.k;
        }
        return hu1Var;
    }

    public final ot1 d() {
        synchronized (this.b) {
            try {
                hu1 hu1Var = this.k;
                if (hu1Var == null) {
                    return ot1.a;
                }
                return hu1Var.g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        hu1 hu1VarC = c();
        e07.o(hu1VarC, "No camera attached to use case: " + this);
        return hu1VarC.p().d();
    }

    public abstract pye f(boolean z, sye syeVar);

    public final String g() {
        String str = (String) this.f.d(gde.c0, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int h(hu1 hu1Var, boolean z) {
        int iL = hu1Var.p().l(k());
        return (hu1Var.n() || !z) ? iL : hqe.i(-iL);
    }

    public final hu1 i() {
        hu1 hu1Var;
        synchronized (this.b) {
            hu1Var = this.l;
        }
        return hu1Var;
    }

    public Set j() {
        return Collections.emptySet();
    }

    public final int k() {
        return ((br6) this.f).B(0);
    }

    public abstract oye l(ia3 ia3Var);

    public final boolean m(int i) {
        Iterator it = j().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if ((i & iIntValue) == iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final boolean n(hu1 hu1Var) {
        int iIntValue = ((Integer) ((br6) this.f).d(br6.E, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return hu1Var.d();
        }
        throw new AssertionError(wn6.h(iIntValue, "Unknown mirrorMode: "));
    }

    public final pye o(fu1 fu1Var, pye pyeVar, pye pyeVar2) {
        fc9 fc9VarC;
        if (pyeVar2 != null) {
            fc9VarC = fc9.e(pyeVar2);
            fc9VarC.a.remove(gde.c0);
        } else {
            fc9VarC = fc9.c();
        }
        boolean zL = this.e.l(br6.B);
        TreeMap treeMap = fc9VarC.a;
        if (zL || this.e.l(br6.F)) {
            z80 z80Var = br6.J;
            if (treeMap.containsKey(z80Var)) {
                treeMap.remove(z80Var);
            }
        }
        pye pyeVar3 = this.e;
        z80 z80Var2 = br6.J;
        if (pyeVar3.l(z80Var2)) {
            z80 z80Var3 = br6.H;
            if (treeMap.containsKey(z80Var3) && ((ibc) this.e.h(z80Var2)).b != null) {
                treeMap.remove(z80Var3);
            }
        }
        Iterator it = this.e.f().iterator();
        while (it.hasNext()) {
            ia3.p(fc9VarC, fc9VarC, this.e, (z80) it.next());
        }
        if (pyeVar != null) {
            for (z80 z80Var4 : pyeVar.f()) {
                if (!z80Var4.a.equals(gde.c0.a)) {
                    ia3.p(fc9VarC, fc9VarC, pyeVar, z80Var4);
                }
            }
        }
        if (treeMap.containsKey(br6.F)) {
            z80 z80Var5 = br6.B;
            if (treeMap.containsKey(z80Var5)) {
                treeMap.remove(z80Var5);
            }
        }
        z80 z80Var6 = br6.J;
        if (treeMap.containsKey(z80Var6) && ((ibc) fc9VarC.h(z80Var6)).c != 0) {
            fc9VarC.j(pye.q0, Boolean.TRUE);
        }
        return u(fu1Var, l(fc9VarC));
    }

    public final void p() {
        this.c = 1;
        r();
    }

    public final void q() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lye) it.next()).c(this);
        }
    }

    public final void r() {
        int iT = hr1.t(this.c);
        HashSet hashSet = this.a;
        if (iT == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((lye) it.next()).e(this);
            }
        } else {
            if (iT != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((lye) it2.next()).m(this);
            }
        }
    }

    public void s() {
    }

    public void t() {
    }

    public abstract pye u(fu1 fu1Var, oye oyeVar);

    public void v() {
    }

    public void w() {
    }

    public abstract va0 x(ia3 ia3Var);

    public abstract va0 y(va0 va0Var, va0 va0Var2);

    public void z() {
    }
}
