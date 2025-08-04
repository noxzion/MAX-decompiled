package defpackage;

import android.util.Pair;
import android.util.Printer;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import ru.ok.messages.views.widgets.ContextMenuGridLayout;

/* loaded from: classes.dex */
public final class xb6 {
    public final boolean a;
    public w4g d;
    public w4g f;
    public w4g h;
    public int[] j;
    public int[] l;
    public vb6[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ dc6 x;
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final bc6 v = new bc6(0);
    public final bc6 w = new bc6(-100000);

    public xb6(ContextMenuGridLayout contextMenuGridLayout, boolean z) {
        this.x = contextMenuGridLayout;
        this.a = z;
    }

    public static void k(ArrayList arrayList, zb6 zb6Var, bc6 bc6Var, boolean z) {
        if (zb6Var.a() == 0) {
            return;
        }
        if (z) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((vb6) it.next()).a.equals(zb6Var)) {
                    return;
                }
            }
        }
        arrayList.add(new vb6(zb6Var, bc6Var));
    }

    public static boolean n(int[] iArr, vb6 vb6Var) {
        if (!vb6Var.c) {
            return false;
        }
        zb6 zb6Var = vb6Var.a;
        int i = zb6Var.a;
        int i2 = iArr[i] + vb6Var.b.a;
        int i3 = zb6Var.b;
        if (i2 <= iArr[i3]) {
            return false;
        }
        iArr[i3] = i2;
        return true;
    }

    public final String a(ArrayList arrayList) {
        StringBuilder sb;
        String str = this.a ? "x" : "y";
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            vb6 vb6Var = (vb6) it.next();
            if (z) {
                z = false;
            } else {
                sb2.append(", ");
            }
            zb6 zb6Var = vb6Var.a;
            int i = zb6Var.a;
            int i2 = vb6Var.b.a;
            int i3 = zb6Var.b;
            if (i < i3) {
                sb = new StringBuilder();
                sb.append(str);
                sb.append(i3);
                sb.append("-");
                sb.append(str);
                sb.append(i);
                sb.append(">=");
            } else {
                sb = new StringBuilder();
                sb.append(str);
                sb.append(i);
                sb.append("-");
                sb.append(str);
                sb.append(i3);
                sb.append("<=");
                i2 = -i2;
            }
            sb.append(i2);
            sb2.append(sb.toString());
        }
        return sb2.toString();
    }

    public final void b(w4g w4gVar, boolean z) {
        for (bc6 bc6Var : (bc6[]) ((Object[]) w4gVar.o)) {
            bc6Var.a = Integer.MIN_VALUE;
        }
        yb6[] yb6VarArr = (yb6[]) ((Object[]) g().o);
        for (int i = 0; i < yb6VarArr.length; i++) {
            int iD = yb6VarArr[i].d(z);
            bc6 bc6Var2 = (bc6) ((Object[]) w4gVar.o)[((int[]) w4gVar.b)[i]];
            int i2 = bc6Var2.a;
            if (!z) {
                iD = -iD;
            }
            bc6Var2.a = Math.max(i2, iD);
        }
    }

    public final void c(boolean z) {
        int[] iArr = z ? this.j : this.l;
        dc6 dc6Var = this.x;
        int childCount = dc6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = dc6Var.getChildAt(i);
            if (childAt.getVisibility() != 8) {
                ac6 ac6Var = (ac6) childAt.getLayoutParams();
                boolean z2 = this.a;
                zb6 zb6Var = (z2 ? ac6Var.b : ac6Var.a).b;
                int i2 = z ? zb6Var.a : zb6Var.b;
                iArr[i2] = Math.max(iArr[i2], dc6Var.f(childAt, z2, z));
            }
        }
    }

    public final w4g d(boolean z) {
        zb6 zb6Var;
        wb6 wb6Var = new wb6(zb6.class, bc6.class);
        cc6[] cc6VarArr = (cc6[]) ((Object[]) g().c);
        int length = cc6VarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                zb6Var = cc6VarArr[i].b;
            } else {
                zb6 zb6Var2 = cc6VarArr[i].b;
                zb6Var = new zb6(zb6Var2.b, zb6Var2.a);
            }
            bc6 bc6Var = new bc6();
            bc6Var.a = Integer.MIN_VALUE;
            wb6Var.add(Pair.create(zb6Var, bc6Var));
        }
        return wb6Var.a();
    }

    public final vb6[] e() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (this.f == null) {
                this.f = d(true);
            }
            if (!this.g) {
                b(this.f, true);
                this.g = true;
            }
            w4g w4gVar = this.f;
            int i = 0;
            while (true) {
                zb6[] zb6VarArr = (zb6[]) ((Object[]) w4gVar.c);
                if (i >= zb6VarArr.length) {
                    break;
                }
                k(arrayList, zb6VarArr[i], ((bc6[]) ((Object[]) w4gVar.o))[i], false);
                i++;
            }
            if (this.h == null) {
                this.h = d(false);
            }
            if (!this.i) {
                b(this.h, false);
                this.i = true;
            }
            w4g w4gVar2 = this.h;
            int i2 = 0;
            while (true) {
                zb6[] zb6VarArr2 = (zb6[]) ((Object[]) w4gVar2.c);
                if (i2 >= zb6VarArr2.length) {
                    break;
                }
                k(arrayList2, zb6VarArr2[i2], ((bc6[]) ((Object[]) w4gVar2.o))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < f()) {
                    int i4 = i3 + 1;
                    k(arrayList, new zb6(i3, i4), new bc6(0), true);
                    i3 = i4;
                }
            }
            int iF = f();
            k(arrayList, new zb6(0, iF), this.v, false);
            k(arrayList2, new zb6(iF, 0), this.w, false);
            vb6[] vb6VarArrR = r(arrayList);
            vb6[] vb6VarArrR2 = r(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(vb6VarArrR.getClass().getComponentType(), vb6VarArrR.length + vb6VarArrR2.length);
            System.arraycopy(vb6VarArrR, 0, objArr, 0, vb6VarArrR.length);
            System.arraycopy(vb6VarArrR2, 0, objArr, vb6VarArrR.length, vb6VarArrR2.length);
            this.n = (vb6[]) objArr;
        }
        if (!this.o) {
            if (this.f == null) {
                this.f = d(true);
            }
            if (!this.g) {
                b(this.f, true);
                this.g = true;
            }
            if (this.h == null) {
                this.h = d(false);
            }
            if (!this.i) {
                b(this.h, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int f() {
        return Math.max(this.b, i());
    }

    public final w4g g() {
        int iE;
        int i;
        w4g w4gVar = this.d;
        boolean z = this.a;
        dc6 dc6Var = this.x;
        if (w4gVar == null) {
            wb6 wb6Var = new wb6(cc6.class, yb6.class);
            int childCount = dc6Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ac6 ac6Var = (ac6) dc6Var.getChildAt(i2).getLayoutParams();
                cc6 cc6Var = z ? ac6Var.b : ac6Var.a;
                wb6Var.add(Pair.create(cc6Var, cc6Var.a(z).o()));
            }
            this.d = wb6Var.a();
        }
        if (!this.e) {
            for (yb6 yb6Var : (yb6[]) ((Object[]) this.d.o)) {
                yb6Var.c();
            }
            int childCount2 = dc6Var.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                View childAt = dc6Var.getChildAt(i3);
                ac6 ac6Var2 = (ac6) childAt.getLayoutParams();
                cc6 cc6Var2 = z ? ac6Var2.b : ac6Var2.a;
                if (childAt.getVisibility() == 8) {
                    iE = 0;
                } else {
                    iE = dc6Var.e(childAt, z, false) + dc6Var.e(childAt, z, true) + (z ? childAt.getMeasuredWidth() : childAt.getMeasuredHeight());
                }
                if (cc6Var2.d == 0.0f) {
                    i = 0;
                } else {
                    if (this.t == null) {
                        this.t = new int[dc6Var.getChildCount()];
                    }
                    i = this.t[i3];
                }
                int i4 = iE + i;
                w4g w4gVar2 = this.d;
                yb6 yb6Var2 = (yb6) ((Object[]) w4gVar2.o)[((int[]) w4gVar2.b)[i3]];
                yb6Var2.c = ((cc6Var2.c == dc6.J0 && cc6Var2.d == 0.0f) ? 0 : 2) & yb6Var2.c;
                int iM = cc6Var2.a(z).m(childAt, i4, dc6Var.getLayoutMode());
                yb6Var2.b(iM, i4 - iM);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] h() {
        boolean z;
        if (this.p == null) {
            this.p = new int[f() + 1];
        }
        if (!this.q) {
            int[] iArr = this.p;
            boolean z2 = this.s;
            dc6 dc6Var = this.x;
            float f = 0.0f;
            boolean z3 = this.a;
            if (!z2) {
                int childCount = dc6Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    View childAt = dc6Var.getChildAt(i);
                    if (childAt.getVisibility() != 8) {
                        ac6 ac6Var = (ac6) childAt.getLayoutParams();
                        if ((z3 ? ac6Var.b : ac6Var.a).d != 0.0f) {
                            z = true;
                            break;
                        }
                    }
                    i++;
                }
                this.r = z;
                this.s = true;
            }
            if (this.r) {
                if (this.t == null) {
                    this.t = new int[dc6Var.getChildCount()];
                }
                Arrays.fill(this.t, 0);
                q(e(), iArr, true);
                int childCount2 = (dc6Var.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = dc6Var.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        View childAt2 = dc6Var.getChildAt(i2);
                        if (childAt2.getVisibility() != 8) {
                            ac6 ac6Var2 = (ac6) childAt2.getLayoutParams();
                            f += (z3 ? ac6Var2.b : ac6Var2.a).d;
                        }
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        m();
                        p(i5, f);
                        boolean zQ = q(e(), iArr, false);
                        if (zQ) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = zQ;
                    }
                    if (i3 > 0 && !z4) {
                        m();
                        p(i3, f);
                        q(e(), iArr, true);
                    }
                }
            } else {
                q(e(), iArr, true);
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int i() {
        if (this.c == Integer.MIN_VALUE) {
            dc6 dc6Var = this.x;
            int childCount = dc6Var.getChildCount();
            int iMax = -1;
            for (int i = 0; i < childCount; i++) {
                ac6 ac6Var = (ac6) dc6Var.getChildAt(i).getLayoutParams();
                zb6 zb6Var = (this.a ? ac6Var.b : ac6Var.a).b;
                iMax = Math.max(Math.max(Math.max(iMax, zb6Var.a), zb6Var.b), zb6Var.a());
            }
            this.c = Math.max(0, iMax != -1 ? iMax : Integer.MIN_VALUE);
        }
        return this.c;
    }

    public final int j(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            this.v.a = 0;
            this.w.a = -size;
            this.q = false;
            return h()[f()];
        }
        if (mode == 0) {
            this.v.a = 0;
            this.w.a = -100000;
            this.q = false;
            return h()[f()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        this.v.a = size;
        this.w.a = -size;
        this.q = false;
        return h()[f()];
    }

    public final void l() {
        this.c = Integer.MIN_VALUE;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        m();
    }

    public final void m() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void o(int i) {
        if (i == Integer.MIN_VALUE || i >= i()) {
            this.b = i;
        } else {
            dc6.g((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void p(int i, float f) {
        Arrays.fill(this.t, 0);
        dc6 dc6Var = this.x;
        int childCount = dc6Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = dc6Var.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                ac6 ac6Var = (ac6) childAt.getLayoutParams();
                float f2 = (this.a ? ac6Var.b : ac6Var.a).d;
                if (f2 != 0.0f) {
                    int iRound = Math.round((i * f2) / f);
                    this.t[i2] = iRound;
                    i -= iRound;
                    f -= f2;
                }
            }
        }
    }

    public final boolean q(vb6[] vb6VarArr, int[] iArr, boolean z) {
        String str = this.a ? "horizontal" : "vertical";
        int iF = f() + 1;
        boolean[] zArr = null;
        for (int i = 0; i < vb6VarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < iF; i2++) {
                boolean zN = false;
                for (vb6 vb6Var : vb6VarArr) {
                    zN |= n(iArr, vb6Var);
                }
                if (!zN) {
                    if (zArr != null) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i3 = 0; i3 < vb6VarArr.length; i3++) {
                            vb6 vb6Var2 = vb6VarArr[i3];
                            if (zArr[i3]) {
                                arrayList.add(vb6Var2);
                            }
                            if (!vb6Var2.c) {
                                arrayList2.add(vb6Var2);
                            }
                        }
                        Printer printer = this.x.z0;
                        StringBuilder sbN = me4.n(str, " constraints: ");
                        sbN.append(a(arrayList));
                        sbN.append(" are inconsistent; permanently removing: ");
                        sbN.append(a(arrayList2));
                        sbN.append(". ");
                        printer.println(sbN.toString());
                    }
                    return true;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr2 = new boolean[vb6VarArr.length];
            for (int i4 = 0; i4 < iF; i4++) {
                int length = vb6VarArr.length;
                for (int i5 = 0; i5 < length; i5++) {
                    zArr2[i5] = zArr2[i5] | n(iArr, vb6VarArr[i5]);
                }
            }
            if (i == 0) {
                zArr = zArr2;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= vb6VarArr.length) {
                    break;
                }
                if (zArr2[i6]) {
                    vb6 vb6Var3 = vb6VarArr[i6];
                    zb6 zb6Var = vb6Var3.a;
                    if (zb6Var.a >= zb6Var.b) {
                        vb6Var3.c = false;
                        break;
                    }
                }
                i6++;
            }
        }
        return true;
    }

    public final vb6[] r(ArrayList arrayList) {
        ope opeVar = new ope(this, (vb6[]) arrayList.toArray(new vb6[arrayList.size()]));
        int length = ((vb6[][]) opeVar.X).length;
        for (int i = 0; i < length; i++) {
            opeVar.Z(i);
        }
        return (vb6[]) opeVar.o;
    }
}
