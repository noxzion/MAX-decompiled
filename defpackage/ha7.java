package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* loaded from: classes.dex */
public final class ha7 extends a24 {
    public final /* synthetic */ int i;
    public final SideSheetBehavior j;

    public /* synthetic */ ha7(SideSheetBehavior sideSheetBehavior, int i) {
        this.i = i;
        this.j = sideSheetBehavior;
    }

    @Override // defpackage.a24
    public final int C(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.i) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.a24
    public final int E() {
        switch (this.i) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.j;
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.j;
                return Math.max(0, (sideSheetBehavior2.m - sideSheetBehavior2.l) - sideSheetBehavior2.o);
        }
    }

    @Override // defpackage.a24
    public final int G() {
        switch (this.i) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.j;
                return (-sideSheetBehavior.l) - sideSheetBehavior.o;
            default:
                return this.j.m;
        }
    }

    @Override // defpackage.a24
    public final int H() {
        switch (this.i) {
            case 0:
                return this.j.o;
            default:
                return this.j.m;
        }
    }

    @Override // defpackage.a24
    public final int I() {
        switch (this.i) {
            case 0:
                return -this.j.l;
            default:
                return E();
        }
    }

    @Override // defpackage.a24
    public final int J(View view) {
        switch (this.i) {
            case 0:
                return view.getRight() + this.j.o;
            default:
                return view.getLeft() - this.j.o;
        }
    }

    @Override // defpackage.a24
    public final int N(CoordinatorLayout coordinatorLayout) {
        switch (this.i) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // defpackage.a24
    public final int O() {
        switch (this.i) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // defpackage.a24
    public final boolean S(float f) {
        switch (this.i) {
            case 0:
                if (f > 0.0f) {
                }
                break;
            default:
                if (f < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.a24
    public final boolean T(View view) {
        switch (this.i) {
            case 0:
                if (view.getRight() < (E() - G()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (E() + this.j.m) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.a24
    public final boolean U(float f, float f2) {
        switch (this.i) {
            case 0:
                if (Math.abs(f) > Math.abs(f2)) {
                    float fAbs = Math.abs(f);
                    this.j.getClass();
                    if (fAbs > 500) {
                    }
                }
                break;
            default:
                if (Math.abs(f) > Math.abs(f2)) {
                    float fAbs2 = Math.abs(f);
                    this.j.getClass();
                    if (fAbs2 > 500) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // defpackage.a24
    public final boolean b0(View view, float f) {
        switch (this.i) {
            case 0:
                if (Math.abs((f * this.j.k) + view.getLeft()) > 0.5f) {
                }
                break;
            default:
                if (Math.abs((f * this.j.k) + view.getRight()) > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.a24
    public final int f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.i) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.a24
    public final float g(int i) {
        switch (this.i) {
            case 0:
                float fG = G();
                return (i - fG) / (E() - fG);
            default:
                float f = this.j.m;
                return (f - i) / (f - E());
        }
    }

    @Override // defpackage.a24
    public final void g0(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.i) {
            case 0:
                marginLayoutParams.leftMargin = i;
                break;
            default:
                marginLayoutParams.rightMargin = i;
                break;
        }
    }

    @Override // defpackage.a24
    public final void h0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        switch (this.i) {
            case 0:
                if (i <= this.j.m) {
                    marginLayoutParams.leftMargin = i2;
                    break;
                }
                break;
            default:
                int i3 = this.j.m;
                if (i <= i3) {
                    marginLayoutParams.rightMargin = i3 - i;
                    break;
                }
                break;
        }
    }
}
