package defpackage;

import com.google.android.flexbox.FlexboxLayoutManager;

/* loaded from: classes.dex */
public final class dj5 {
    public int a;
    public int b;
    public int c;
    public int d = 0;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ FlexboxLayoutManager h;

    public dj5(FlexboxLayoutManager flexboxLayoutManager) {
        this.h = flexboxLayoutManager;
    }

    public static void a(dj5 dj5Var) {
        FlexboxLayoutManager flexboxLayoutManager = dj5Var.h;
        if (flexboxLayoutManager.d1() || !flexboxLayoutManager.t) {
            dj5Var.c = dj5Var.e ? flexboxLayoutManager.B.h() : flexboxLayoutManager.B.m();
        } else {
            dj5Var.c = dj5Var.e ? flexboxLayoutManager.B.h() : flexboxLayoutManager.n - flexboxLayoutManager.B.m();
        }
    }

    public static void b(dj5 dj5Var) {
        dj5Var.a = -1;
        dj5Var.b = -1;
        dj5Var.c = Integer.MIN_VALUE;
        dj5Var.f = false;
        dj5Var.g = false;
        FlexboxLayoutManager flexboxLayoutManager = dj5Var.h;
        if (flexboxLayoutManager.d1()) {
            int i = flexboxLayoutManager.q;
            if (i == 0) {
                dj5Var.e = flexboxLayoutManager.p == 1;
                return;
            } else {
                dj5Var.e = i == 2;
                return;
            }
        }
        int i2 = flexboxLayoutManager.q;
        if (i2 == 0) {
            dj5Var.e = flexboxLayoutManager.p == 3;
        } else {
            dj5Var.e = i2 == 2;
        }
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.a + ", mFlexLinePosition=" + this.b + ", mCoordinate=" + this.c + ", mPerpendicularCoordinate=" + this.d + ", mLayoutFromEnd=" + this.e + ", mValid=" + this.f + ", mAssignedFromSavedState=" + this.g + '}';
    }
}
