package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class ghb {
    public static final float[] i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Object g;
    public Object h;

    public ghb(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.g = constraintLayout2;
    }

    public static boolean a(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i4 == size;
        }
        return false;
    }

    public static boolean b(fhb fhbVar) {
        wx[] wxVarArr = fhbVar.a.a;
        if (wxVarArr.length != 1 || wxVarArr[0].a != 0) {
            return false;
        }
        wx[] wxVarArr2 = fhbVar.b.a;
        return wxVarArr2.length == 1 && wxVarArr2[0].a == 0;
    }

    public void c(ff3 ff3Var, sj0 sj0Var) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int i2;
        int iMin;
        boolean z;
        int baseline;
        int i3;
        if (ff3Var == null) {
            return;
        }
        if (ff3Var.g0 == 8) {
            sj0Var.g = 0;
            sj0Var.h = 0;
            sj0Var.i = 0;
            return;
        }
        if (ff3Var.T == null) {
            return;
        }
        int i4 = sj0Var.b;
        int i5 = sj0Var.d;
        int i6 = sj0Var.e;
        int i7 = sj0Var.f;
        int i8 = this.a + this.b;
        int i9 = this.c;
        View view = (View) ff3Var.f0;
        int iT = hr1.t(i4);
        me3 me3Var = ff3Var.K;
        me3 me3Var2 = ff3Var.I;
        if (iT == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        } else if (iT == 1) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.e, i9, -2);
        } else if (iT == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.e, i9, -2);
            boolean z2 = ff3Var.r == 1;
            int i10 = sj0Var.j;
            if (i10 == 1 || i10 == 2) {
                boolean z3 = view.getMeasuredHeight() == ff3Var.k();
                if (sj0Var.j == 2 || !z2 || ((z2 && z3) || ff3Var.A())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ff3Var.q(), 1073741824);
                }
            }
        } else if (iT != 3) {
            iMakeMeasureSpec = 0;
        } else {
            int i11 = this.e;
            int i12 = me3Var2 != null ? me3Var2.g : 0;
            if (me3Var != null) {
                i12 += me3Var.g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i11, i9 + i12, -1);
        }
        int iT2 = hr1.t(i5);
        if (iT2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        } else if (iT2 == 1) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f, i8, -2);
        } else if (iT2 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f, i8, -2);
            boolean z4 = ff3Var.s == 1;
            int i13 = sj0Var.j;
            if (i13 == 1 || i13 == 2) {
                boolean z5 = view.getMeasuredWidth() == ff3Var.q();
                if (sj0Var.j == 2 || !z4 || ((z4 && z5) || ff3Var.B())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ff3Var.k(), 1073741824);
                }
            }
        } else if (iT2 != 3) {
            iMakeMeasureSpec2 = 0;
        } else {
            int i14 = this.f;
            int i15 = me3Var2 != null ? ff3Var.J.g : 0;
            if (me3Var != null) {
                i15 += ff3Var.L.g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i14, i8 + i15, -1);
        }
        gf3 gf3Var = (gf3) ff3Var.T;
        ConstraintLayout constraintLayout = (ConstraintLayout) this.h;
        if (gf3Var != null && udd.v(constraintLayout.A0, 256) && view.getMeasuredWidth() == ff3Var.q() && view.getMeasuredWidth() < gf3Var.q() && view.getMeasuredHeight() == ff3Var.k() && view.getMeasuredHeight() < gf3Var.k() && view.getBaseline() == ff3Var.a0 && !ff3Var.z() && a(ff3Var.G, iMakeMeasureSpec, ff3Var.q()) && a(ff3Var.H, iMakeMeasureSpec2, ff3Var.k())) {
            sj0Var.g = ff3Var.q();
            sj0Var.h = ff3Var.k();
            sj0Var.i = ff3Var.a0;
            return;
        }
        boolean z6 = i4 == 3;
        boolean z7 = i5 == 3;
        boolean z8 = i5 == 4 || i5 == 1;
        boolean z9 = i4 == 4 || i4 == 1;
        boolean z10 = z6 && ff3Var.W > 0.0f;
        boolean z11 = z7 && ff3Var.W > 0.0f;
        if (view == null) {
            return;
        }
        re3 re3Var = (re3) view.getLayoutParams();
        int i16 = sj0Var.j;
        if (i16 != 1 && i16 != 2 && z6 && ff3Var.r == 0 && z7 && ff3Var.s == 0) {
            i3 = -1;
            baseline = 0;
            z = false;
            iMin = 0;
            iMax = 0;
        } else {
            if ((view instanceof bdf) && (ff3Var instanceof qj5)) {
                ((bdf) view).l((qj5) ff3Var, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            ff3Var.G = iMakeMeasureSpec;
            ff3Var.H = iMakeMeasureSpec2;
            ff3Var.g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i17 = ff3Var.u;
            iMax = i17 > 0 ? Math.max(i17, measuredWidth) : measuredWidth;
            int i18 = ff3Var.v;
            if (i18 > 0) {
                iMax = Math.min(i18, iMax);
            }
            int i19 = ff3Var.x;
            if (i19 > 0) {
                iMin = Math.max(i19, measuredHeight);
                i2 = iMakeMeasureSpec;
            } else {
                i2 = iMakeMeasureSpec;
                iMin = measuredHeight;
            }
            int i20 = ff3Var.y;
            if (i20 > 0) {
                iMin = Math.min(i20, iMin);
            }
            if (!udd.v(constraintLayout.A0, 1)) {
                if (z10 && z8) {
                    iMax = (int) ((iMin * ff3Var.W) + 0.5f);
                } else if (z11 && z9) {
                    iMin = (int) ((iMax / ff3Var.W) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMin) {
                baseline = baseline2;
                i3 = -1;
                z = false;
            } else {
                int iMakeMeasureSpec3 = measuredWidth != iMax ? View.MeasureSpec.makeMeasureSpec(iMax, 1073741824) : i2;
                if (measuredHeight != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                ff3Var.G = iMakeMeasureSpec3;
                ff3Var.H = iMakeMeasureSpec2;
                z = false;
                ff3Var.g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredWidth2;
                iMin = measuredHeight2;
                i3 = -1;
            }
        }
        boolean z12 = baseline != i3 ? true : z;
        if (iMax != sj0Var.e || iMin != sj0Var.f) {
            z = true;
        }
        sj0Var.k = z;
        boolean z13 = re3Var.c0 ? true : z12;
        if (z13 && baseline != -1 && ff3Var.a0 != baseline) {
            sj0Var.k = true;
        }
        sj0Var.g = iMax;
        sj0Var.h = iMin;
        sj0Var.c = z13;
        sj0Var.i = baseline;
    }
}
