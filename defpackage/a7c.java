package defpackage;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class a7c implements Runnable {
    public boolean X;
    public boolean Y;
    public final /* synthetic */ RecyclerView Z;
    public int a;
    public int b;
    public OverScroller c;
    public Interpolator o;

    public a7c(RecyclerView recyclerView) {
        this.Z = recyclerView;
        l27 l27Var = RecyclerView.X1;
        this.o = l27Var;
        this.X = false;
        this.Y = false;
        this.c = new OverScroller(recyclerView.getContext(), l27Var);
    }

    public final void a(int i, int i2) {
        RecyclerView recyclerView = this.Z;
        recyclerView.setScrollState(2);
        this.b = 0;
        this.a = 0;
        Interpolator interpolator = this.o;
        l27 l27Var = RecyclerView.X1;
        if (interpolator != l27Var) {
            this.o = l27Var;
            this.c = new OverScroller(recyclerView.getContext(), l27Var);
        }
        this.c.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.X) {
            this.Y = true;
            return;
        }
        RecyclerView recyclerView = this.Z;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = eaf.a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i, int i2, int i3, Interpolator interpolator) {
        RecyclerView recyclerView = this.Z;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.X1;
        }
        if (this.o != interpolator) {
            this.o = interpolator;
            this.c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.b = 0;
        this.a = 0;
        recyclerView.setScrollState(2);
        this.c.startScroll(0, 0, i, i2, i4);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.Z;
        if (recyclerView.F0 == null) {
            recyclerView.removeCallbacks(this);
            this.c.abortAnimation();
            return;
        }
        this.Y = false;
        this.X = true;
        recyclerView.s();
        OverScroller overScroller = this.c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i5 = currX - this.a;
            int i6 = currY - this.b;
            this.a = currX;
            this.b = currY;
            int iR = RecyclerView.r(i5, recyclerView.a1, recyclerView.c1, recyclerView.getWidth());
            int iR2 = RecyclerView.r(i6, recyclerView.b1, recyclerView.d1, recyclerView.getHeight());
            int[] iArr = recyclerView.I1;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean zY = recyclerView.y(iR, iR2, 1, iArr, null);
            int[] iArr2 = recyclerView.I1;
            if (zY) {
                iR -= iArr2[0];
                iR2 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.q(iR, iR2);
            }
            if (recyclerView.E0 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.w0(iR, iR2, iArr2);
                int i7 = iArr2[0];
                int i8 = iArr2[1];
                int i9 = iR - i7;
                int i10 = iR2 - i8;
                hd7 hd7Var = recyclerView.F0.e;
                if (hd7Var != null && !hd7Var.d && hd7Var.e) {
                    int iB = recyclerView.w1.b();
                    if (iB == 0) {
                        hd7Var.k();
                    } else if (hd7Var.a >= iB) {
                        hd7Var.a = iB - 1;
                        hd7Var.i(i7, i8);
                    } else {
                        hd7Var.i(i7, i8);
                    }
                }
                i4 = i7;
                i = i9;
                i2 = i10;
                i3 = i8;
            } else {
                i = iR;
                i2 = iR2;
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.H0.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.I1;
            iArr3[0] = 0;
            iArr3[1] = 0;
            int i11 = i3;
            recyclerView.z(i4, i3, i, i2, null, 1, iArr3);
            int i12 = i - iArr2[0];
            int i13 = i2 - iArr2[1];
            if (i4 != 0 || i11 != 0) {
                recyclerView.A(i4, i11);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i12 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i13 != 0));
            hd7 hd7Var2 = recyclerView.F0.e;
            if ((hd7Var2 == null || !hd7Var2.d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i14 = i12 < 0 ? -currVelocity : i12 > 0 ? currVelocity : 0;
                    if (i13 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i13 <= 0) {
                        currVelocity = 0;
                    }
                    if (i14 < 0) {
                        recyclerView.C();
                        if (recyclerView.a1.isFinished()) {
                            recyclerView.a1.onAbsorb(-i14);
                        }
                    } else if (i14 > 0) {
                        recyclerView.D();
                        if (recyclerView.c1.isFinished()) {
                            recyclerView.c1.onAbsorb(i14);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.E();
                        if (recyclerView.b1.isFinished()) {
                            recyclerView.b1.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.B();
                        if (recyclerView.d1.isFinished()) {
                            recyclerView.d1.onAbsorb(currVelocity);
                        }
                    }
                    if (i14 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = eaf.a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.V1) {
                    ry2 ry2Var = recyclerView.v1;
                    int[] iArr4 = ry2Var.c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    ry2Var.d = 0;
                }
            } else {
                b();
                p66 p66Var = recyclerView.u1;
                if (p66Var != null) {
                    p66Var.a(recyclerView, i4, i11);
                }
            }
        }
        hd7 hd7Var3 = recyclerView.F0.e;
        if (hd7Var3 != null && hd7Var3.d) {
            hd7Var3.i(0, 0);
        }
        this.X = false;
        if (!this.Y) {
            recyclerView.setScrollState(0);
            recyclerView.a(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = eaf.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
