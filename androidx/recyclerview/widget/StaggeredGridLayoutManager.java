package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.eaf;
import defpackage.hd7;
import defpackage.iod;
import defpackage.kod;
import defpackage.lod;
import defpackage.m6c;
import defpackage.n6c;
import defpackage.o57;
import defpackage.r97;
import defpackage.ry2;
import defpackage.s5c;
import defpackage.t6c;
import defpackage.urd;
import defpackage.vp6;
import defpackage.w6c;
import defpackage.x6c;
import defpackage.xc9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends a implements w6c {
    public boolean D;
    public boolean E;
    public kod F;
    public final xc9 H;
    public final boolean I;
    public int[] J;
    public final vp6 K;
    public lod[] q;
    public final o57 r;
    public final o57 s;
    public final int t;
    public int u;
    public final r97 v;
    public boolean w;
    public BitSet y;
    public int p = -1;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;
    public final s5c B = new s5c(4, false);
    public final int C = 2;
    public final Rect G = new Rect();

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.w = false;
        xc9 xc9Var = new xc9();
        xc9Var.g = this;
        xc9Var.c();
        this.H = xc9Var;
        this.I = true;
        this.K = new vp6(28, this);
        m6c m6cVarN = a.N(context, attributeSet, i, i2);
        int i3 = m6cVarN.a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            o57 o57Var = this.r;
            this.r = this.s;
            this.s = o57Var;
            w0();
        }
        m1(m6cVarN.b);
        boolean z = m6cVarN.c;
        c(null);
        kod kodVar = this.F;
        if (kodVar != null && kodVar.w0 != z) {
            kodVar.w0 = z;
        }
        this.w = z;
        w0();
        r97 r97Var = new r97();
        r97Var.a = true;
        r97Var.f = 0;
        r97Var.g = 0;
        this.v = r97Var;
        this.r = o57.b(this, this.t);
        this.s = o57.b(this, 1 - this.t);
    }

    public static int p1(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.a
    public final void C0(Rect rect, int i, int i2) {
        int iH;
        int iH2;
        int iK = K() + J();
        int I = I() + L();
        if (this.t == 1) {
            int iHeight = rect.height() + I;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = eaf.a;
            iH2 = a.h(i2, iHeight, recyclerView.getMinimumHeight());
            iH = a.h(i, (this.u * this.p) + iK, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iK;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = eaf.a;
            iH = a.h(i, iWidth, recyclerView2.getMinimumWidth());
            iH2 = a.h(i2, (this.u * this.p) + I, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iH, iH2);
    }

    @Override // androidx.recyclerview.widget.a
    public final void I0(RecyclerView recyclerView, int i) {
        hd7 hd7Var = new hd7(recyclerView.getContext());
        hd7Var.a = i;
        J0(hd7Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean K0() {
        return this.F == null;
    }

    public final int L0(int i) {
        if (w() == 0) {
            return this.x ? 1 : -1;
        }
        return (i < V0()) != this.x ? -1 : 1;
    }

    public final boolean M0() {
        int iV0;
        if (w() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iV0 = W0();
                V0();
            } else {
                iV0 = V0();
                W0();
            }
            s5c s5cVar = this.B;
            if (iV0 == 0 && a1() != null) {
                s5cVar.b();
                this.f = true;
                w0();
                return true;
            }
        }
        return false;
    }

    public final int N0(x6c x6cVar) {
        if (w() == 0) {
            return 0;
        }
        o57 o57Var = this.r;
        boolean z = this.I;
        return urd.m(x6cVar, o57Var, S0(!z), R0(!z), this, this.I);
    }

    public final int O0(x6c x6cVar) {
        if (w() == 0) {
            return 0;
        }
        o57 o57Var = this.r;
        boolean z = this.I;
        return urd.n(x6cVar, o57Var, S0(!z), R0(!z), this, this.I, this.x);
    }

    public final int P0(x6c x6cVar) {
        if (w() == 0) {
            return 0;
        }
        o57 o57Var = this.r;
        boolean z = this.I;
        return urd.o(x6cVar, o57Var, S0(!z), R0(!z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean Q() {
        return this.C != 0;
    }

    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v56 */
    public final int Q0(t6c t6cVar, r97 r97Var, x6c x6cVar) {
        lod lodVar;
        ?? r1;
        int i;
        int iD;
        int iD2;
        int iM;
        int iD3;
        int i2;
        View view;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        int i8 = 1;
        this.y.set(0, this.p, true);
        r97 r97Var2 = this.v;
        int i9 = r97Var2.i ? r97Var.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : r97Var.e == 1 ? r97Var.g + r97Var.b : r97Var.f - r97Var.b;
        int i10 = r97Var.e;
        for (int i11 = 0; i11 < this.p; i11++) {
            if (!((ArrayList) this.q[i11].e).isEmpty()) {
                o1(this.q[i11], i10, i9);
            }
        }
        int iH = this.x ? this.r.h() : this.r.m();
        int i12 = 0;
        while (true) {
            int i13 = r97Var.c;
            if (((i13 < 0 || i13 >= x6cVar.b()) ? i7 : i8) == 0 || (!r97Var2.i && this.y.isEmpty())) {
                break;
            }
            View view2 = t6cVar.j(r97Var.c, Long.MAX_VALUE).a;
            r97Var.c += r97Var.d;
            iod iodVar = (iod) view2.getLayoutParams();
            int i14 = iodVar.a.i();
            s5c s5cVar = this.B;
            int[] iArr = (int[]) s5cVar.b;
            int i15 = (iArr == null || i14 >= iArr.length) ? -1 : iArr[i14];
            if (i15 == -1) {
                if (e1(r97Var.e)) {
                    i5 = this.p - i8;
                    i4 = -1;
                    i6 = -1;
                } else {
                    i4 = this.p;
                    i5 = i7;
                    i6 = i8;
                }
                lod lodVar2 = null;
                if (r97Var.e == i8) {
                    int iM2 = this.r.m();
                    int i16 = Integer.MAX_VALUE;
                    while (i5 != i4) {
                        lod lodVar3 = this.q[i5];
                        int iH2 = lodVar3.h(iM2);
                        if (iH2 < i16) {
                            lodVar2 = lodVar3;
                            i16 = iH2;
                        }
                        i5 += i6;
                    }
                } else {
                    int iH3 = this.r.h();
                    int i17 = Integer.MIN_VALUE;
                    while (i5 != i4) {
                        lod lodVar4 = this.q[i5];
                        int iJ = lodVar4.j(iH3);
                        if (iJ > i17) {
                            lodVar2 = lodVar4;
                            i17 = iJ;
                        }
                        i5 += i6;
                    }
                }
                lodVar = lodVar2;
                s5cVar.g(i14);
                ((int[]) s5cVar.b)[i14] = lodVar.d;
            } else {
                lodVar = this.q[i15];
            }
            lod lodVar5 = lodVar;
            iodVar.X = lodVar5;
            if (r97Var.e == 1) {
                r1 = 0;
                b(-1, view2, false);
            } else {
                r1 = 0;
                b(0, view2, false);
            }
            if (this.t == 1) {
                i = 1;
                c1(view2, a.x(r1, this.u, this.l, r1, ((ViewGroup.MarginLayoutParams) iodVar).width), a.x(true, this.o, this.m, I() + L(), ((ViewGroup.MarginLayoutParams) iodVar).height));
            } else {
                i = 1;
                c1(view2, a.x(true, this.n, this.l, K() + J(), ((ViewGroup.MarginLayoutParams) iodVar).width), a.x(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) iodVar).height));
            }
            if (r97Var.e == i) {
                int iH4 = lodVar5.h(iH);
                iD2 = iH4;
                iD = this.r.d(view2) + iH4;
            } else {
                int iJ2 = lodVar5.j(iH);
                iD = iJ2;
                iD2 = iJ2 - this.r.d(view2);
            }
            if (r97Var.e == 1) {
                lod lodVar6 = iodVar.X;
                lodVar6.getClass();
                iod iodVar2 = (iod) view2.getLayoutParams();
                iodVar2.X = lodVar6;
                ArrayList arrayList = (ArrayList) lodVar6.e;
                arrayList.add(view2);
                lodVar6.b = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    lodVar6.a = Integer.MIN_VALUE;
                }
                if (iodVar2.a.p() || iodVar2.a.s()) {
                    lodVar6.c = ((StaggeredGridLayoutManager) lodVar6.f).r.d(view2) + lodVar6.c;
                }
            } else {
                lod lodVar7 = iodVar.X;
                lodVar7.getClass();
                iod iodVar3 = (iod) view2.getLayoutParams();
                iodVar3.X = lodVar7;
                ArrayList arrayList2 = (ArrayList) lodVar7.e;
                arrayList2.add(0, view2);
                lodVar7.a = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    lodVar7.b = Integer.MIN_VALUE;
                }
                if (iodVar3.a.p() || iodVar3.a.s()) {
                    lodVar7.c = ((StaggeredGridLayoutManager) lodVar7.f).r.d(view2) + lodVar7.c;
                }
            }
            if (b1() && this.t == 1) {
                iD3 = this.s.h() - (((this.p - 1) - lodVar5.d) * this.u);
                iM = iD3 - this.s.d(view2);
            } else {
                iM = this.s.m() + (lodVar5.d * this.u);
                iD3 = this.s.d(view2) + iM;
            }
            int i18 = iD3;
            int i19 = iM;
            if (this.t == 1) {
                i2 = 1;
                view = view2;
                S(view2, i19, iD2, i18, iD);
            } else {
                i2 = 1;
                view = view2;
                S(view, iD2, i19, iD, i18);
            }
            o1(lodVar5, r97Var2.e, i9);
            g1(t6cVar, r97Var2);
            if (r97Var2.h && view.hasFocusable()) {
                i3 = 0;
                this.y.set(lodVar5.d, false);
            } else {
                i3 = 0;
            }
            i7 = i3;
            i12 = i2;
            i8 = i12;
        }
        int i20 = i7;
        if (i12 == 0) {
            g1(t6cVar, r97Var2);
        }
        int iM3 = r97Var2.e == -1 ? this.r.m() - Y0(this.r.m()) : X0(this.r.h()) - this.r.h();
        return iM3 > 0 ? Math.min(r97Var.b, iM3) : i20;
    }

    public final View R0(boolean z) {
        int iM = this.r.m();
        int iH = this.r.h();
        View view = null;
        for (int iW = w() - 1; iW >= 0; iW--) {
            View viewV = v(iW);
            int iF = this.r.f(viewV);
            int iC = this.r.c(viewV);
            if (iC > iM && iF < iH) {
                if (iC <= iH || !z) {
                    return viewV;
                }
                if (view == null) {
                    view = viewV;
                }
            }
        }
        return view;
    }

    public final View S0(boolean z) {
        int iM = this.r.m();
        int iH = this.r.h();
        int iW = w();
        View view = null;
        for (int i = 0; i < iW; i++) {
            View viewV = v(i);
            int iF = this.r.f(viewV);
            if (this.r.c(viewV) > iM && iF < iH) {
                if (iF >= iM || !z) {
                    return viewV;
                }
                if (view == null) {
                    view = viewV;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.a
    public final void T(int i) {
        super.T(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            lod lodVar = this.q[i2];
            int i3 = lodVar.a;
            if (i3 != Integer.MIN_VALUE) {
                lodVar.a = i3 + i;
            }
            int i4 = lodVar.b;
            if (i4 != Integer.MIN_VALUE) {
                lodVar.b = i4 + i;
            }
        }
    }

    public final void T0(t6c t6cVar, x6c x6cVar, boolean z) {
        int iH;
        int iX0 = X0(Integer.MIN_VALUE);
        if (iX0 != Integer.MIN_VALUE && (iH = this.r.h() - iX0) > 0) {
            int i = iH - (-k1(-iH, t6cVar, x6cVar));
            if (!z || i <= 0) {
                return;
            }
            this.r.r(i);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void U(int i) {
        super.U(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            lod lodVar = this.q[i2];
            int i3 = lodVar.a;
            if (i3 != Integer.MIN_VALUE) {
                lodVar.a = i3 + i;
            }
            int i4 = lodVar.b;
            if (i4 != Integer.MIN_VALUE) {
                lodVar.b = i4 + i;
            }
        }
    }

    public final void U0(t6c t6cVar, x6c x6cVar, boolean z) {
        int iM;
        int iY0 = Y0(Integer.MAX_VALUE);
        if (iY0 != Integer.MAX_VALUE && (iM = iY0 - this.r.m()) > 0) {
            int iK1 = iM - k1(iM, t6cVar, x6cVar);
            if (!z || iK1 <= 0) {
                return;
            }
            this.r.r(-iK1);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void V() {
        this.B.b();
        for (int i = 0; i < this.p; i++) {
            this.q[i].d();
        }
    }

    public final int V0() {
        if (w() == 0) {
            return 0;
        }
        return a.M(v(0));
    }

    public final int W0() {
        int iW = w();
        if (iW == 0) {
            return 0;
        }
        return a.M(v(iW - 1));
    }

    @Override // androidx.recyclerview.widget.a
    public final void X(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].d();
        }
        recyclerView.requestLayout();
    }

    public final int X0(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005f  */
    @Override // androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View Y(android.view.View r9, int r10, defpackage.t6c r11, defpackage.x6c r12) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Y(android.view.View, int, t6c, x6c):android.view.View");
    }

    public final int Y0(int i) {
        int iJ = this.q[0].j(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iJ2 = this.q[i2].j(i);
            if (iJ2 < iJ) {
                iJ = iJ2;
            }
        }
        return iJ;
    }

    @Override // androidx.recyclerview.widget.a
    public final void Z(AccessibilityEvent accessibilityEvent) {
        super.Z(accessibilityEvent);
        if (w() > 0) {
            View viewS0 = S0(false);
            View viewR0 = R0(false);
            if (viewS0 == null || viewR0 == null) {
                return;
            }
            int iM = a.M(viewS0);
            int iM2 = a.M(viewR0);
            if (iM < iM2) {
                accessibilityEvent.setFromIndex(iM);
                accessibilityEvent.setToIndex(iM2);
            } else {
                accessibilityEvent.setFromIndex(iM2);
                accessibilityEvent.setToIndex(iM);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Z0(int r8, int r9, int r10) {
        /*
            r7 = this;
            boolean r0 = r7.x
            if (r0 == 0) goto L9
            int r0 = r7.W0()
            goto Ld
        L9:
            int r0 = r7.V0()
        Ld:
            r1 = 8
            if (r10 != r1) goto L1b
            if (r8 >= r9) goto L17
            int r2 = r9 + 1
        L15:
            r3 = r8
            goto L1e
        L17:
            int r2 = r8 + 1
            r3 = r9
            goto L1e
        L1b:
            int r2 = r8 + r9
            goto L15
        L1e:
            s5c r4 = r7.B
            r4.h(r3)
            r5 = 1
            if (r10 == r5) goto L37
            r6 = 2
            if (r10 == r6) goto L33
            if (r10 == r1) goto L2c
            goto L3a
        L2c:
            r4.k(r8, r5)
            r4.i(r9, r5)
            goto L3a
        L33:
            r4.k(r8, r9)
            goto L3a
        L37:
            r4.i(r8, r9)
        L3a:
            if (r2 > r0) goto L3d
            return
        L3d:
            boolean r8 = r7.x
            if (r8 == 0) goto L46
            int r8 = r7.V0()
            goto L4a
        L46:
            int r8 = r7.W0()
        L4a:
            if (r3 > r8) goto L4f
            r7.w0()
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Z0(int, int, int):void");
    }

    @Override // defpackage.w6c
    public final PointF a(int i) {
        int iL0 = L0(i);
        PointF pointF = new PointF();
        if (iL0 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = iL0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iL0;
        }
        return pointF;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x002c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View a1() {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a1():android.view.View");
    }

    public final boolean b1() {
        return H() == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    public final void c1(View view, int i, int i2) {
        Rect rect = this.G;
        d(rect, view);
        iod iodVar = (iod) view.getLayoutParams();
        int iP1 = p1(i, ((ViewGroup.MarginLayoutParams) iodVar).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) iodVar).rightMargin + rect.right);
        int iP12 = p1(i2, ((ViewGroup.MarginLayoutParams) iodVar).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) iodVar).bottomMargin + rect.bottom);
        if (F0(view, iP1, iP12, iodVar)) {
            view.measure(iP1, iP12);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(int i, int i2) {
        Z0(i, i2, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0411  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d1(defpackage.t6c r17, defpackage.x6c r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.d1(t6c, x6c, boolean):void");
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean e() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final void e0() {
        this.B.b();
        w0();
    }

    public final boolean e1(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == b1();
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean f() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void f0(int i, int i2) {
        Z0(i, i2, 8);
    }

    public final void f1(int i, x6c x6cVar) {
        int iV0;
        int i2;
        if (i > 0) {
            iV0 = W0();
            i2 = 1;
        } else {
            iV0 = V0();
            i2 = -1;
        }
        r97 r97Var = this.v;
        r97Var.a = true;
        n1(iV0, x6cVar);
        l1(i2);
        r97Var.c = iV0 + r97Var.d;
        r97Var.b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean g(n6c n6cVar) {
        return n6cVar instanceof iod;
    }

    @Override // androidx.recyclerview.widget.a
    public final void g0(int i, int i2) {
        Z0(i, i2, 2);
    }

    public final void g1(t6c t6cVar, r97 r97Var) {
        if (!r97Var.a || r97Var.i) {
            return;
        }
        if (r97Var.b == 0) {
            if (r97Var.e == -1) {
                h1(r97Var.g, t6cVar);
                return;
            } else {
                i1(r97Var.f, t6cVar);
                return;
            }
        }
        int i = 1;
        if (r97Var.e == -1) {
            int i2 = r97Var.f;
            int iJ = this.q[0].j(i2);
            while (i < this.p) {
                int iJ2 = this.q[i].j(i2);
                if (iJ2 > iJ) {
                    iJ = iJ2;
                }
                i++;
            }
            int i3 = i2 - iJ;
            h1(i3 < 0 ? r97Var.g : r97Var.g - Math.min(i3, r97Var.b), t6cVar);
            return;
        }
        int i4 = r97Var.g;
        int iH = this.q[0].h(i4);
        while (i < this.p) {
            int iH2 = this.q[i].h(i4);
            if (iH2 < iH) {
                iH = iH2;
            }
            i++;
        }
        int i5 = iH - r97Var.g;
        i1(i5 < 0 ? r97Var.f : Math.min(i5, r97Var.b) + r97Var.f, t6cVar);
    }

    public final void h1(int i, t6c t6cVar) {
        for (int iW = w() - 1; iW >= 0; iW--) {
            View viewV = v(iW);
            if (this.r.f(viewV) < i || this.r.q(viewV) < i) {
                return;
            }
            iod iodVar = (iod) viewV.getLayoutParams();
            iodVar.getClass();
            if (((ArrayList) iodVar.X.e).size() == 1) {
                return;
            }
            lod lodVar = iodVar.X;
            ArrayList arrayList = (ArrayList) lodVar.e;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            iod iodVar2 = (iod) view.getLayoutParams();
            iodVar2.X = null;
            if (iodVar2.a.p() || iodVar2.a.s()) {
                lodVar.c -= ((StaggeredGridLayoutManager) lodVar.f).r.d(view);
            }
            if (size == 1) {
                lodVar.a = Integer.MIN_VALUE;
            }
            lodVar.b = Integer.MIN_VALUE;
            t0(viewV, t6cVar);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void i(int i, int i2, x6c x6cVar, ry2 ry2Var) {
        r97 r97Var;
        int iH;
        int iJ;
        if (this.t != 0) {
            i = i2;
        }
        if (w() == 0 || i == 0) {
            return;
        }
        f1(i, x6cVar);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.p) {
            this.J = new int[this.p];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.p;
            r97Var = this.v;
            if (i3 >= i5) {
                break;
            }
            if (r97Var.d == -1) {
                iH = r97Var.f;
                iJ = this.q[i3].j(iH);
            } else {
                iH = this.q[i3].h(r97Var.g);
                iJ = r97Var.g;
            }
            int i6 = iH - iJ;
            if (i6 >= 0) {
                this.J[i4] = i6;
                i4++;
            }
            i3++;
        }
        Arrays.sort(this.J, 0, i4);
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = r97Var.c;
            if (i8 < 0 || i8 >= x6cVar.b()) {
                return;
            }
            ry2Var.b(r97Var.c, this.J[i7]);
            r97Var.c += r97Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void i0(RecyclerView recyclerView, int i, int i2) {
        Z0(i, i2, 4);
    }

    public final void i1(int i, t6c t6cVar) {
        while (w() > 0) {
            View viewV = v(0);
            if (this.r.c(viewV) > i || this.r.p(viewV) > i) {
                return;
            }
            iod iodVar = (iod) viewV.getLayoutParams();
            iodVar.getClass();
            if (((ArrayList) iodVar.X.e).size() == 1) {
                return;
            }
            lod lodVar = iodVar.X;
            ArrayList arrayList = (ArrayList) lodVar.e;
            View view = (View) arrayList.remove(0);
            iod iodVar2 = (iod) view.getLayoutParams();
            iodVar2.X = null;
            if (arrayList.size() == 0) {
                lodVar.b = Integer.MIN_VALUE;
            }
            if (iodVar2.a.p() || iodVar2.a.s()) {
                lodVar.c -= ((StaggeredGridLayoutManager) lodVar.f).r.d(view);
            }
            lodVar.a = Integer.MIN_VALUE;
            t0(viewV, t6cVar);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(t6c t6cVar, x6c x6cVar) {
        d1(t6cVar, x6cVar, true);
    }

    public final void j1() {
        if (this.t == 1 || !b1()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int k(x6c x6cVar) {
        return N0(x6cVar);
    }

    @Override // androidx.recyclerview.widget.a
    public final void k0(x6c x6cVar) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.c();
    }

    public final int k1(int i, t6c t6cVar, x6c x6cVar) {
        if (w() == 0 || i == 0) {
            return 0;
        }
        f1(i, x6cVar);
        r97 r97Var = this.v;
        int iQ0 = Q0(t6cVar, r97Var, x6cVar);
        if (r97Var.b >= iQ0) {
            i = i < 0 ? -iQ0 : iQ0;
        }
        this.r.r(-i);
        this.D = this.x;
        r97Var.b = 0;
        g1(t6cVar, r97Var);
        return i;
    }

    @Override // androidx.recyclerview.widget.a
    public final int l(x6c x6cVar) {
        return O0(x6cVar);
    }

    @Override // androidx.recyclerview.widget.a
    public final void l0(Parcelable parcelable) {
        if (parcelable instanceof kod) {
            kod kodVar = (kod) parcelable;
            this.F = kodVar;
            if (this.z != -1) {
                kodVar.o = null;
                kodVar.c = 0;
                kodVar.a = -1;
                kodVar.b = -1;
                kodVar.o = null;
                kodVar.c = 0;
                kodVar.X = 0;
                kodVar.Y = null;
                kodVar.Z = null;
            }
            w0();
        }
    }

    public final void l1(int i) {
        r97 r97Var = this.v;
        r97Var.e = i;
        r97Var.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final int m(x6c x6cVar) {
        return P0(x6cVar);
    }

    @Override // androidx.recyclerview.widget.a
    public final Parcelable m0() {
        int iJ;
        int iM;
        int[] iArr;
        kod kodVar = this.F;
        if (kodVar != null) {
            kod kodVar2 = new kod();
            kodVar2.c = kodVar.c;
            kodVar2.a = kodVar.a;
            kodVar2.b = kodVar.b;
            kodVar2.o = kodVar.o;
            kodVar2.X = kodVar.X;
            kodVar2.Y = kodVar.Y;
            kodVar2.w0 = kodVar.w0;
            kodVar2.x0 = kodVar.x0;
            kodVar2.y0 = kodVar.y0;
            kodVar2.Z = kodVar.Z;
            return kodVar2;
        }
        kod kodVar3 = new kod();
        kodVar3.w0 = this.w;
        kodVar3.x0 = this.D;
        kodVar3.y0 = this.E;
        s5c s5cVar = this.B;
        if (s5cVar == null || (iArr = (int[]) s5cVar.b) == null) {
            kodVar3.X = 0;
        } else {
            kodVar3.Y = iArr;
            kodVar3.X = iArr.length;
            kodVar3.Z = (List) s5cVar.c;
        }
        if (w() > 0) {
            kodVar3.a = this.D ? W0() : V0();
            View viewR0 = this.x ? R0(true) : S0(true);
            kodVar3.b = viewR0 != null ? a.M(viewR0) : -1;
            int i = this.p;
            kodVar3.c = i;
            kodVar3.o = new int[i];
            for (int i2 = 0; i2 < this.p; i2++) {
                if (this.D) {
                    iJ = this.q[i2].h(Integer.MIN_VALUE);
                    if (iJ != Integer.MIN_VALUE) {
                        iM = this.r.h();
                        iJ -= iM;
                    }
                } else {
                    iJ = this.q[i2].j(Integer.MIN_VALUE);
                    if (iJ != Integer.MIN_VALUE) {
                        iM = this.r.m();
                        iJ -= iM;
                    }
                }
                kodVar3.o[i2] = iJ;
            }
        } else {
            kodVar3.a = -1;
            kodVar3.b = -1;
            kodVar3.c = 0;
        }
        return kodVar3;
    }

    public final void m1(int i) {
        c(null);
        if (i != this.p) {
            this.B.b();
            w0();
            this.p = i;
            this.y = new BitSet(this.p);
            this.q = new lod[this.p];
            for (int i2 = 0; i2 < this.p; i2++) {
                this.q[i2] = new lod(this, i2);
            }
            w0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int n(x6c x6cVar) {
        return N0(x6cVar);
    }

    @Override // androidx.recyclerview.widget.a
    public final void n0(int i) {
        if (i == 0) {
            M0();
        }
    }

    public final void n1(int i, x6c x6cVar) {
        int iN;
        int iN2;
        int i2;
        r97 r97Var = this.v;
        boolean z = false;
        r97Var.b = 0;
        r97Var.c = i;
        hd7 hd7Var = this.e;
        if (!(hd7Var != null && hd7Var.e) || (i2 = x6cVar.a) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iN = this.r.n();
                iN2 = 0;
            } else {
                iN2 = this.r.n();
                iN = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.z0) {
            r97Var.g = this.r.g() + iN;
            r97Var.f = -iN2;
        } else {
            r97Var.f = this.r.m() - iN2;
            r97Var.g = this.r.h() + iN;
        }
        r97Var.h = false;
        r97Var.a = true;
        if (this.r.j() == 0 && this.r.g() == 0) {
            z = true;
        }
        r97Var.i = z;
    }

    @Override // androidx.recyclerview.widget.a
    public final int o(x6c x6cVar) {
        return O0(x6cVar);
    }

    public final void o1(lod lodVar, int i, int i2) {
        int i3 = lodVar.c;
        int i4 = lodVar.d;
        if (i != -1) {
            int i5 = lodVar.b;
            if (i5 == Integer.MIN_VALUE) {
                lodVar.c();
                i5 = lodVar.b;
            }
            if (i5 - i3 >= i2) {
                this.y.set(i4, false);
                return;
            }
            return;
        }
        int i6 = lodVar.a;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) lodVar.e).get(0);
            iod iodVar = (iod) view.getLayoutParams();
            lodVar.a = ((StaggeredGridLayoutManager) lodVar.f).r.f(view);
            iodVar.getClass();
            i6 = lodVar.a;
        }
        if (i6 + i3 <= i2) {
            this.y.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int p(x6c x6cVar) {
        return P0(x6cVar);
    }

    @Override // androidx.recyclerview.widget.a
    public final n6c s() {
        return this.t == 0 ? new iod(-2, -1) : new iod(-1, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public final n6c t(Context context, AttributeSet attributeSet) {
        return new iod(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.a
    public final n6c u(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new iod((ViewGroup.MarginLayoutParams) layoutParams) : new iod(layoutParams);
    }

    @Override // androidx.recyclerview.widget.a
    public final int x0(int i, t6c t6cVar, x6c x6cVar) {
        return k1(i, t6cVar, x6cVar);
    }

    @Override // androidx.recyclerview.widget.a
    public final void y0(int i) {
        kod kodVar = this.F;
        if (kodVar != null && kodVar.a != i) {
            kodVar.o = null;
            kodVar.c = 0;
            kodVar.a = -1;
            kodVar.b = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        w0();
    }

    @Override // androidx.recyclerview.widget.a
    public final int z0(int i, t6c t6cVar, x6c x6cVar) {
        return k1(i, t6cVar, x6cVar);
    }
}
