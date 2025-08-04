package defpackage;

import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class xyb extends ViewGroup {
    public static final /* synthetic */ k77[] F0;
    public final kc9 A0;
    public final kc9 B0;
    public final int C0;
    public final vyb[] D0;
    public final xb4 E0;
    public u16 a;
    public syb b;
    public boolean c;
    public final yj o;
    public final ub9 w0;
    public s16 x0;
    public final TransitionSet y0;
    public final kc9 z0;

    static {
        hc9 hc9Var = new hc9(xyb.class, "isStackFromEnd", "isStackFromEnd()Z");
        m7c.a.getClass();
        F0 = new k77[]{hc9Var};
    }

    public xyb(Context context) {
        super(context);
        this.o = new yj(this);
        this.w0 = new ub9();
        this.x0 = new k6b(16);
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new lzb(new wyb(this, 2)));
        transitionSet.addTransition(new ChangeBounds());
        transitionSet.setOrdering(1);
        transitionSet.addListener((Transition.TransitionListener) new f6(2, this));
        this.y0 = transitionSet;
        this.z0 = new kc9();
        this.A0 = new kc9();
        this.B0 = new kc9();
        int i = mzb.a;
        this.C0 = i;
        vyb[] vybVarArr = new vyb[i];
        for (int i2 = 0; i2 < i; i2++) {
            vybVarArr[i2] = null;
        }
        this.D0 = vybVarArr;
        this.E0 = new xb4(15);
    }

    public final void a(kc9 kc9Var) {
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        View view = (View) objArr[(i << 3) + i3];
                        this.w0.a(view.getId());
                        this.y0.addTarget(view.getId());
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final int b(int i) {
        k77 k77Var = F0[0];
        if (!((Boolean) this.o.b).booleanValue()) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            vyb vybVar = (vyb) cs.Z(i, this.D0);
            if (vybVar == null) {
                break;
            }
            int measuredWidth = vybVar.getMeasuredWidth() + (i2 == 0 ? 0 : a24.X(4 * dh4.c().getDisplayMetrics().density)) + i2;
            if (measuredWidth > getMeasuredWidth()) {
                break;
            }
            i++;
            i2 = measuredWidth;
        }
        return getMeasuredWidth() - i2;
    }

    public final void c() {
        this.z0.b();
        this.A0.b();
        this.B0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[LOOP:0: B:14:0x0026->B:34:0x0094, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0 A[EDGE_INSN: B:60:0x00a0->B:35:0x00a0 BREAK  A[LOOP:0: B:14:0x0026->B:34:0x0094], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xyb.d():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r19 = this;
            r0 = r19
            android.transition.TransitionSet r1 = r0.y0
            ub9 r0 = r0.w0
            int[] r2 = r0.b
            long[] r3 = r0.a
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 255(0xff, double:1.26E-321)
            r7 = 7
            r8 = 0
            if (r4 < 0) goto L4a
            r9 = r8
        L14:
            r10 = r3[r9]
            long r12 = ~r10
            long r12 = r12 << r7
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L45
            int r12 = r9 - r4
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L2d:
            if (r14 >= r12) goto L43
            long r15 = r10 & r5
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L3f
            int r15 = r9 << 3
            int r15 = r15 + r14
            r15 = r2[r15]
            r1.removeTarget(r15)
        L3f:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L2d
        L43:
            if (r12 != r13) goto L4a
        L45:
            if (r9 == r4) goto L4a
            int r9 = r9 + 1
            goto L14
        L4a:
            r0.d = r8
            long[] r1 = r0.a
            long[] r2 = defpackage.llc.a
            if (r1 == r2) goto L68
            defpackage.cs.V(r1)
            long[] r1 = r0.a
            int r2 = r0.c
            int r3 = r2 >> 3
            r2 = r2 & r7
            int r2 = r2 << 3
            r7 = r1[r3]
            long r4 = r5 << r2
            long r9 = ~r4
            long r6 = r7 & r9
            long r4 = r4 | r6
            r1[r3] = r4
        L68:
            int r1 = r0.c
            int r1 = defpackage.llc.a(r1)
            int r2 = r0.d
            int r1 = r1 - r2
            r0.e = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xyb.e():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.yr8 r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xyb.f(yr8, boolean):void");
    }

    public final syb getChipObserver() {
        return this.b;
    }

    public final u16 getOnChipClickListener() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iB;
        int childCount = getChildCount();
        int measuredWidth = 0;
        int measuredHeight = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            vyb vybVar = (vyb) cs.Z(i5, this.D0);
            if (vybVar != null) {
                int iB2 = measuredWidth == 0 ? b(i5) : a24.X(4 * dh4.c().getDisplayMetrics().density);
                if (getMeasuredWidth() - measuredWidth >= vybVar.getMeasuredWidth() + iB2) {
                    iB = measuredWidth + iB2;
                    n1g.D(vybVar, iB, measuredHeight, 0, 12);
                } else {
                    iB = b(i5);
                    measuredHeight += vybVar.getMeasuredHeight() + a24.X(8 * dh4.c().getDisplayMetrics().density);
                    n1g.D(vybVar, iB, measuredHeight, 0, 12);
                }
                measuredWidth = iB + vybVar.getMeasuredWidth();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View childAt;
        vyb[] vybVarArr;
        int i3 = 0;
        while (true) {
            int i4 = this.C0;
            childAt = null;
            vybVarArr = this.D0;
            if (i3 >= i4) {
                break;
            }
            if (i3 < getChildCount()) {
                vybVarArr[i3] = getChildAt(i3);
            } else {
                vybVarArr[i3] = 0;
            }
            i3++;
        }
        Arrays.sort(vybVarArr, this.E0);
        int size = View.MeasureSpec.getMode(i) == 0 ? getContext().getResources().getDisplayMetrics().widthPixels : View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        int measuredWidth = 0;
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            vyb vybVar = (vyb) cs.Z(i6, vybVarArr);
            if (vybVar != null) {
                vybVar.measure(i, i2);
                int measuredWidth2 = vybVar.getMeasuredWidth() + measuredWidth + (measuredWidth == 0 ? 0 : a24.X(4 * dh4.c().getDisplayMetrics().density));
                if (measuredWidth2 > size) {
                    i5++;
                    measuredWidth = vybVar.getMeasuredWidth();
                } else {
                    measuredWidth = measuredWidth2;
                }
                iMax = Math.max(iMax, measuredWidth);
            }
        }
        if (measuredWidth == 0) {
            i5 = 0;
        }
        if ((getChildCount() > 0) && (childAt = getChildAt(0)) == null) {
            throw new IndexOutOfBoundsException();
        }
        setMeasuredDimension(iMax, (a24.X(8 * dh4.c().getDisplayMetrics().density) * i5) + ((i5 + 1) * (childAt != null ? childAt.getMeasuredHeight() : 0)));
    }

    public final void setChipObserver(syb sybVar) {
        this.b = sybVar;
    }

    public final void setIncoming(boolean z) {
        this.c = z;
    }

    public final void setOnChipClickListener(u16 u16Var) {
        this.a = u16Var;
    }

    public final void setStackFromEnd(boolean z) {
        this.o.o1(this, F0[0], Boolean.valueOf(z));
    }
}
