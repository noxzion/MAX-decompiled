package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes.dex */
public final class nx3 implements h9e {
    public final ViewPager2 a;
    public final boolean b;
    public final boolean c;

    public nx3(ViewPager2 viewPager2, boolean z, boolean z2) {
        this.a = viewPager2;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.g9e
    public final void a(j9e j9eVar) {
        int[] iArrB;
        int i;
        boolean z = this.b;
        ViewPager2 viewPager2 = this.a;
        if (!z) {
            viewPager2.e(j9eVar.d, this.c);
            return;
        }
        int i2 = j9eVar.d;
        int currentItem = viewPager2.getCurrentItem() - i2;
        if (Math.abs(currentItem) > 1) {
            int iAbs = (Math.abs(currentItem) - 1) * Integer.signum(currentItem) * viewPager2.getWidth();
            c85 c85Var = viewPager2.F0;
            dpc dpcVar = c85Var.b;
            if (!(dpcVar.f == 1)) {
                c85Var.g = 0;
                c85Var.f = 0;
                c85Var.h = SystemClock.uptimeMillis();
                VelocityTracker velocityTracker = c85Var.d;
                if (velocityTracker == null) {
                    c85Var.d = VelocityTracker.obtain();
                    c85Var.e = ViewConfiguration.get(c85Var.a.getContext()).getScaledMaximumFlingVelocity();
                } else {
                    velocityTracker.clear();
                }
                dpcVar.e = 4;
                dpcVar.f(true);
                if (dpcVar.f != 0) {
                    c85Var.c.E0();
                }
                long j = c85Var.h;
                MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 0, 0.0f, 0.0f, 0);
                c85Var.d.addMovement(motionEventObtain);
                motionEventObtain.recycle();
            }
            float f = iAbs;
            c85 c85Var2 = viewPager2.F0;
            if (c85Var2.b.m) {
                float f2 = c85Var2.f - f;
                c85Var2.f = f2;
                int iRound = Math.round(f2 - c85Var2.g);
                c85Var2.g += iRound;
                long jUptimeMillis = SystemClock.uptimeMillis();
                boolean z2 = c85Var2.a.getOrientation() == 0;
                int i3 = z2 ? iRound : 0;
                if (z2) {
                    iRound = 0;
                }
                float f3 = z2 ? c85Var2.f : 0.0f;
                float f4 = z2 ? 0.0f : c85Var2.f;
                c85Var2.c.scrollBy(i3, iRound);
                MotionEvent motionEventObtain2 = MotionEvent.obtain(c85Var2.h, jUptimeMillis, 2, f3, f4, 0);
                c85Var2.d.addMovement(motionEventObtain2);
                motionEventObtain2.recycle();
            }
            c85 c85Var3 = viewPager2.F0;
            dpc dpcVar2 = c85Var3.b;
            boolean z3 = dpcVar2.m;
            if (z3) {
                if (!(dpcVar2.f == 1) || z3) {
                    dpcVar2.m = false;
                    dpcVar2.g();
                    cpc cpcVar = dpcVar2.g;
                    if (cpcVar.c == 0) {
                        int i4 = cpcVar.b;
                        if (i4 != dpcVar2.h) {
                            dpcVar2.c(i4);
                        }
                        dpcVar2.d(0);
                        dpcVar2.e();
                    } else {
                        dpcVar2.d(2);
                    }
                }
                VelocityTracker velocityTracker2 = c85Var3.d;
                velocityTracker2.computeCurrentVelocity(1000, c85Var3.e);
                if (!c85Var3.c.O((int) velocityTracker2.getXVelocity(), (int) velocityTracker2.getYVelocity())) {
                    ViewPager2 viewPager22 = c85Var3.a;
                    View viewI = viewPager22.C0.i(viewPager22.y0);
                    if (viewI != null && ((i = (iArrB = viewPager22.C0.b(viewPager22.y0, viewI))[0]) != 0 || iArrB[1] != 0)) {
                        viewPager22.B0.A0(i, iArrB[1], false);
                    }
                }
            }
        }
        viewPager2.e(i2, true);
    }
}
