package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class cre implements Cloneable {
    public static final Animator[] R0 = new Animator[0];
    public static final int[] S0 = {2, 1, 3, 4};
    public static final hk9 T0 = new hk9(18);
    public static final ThreadLocal U0 = new ThreadLocal();
    public ArrayList B0;
    public ArrayList C0;
    public zqe[] D0;
    public zed M0;
    public fja N0;
    public long P0;
    public long Q0;
    public final String a = getClass().getName();
    public long b = -1;
    public long c = -1;
    public TimeInterpolator o = null;
    public final ArrayList X = new ArrayList();
    public final ArrayList Y = new ArrayList();
    public ArrayList Z = null;
    public ArrayList w0 = null;
    public nxc x0 = new nxc(16);
    public nxc y0 = new nxc(16);
    public kre z0 = null;
    public final int[] A0 = S0;
    public final ArrayList E0 = new ArrayList();
    public Animator[] F0 = R0;
    public int G0 = 0;
    public boolean H0 = false;
    public boolean I0 = false;
    public cre J0 = null;
    public ArrayList K0 = null;
    public ArrayList L0 = new ArrayList();
    public hk9 O0 = T0;

    public static boolean A(mre mreVar, mre mreVar2, String str) {
        Object obj = mreVar.a.get(str);
        Object obj2 = mreVar2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static void d(nxc nxcVar, View view, mre mreVar) {
        ((yr) nxcVar.a).put(view, mreVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) nxcVar.b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = eaf.a;
        String strK = t9f.k(view);
        if (strK != null) {
            yr yrVar = (yr) nxcVar.o;
            if (yrVar.containsKey(strK)) {
                yrVar.put(strK, null);
            } else {
                yrVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                uq7 uq7Var = (uq7) nxcVar.c;
                if (uq7Var.d(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    uq7Var.f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) uq7Var.c(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    uq7Var.f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static ArrayList p(ArrayList arrayList, int i) {
        if (i > 0) {
            Integer numValueOf = Integer.valueOf(i);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(numValueOf)) {
                arrayList.add(numValueOf);
            }
        }
        return arrayList;
    }

    public static yr u() {
        ThreadLocal threadLocal = U0;
        yr yrVar = (yr) threadLocal.get();
        if (yrVar != null) {
            return yrVar;
        }
        yr yrVar2 = new yr();
        threadLocal.set(yrVar2);
        return yrVar2;
    }

    public final void B(cre creVar, bre breVar, boolean z) {
        cre creVar2 = this.J0;
        if (creVar2 != null) {
            creVar2.B(creVar, breVar, z);
        }
        ArrayList arrayList = this.K0;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.K0.size();
        zqe[] zqeVarArr = this.D0;
        if (zqeVarArr == null) {
            zqeVarArr = new zqe[size];
        }
        this.D0 = null;
        zqe[] zqeVarArr2 = (zqe[]) this.K0.toArray(zqeVarArr);
        for (int i = 0; i < size; i++) {
            breVar.c(zqeVarArr2[i], creVar, z);
            zqeVarArr2[i] = null;
        }
        this.D0 = zqeVarArr2;
    }

    public void C(View view) {
        if (this.I0) {
            return;
        }
        ArrayList arrayList = this.E0;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.F0);
        this.F0 = R0;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.F0 = animatorArr;
        B(this, bre.i0, false);
        this.H0 = true;
    }

    public void D() {
        yr yrVarU = u();
        this.P0 = 0L;
        for (int i = 0; i < this.L0.size(); i++) {
            Animator animator = (Animator) this.L0.get(i);
            wqe wqeVar = (wqe) yrVarU.get(animator);
            if (animator != null && wqeVar != null) {
                long j = this.c;
                Animator animator2 = wqeVar.f;
                if (j >= 0) {
                    animator2.setDuration(j);
                }
                long j2 = this.b;
                if (j2 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j2);
                }
                TimeInterpolator timeInterpolator = this.o;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.E0.add(animator);
                this.P0 = Math.max(this.P0, xqe.a(animator));
            }
        }
        this.L0.clear();
    }

    public cre E(zqe zqeVar) {
        cre creVar;
        ArrayList arrayList = this.K0;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(zqeVar) && (creVar = this.J0) != null) {
            creVar.E(zqeVar);
        }
        if (this.K0.size() == 0) {
            this.K0 = null;
        }
        return this;
    }

    public void F(View view) {
        this.Y.remove(view);
    }

    public void G(View view) {
        if (this.H0) {
            if (!this.I0) {
                ArrayList arrayList = this.E0;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.F0);
                this.F0 = R0;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.F0 = animatorArr;
                B(this, bre.j0, false);
            }
            this.H0 = false;
        }
    }

    public void H() {
        P();
        yr yrVarU = u();
        Iterator it = this.L0.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (yrVarU.containsKey(animator)) {
                P();
                if (animator != null) {
                    animator.addListener(new eh(this, yrVarU, false, 5));
                    long j = this.c;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.b;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.o;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new l6(10, this));
                    animator.start();
                }
            }
        }
        this.L0.clear();
        o();
    }

    public void I(long j, long j2) {
        long j3 = this.P0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.I0 = false;
            B(this, bre.f0, z);
        }
        ArrayList arrayList = this.E0;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.F0);
        this.F0 = R0;
        for (int i = 0; i < size; i++) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            xqe.b(animator, Math.min(Math.max(0L, j), xqe.a(animator)));
        }
        this.F0 = animatorArr;
        if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j3) {
            this.I0 = true;
        }
        B(this, bre.g0, z);
    }

    public void J(long j) {
        this.c = j;
    }

    public void K(fja fjaVar) {
        this.N0 = fjaVar;
    }

    public void L(TimeInterpolator timeInterpolator) {
        this.o = timeInterpolator;
    }

    public void M(hk9 hk9Var) {
        if (hk9Var == null) {
            this.O0 = T0;
        } else {
            this.O0 = hk9Var;
        }
    }

    public void N(zed zedVar) {
        this.M0 = zedVar;
    }

    public void O(long j) {
        this.b = j;
    }

    public final void P() {
        if (this.G0 == 0) {
            B(this, bre.f0, false);
            this.I0 = false;
        }
        this.G0++;
    }

    public String Q(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.c != -1) {
            sb.append("dur(");
            sb.append(this.c);
            sb.append(") ");
        }
        if (this.b != -1) {
            sb.append("dly(");
            sb.append(this.b);
            sb.append(") ");
        }
        if (this.o != null) {
            sb.append("interp(");
            sb.append(this.o);
            sb.append(") ");
        }
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(zqe zqeVar) {
        if (this.K0 == null) {
            this.K0 = new ArrayList();
        }
        this.K0.add(zqeVar);
    }

    public void b(int i) {
        if (i != 0) {
            this.X.add(Integer.valueOf(i));
        }
    }

    public void c(View view) {
        this.Y.add(view);
    }

    public void e() {
        ArrayList arrayList = this.E0;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.F0);
        this.F0 = R0;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.F0 = animatorArr;
        B(this, bre.h0, false);
    }

    public abstract void f(mre mreVar);

    public final void g(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.Z;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            if (view.getParent() instanceof ViewGroup) {
                mre mreVar = new mre(view);
                if (z) {
                    i(mreVar);
                } else {
                    f(mreVar);
                }
                mreVar.c.add(this);
                h(mreVar);
                if (z) {
                    d(this.x0, view, mreVar);
                } else {
                    d(this.y0, view, mreVar);
                }
            }
            if (view instanceof ViewGroup) {
                ArrayList arrayList2 = this.w0;
                if (arrayList2 == null || !arrayList2.contains(Integer.valueOf(id))) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        g(viewGroup.getChildAt(i), z);
                    }
                }
            }
        }
    }

    public void h(mre mreVar) {
        if (this.M0 != null) {
            HashMap map = mreVar.a;
            if (map.isEmpty()) {
                return;
            }
            this.M0.getClass();
            String[] strArr = zed.c;
            for (int i = 0; i < 2; i++) {
                if (!map.containsKey(strArr[i])) {
                    this.M0.getClass();
                    Integer numValueOf = (Integer) map.get("android:visibility:visibility");
                    View view = mreVar.b;
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(view.getVisibility());
                    }
                    map.put("android:visibilityPropagation:visibility", numValueOf);
                    int[] iArr = {iRound, 0};
                    view.getLocationOnScreen(iArr);
                    int iRound = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + iRound;
                    int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = iRound2;
                    iArr[1] = (view.getHeight() / 2) + iRound2;
                    map.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void i(mre mreVar);

    public final void j(ViewGroup viewGroup, boolean z) {
        k(z);
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y;
        if (size <= 0 && arrayList2.size() <= 0) {
            g(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                mre mreVar = new mre(viewFindViewById);
                if (z) {
                    i(mreVar);
                } else {
                    f(mreVar);
                }
                mreVar.c.add(this);
                h(mreVar);
                if (z) {
                    d(this.x0, viewFindViewById, mreVar);
                } else {
                    d(this.y0, viewFindViewById, mreVar);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            mre mreVar2 = new mre(view);
            if (z) {
                i(mreVar2);
            } else {
                f(mreVar2);
            }
            mreVar2.c.add(this);
            h(mreVar2);
            if (z) {
                d(this.x0, view, mreVar2);
            } else {
                d(this.y0, view, mreVar2);
            }
        }
    }

    public final void k(boolean z) {
        if (z) {
            ((yr) this.x0.a).clear();
            ((SparseArray) this.x0.b).clear();
            ((uq7) this.x0.c).a();
        } else {
            ((yr) this.y0.a).clear();
            ((SparseArray) this.y0.b).clear();
            ((uq7) this.y0.c).a();
        }
    }

    @Override // 
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public cre clone() {
        try {
            cre creVar = (cre) super.clone();
            creVar.L0 = new ArrayList();
            creVar.x0 = new nxc(16);
            creVar.y0 = new nxc(16);
            creVar.B0 = null;
            creVar.C0 = null;
            creVar.getClass();
            creVar.J0 = this;
            creVar.K0 = null;
            return creVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Animator m(ViewGroup viewGroup, mre mreVar, mre mreVar2) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.view.ViewGroup r27, defpackage.nxc r28, defpackage.nxc r29, java.util.ArrayList r30, java.util.ArrayList r31) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cre.n(android.view.ViewGroup, nxc, nxc, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void o() {
        int i = this.G0 - 1;
        this.G0 = i;
        if (i == 0) {
            B(this, bre.g0, false);
            for (int i2 = 0; i2 < ((uq7) this.x0.c).h(); i2++) {
                View view = (View) ((uq7) this.x0.c).i(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((uq7) this.y0.c).h(); i3++) {
                View view2 = (View) ((uq7) this.y0.c).i(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.I0 = true;
        }
    }

    public void q(int i) {
        this.Z = p(this.Z, i);
    }

    public void r(ViewGroup viewGroup) {
        yr yrVarU = u();
        int i = yrVarU.c;
        if (viewGroup == null || i == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        yr yrVar = new yr(yrVarU);
        yrVarU.clear();
        for (int i2 = i - 1; i2 >= 0; i2--) {
            wqe wqeVar = (wqe) yrVar.i(i2);
            if (wqeVar.a != null && windowId.equals(wqeVar.d)) {
                ((Animator) yrVar.f(i2)).end();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r5 = r5.C0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r5 = r5.B0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        return (defpackage.mre) r5.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.mre s(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            kre r0 = r5.z0
            if (r0 == 0) goto L9
            mre r5 = r0.s(r6, r7)
            return r5
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList r0 = r5.B0
            goto L10
        Le:
            java.util.ArrayList r0 = r5.C0
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            mre r4 = (defpackage.mre) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.b
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList r5 = r5.C0
            goto L36
        L34:
            java.util.ArrayList r5 = r5.B0
        L36:
            java.lang.Object r5 = r5.get(r3)
            r1 = r5
            mre r1 = (defpackage.mre) r1
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cre.s(android.view.View, boolean):mre");
    }

    public final cre t() {
        kre kreVar = this.z0;
        return kreVar != null ? kreVar.t() : this;
    }

    public final String toString() {
        return Q("");
    }

    public String[] v() {
        return null;
    }

    public final mre w(View view, boolean z) {
        kre kreVar = this.z0;
        if (kreVar != null) {
            return kreVar.w(view, z);
        }
        return (mre) ((yr) (z ? this.x0 : this.y0).a).get(view);
    }

    public boolean x() {
        return !this.E0.isEmpty();
    }

    public boolean y(mre mreVar, mre mreVar2) {
        if (mreVar == null || mreVar2 == null) {
            return false;
        }
        String[] strArrV = v();
        if (strArrV == null) {
            Iterator it = mreVar.a.keySet().iterator();
            while (it.hasNext()) {
                if (A(mreVar, mreVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrV) {
            if (!A(mreVar, mreVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean z(View view) {
        int id = view.getId();
        ArrayList arrayList = this.Z;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList2 = this.X;
        int size = arrayList2.size();
        ArrayList arrayList3 = this.Y;
        return (size == 0 && arrayList3.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || arrayList3.contains(view);
    }
}
