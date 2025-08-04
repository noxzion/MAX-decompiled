package defpackage;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class kre extends cre {
    public int X0;
    public ArrayList V0 = new ArrayList();
    public boolean W0 = true;
    public boolean Y0 = false;
    public int Z0 = 0;

    @Override // defpackage.cre
    public final void C(View view) {
        super.C(view);
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).C(view);
        }
    }

    @Override // defpackage.cre
    public final void D() {
        this.P0 = 0L;
        jre jreVar = new jre(this);
        for (int i = 0; i < this.V0.size(); i++) {
            cre creVar = (cre) this.V0.get(i);
            creVar.a(jreVar);
            creVar.D();
            long j = creVar.P0;
            if (this.W0) {
                this.P0 = Math.max(this.P0, j);
            } else {
                long j2 = this.P0;
                creVar.Q0 = j2;
                this.P0 = j2 + j;
            }
        }
    }

    @Override // defpackage.cre
    public final cre E(zqe zqeVar) {
        super.E(zqeVar);
        return this;
    }

    @Override // defpackage.cre
    public final void F(View view) {
        for (int i = 0; i < this.V0.size(); i++) {
            ((cre) this.V0.get(i)).F(view);
        }
        this.Y.remove(view);
    }

    @Override // defpackage.cre
    public final void G(View view) {
        super.G(view);
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).G(view);
        }
    }

    @Override // defpackage.cre
    public final void H() {
        if (this.V0.isEmpty()) {
            P();
            o();
            return;
        }
        jre jreVar = new jre();
        jreVar.b = this;
        Iterator it = this.V0.iterator();
        while (it.hasNext()) {
            ((cre) it.next()).a(jreVar);
        }
        this.X0 = this.V0.size();
        if (this.W0) {
            Iterator it2 = this.V0.iterator();
            while (it2.hasNext()) {
                ((cre) it2.next()).H();
            }
            return;
        }
        for (int i = 1; i < this.V0.size(); i++) {
            ((cre) this.V0.get(i - 1)).a(new ei0(1, (cre) this.V0.get(i)));
        }
        cre creVar = (cre) this.V0.get(0);
        if (creVar != null) {
            creVar.H();
        }
    }

    @Override // defpackage.cre
    public final void I(long j, long j2) {
        long j3 = this.P0;
        if (this.z0 != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > j3 && j2 > j3) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= j3 && j2 > j3)) {
            this.I0 = false;
            B(this, bre.f0, z);
        }
        if (this.W0) {
            for (int i = 0; i < this.V0.size(); i++) {
                ((cre) this.V0.get(i)).I(j, j2);
            }
        } else {
            int size = 1;
            while (true) {
                if (size >= this.V0.size()) {
                    size = this.V0.size();
                    break;
                } else if (((cre) this.V0.get(size)).Q0 > j2) {
                    break;
                } else {
                    size++;
                }
            }
            int i2 = size - 1;
            if (j >= j2) {
                while (i2 < this.V0.size()) {
                    cre creVar = (cre) this.V0.get(i2);
                    long j4 = creVar.Q0;
                    int i3 = i2;
                    long j5 = j - j4;
                    if (j5 < 0) {
                        break;
                    }
                    creVar.I(j5, j2 - j4);
                    i2 = i3 + 1;
                }
            } else {
                while (i2 >= 0) {
                    cre creVar2 = (cre) this.V0.get(i2);
                    long j6 = creVar2.Q0;
                    long j7 = j - j6;
                    creVar2.I(j7, j2 - j6);
                    if (j7 >= 0) {
                        break;
                    } else {
                        i2--;
                    }
                }
            }
        }
        if (this.z0 != null) {
            if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
                return;
            }
            if (j > j3) {
                this.I0 = true;
            }
            B(this, bre.g0, z);
        }
    }

    @Override // defpackage.cre
    public final void K(fja fjaVar) {
        this.N0 = fjaVar;
        this.Z0 |= 8;
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).K(fjaVar);
        }
    }

    @Override // defpackage.cre
    public final void L(TimeInterpolator timeInterpolator) {
        this.Z0 |= 1;
        ArrayList arrayList = this.V0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((cre) this.V0.get(i)).L(timeInterpolator);
            }
        }
        this.o = timeInterpolator;
    }

    @Override // defpackage.cre
    public final void M(hk9 hk9Var) {
        super.M(hk9Var);
        this.Z0 |= 4;
        if (this.V0 != null) {
            for (int i = 0; i < this.V0.size(); i++) {
                ((cre) this.V0.get(i)).M(hk9Var);
            }
        }
    }

    @Override // defpackage.cre
    public final void N(zed zedVar) {
        this.M0 = zedVar;
        this.Z0 |= 2;
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).N(zedVar);
        }
    }

    @Override // defpackage.cre
    public final void O(long j) {
        this.b = j;
    }

    @Override // defpackage.cre
    public final String Q(String str) {
        String strQ = super.Q(str);
        for (int i = 0; i < this.V0.size(); i++) {
            StringBuilder sbN = me4.n(strQ, "\n");
            sbN.append(((cre) this.V0.get(i)).Q(str + "  "));
            strQ = sbN.toString();
        }
        return strQ;
    }

    public final void R(zqe zqeVar) {
        super.a(zqeVar);
    }

    @Override // defpackage.cre
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final kre b(int i) {
        for (int i2 = 0; i2 < this.V0.size(); i2++) {
            ((cre) this.V0.get(i2)).b(i);
        }
        super.b(i);
        return this;
    }

    public final void T(cre creVar) {
        this.V0.add(creVar);
        creVar.z0 = this;
        long j = this.c;
        if (j >= 0) {
            creVar.J(j);
        }
        if ((this.Z0 & 1) != 0) {
            creVar.L(this.o);
        }
        if ((this.Z0 & 2) != 0) {
            creVar.N(this.M0);
        }
        if ((this.Z0 & 4) != 0) {
            creVar.M(this.O0);
        }
        if ((this.Z0 & 8) != 0) {
            creVar.K(this.N0);
        }
    }

    public final cre U(int i) {
        if (i < 0 || i >= this.V0.size()) {
            return null;
        }
        return (cre) this.V0.get(i);
    }

    @Override // defpackage.cre
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final void J(long j) {
        ArrayList arrayList;
        this.c = j;
        if (j < 0 || (arrayList = this.V0) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).J(j);
        }
    }

    public final void W(int i) {
        if (i == 0) {
            this.W0 = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(wn6.h(i, "Invalid parameter for TransitionSet ordering: "));
            }
            this.W0 = false;
        }
    }

    @Override // defpackage.cre
    public final void c(View view) {
        for (int i = 0; i < this.V0.size(); i++) {
            ((cre) this.V0.get(i)).c(view);
        }
        this.Y.add(view);
    }

    @Override // defpackage.cre
    public final void e() {
        super.e();
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).e();
        }
    }

    @Override // defpackage.cre
    public final void f(mre mreVar) {
        if (z(mreVar.b)) {
            Iterator it = this.V0.iterator();
            while (it.hasNext()) {
                cre creVar = (cre) it.next();
                if (creVar.z(mreVar.b)) {
                    creVar.f(mreVar);
                    mreVar.c.add(creVar);
                }
            }
        }
    }

    @Override // defpackage.cre
    public final void h(mre mreVar) {
        super.h(mreVar);
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).h(mreVar);
        }
    }

    @Override // defpackage.cre
    public final void i(mre mreVar) {
        if (z(mreVar.b)) {
            Iterator it = this.V0.iterator();
            while (it.hasNext()) {
                cre creVar = (cre) it.next();
                if (creVar.z(mreVar.b)) {
                    creVar.i(mreVar);
                    mreVar.c.add(creVar);
                }
            }
        }
    }

    @Override // defpackage.cre
    /* renamed from: l */
    public final cre clone() {
        kre kreVar = (kre) super.clone();
        kreVar.V0 = new ArrayList();
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            cre creVarClone = ((cre) this.V0.get(i)).clone();
            kreVar.V0.add(creVarClone);
            creVarClone.z0 = kreVar;
        }
        return kreVar;
    }

    @Override // defpackage.cre
    public final void n(ViewGroup viewGroup, nxc nxcVar, nxc nxcVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.b;
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            cre creVar = (cre) this.V0.get(i);
            if (j > 0 && (this.W0 || i == 0)) {
                long j2 = creVar.b;
                if (j2 > 0) {
                    creVar.O(j2 + j);
                } else {
                    creVar.O(j);
                }
            }
            creVar.n(viewGroup, nxcVar, nxcVar2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.cre
    public final void q(int i) {
        for (int i2 = 0; i2 < this.V0.size(); i2++) {
            ((cre) this.V0.get(i2)).q(i);
        }
        super.q(i);
    }

    @Override // defpackage.cre
    public final void r(ViewGroup viewGroup) {
        super.r(viewGroup);
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((cre) this.V0.get(i)).r(viewGroup);
        }
    }

    @Override // defpackage.cre
    public final boolean x() {
        for (int i = 0; i < this.V0.size(); i++) {
            if (((cre) this.V0.get(i)).x()) {
                return true;
            }
        }
        return false;
    }
}
