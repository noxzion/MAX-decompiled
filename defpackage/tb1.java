package defpackage;

import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes.dex */
public final class tb1 extends qbf {
    public final ViewPager2 a;
    public final ViewStub b;
    public final g11 c;
    public final bc1 d;
    public final u16 e;
    public final s16 f;
    public boolean g = true;
    public int h;
    public boolean i;

    public tb1(ViewPager2 viewPager2, ViewStub viewStub, g11 g11Var, bc1 bc1Var, ig1 ig1Var, hg1 hg1Var) {
        this.a = viewPager2;
        this.b = viewStub;
        this.c = g11Var;
        this.d = bc1Var;
        this.e = ig1Var;
        this.f = hg1Var;
    }

    @Override // defpackage.qbf
    public final void a(int i) {
        this.g = i == 0;
    }

    @Override // defpackage.qbf
    public final void b(int i, float f, int i2) {
        if (f == 0.0f) {
            this.h = i;
        }
        int iJ = this.d.j() - 1;
        int i3 = this.h;
        ViewStub viewStub = this.b;
        g11 g11Var = this.c;
        if (iJ != i3) {
            if (ek8.K(viewStub)) {
                g11Var.setVisibility(8);
            }
            this.i = false;
            return;
        }
        if (!ek8.K(viewStub)) {
            ek8.I(viewStub, g11Var, null);
        }
        boolean z = this.h > i;
        float f2 = z ? 1.0f - f : f;
        double d = f2;
        if (0.1d > d || d > 0.6d) {
            if (0.6d <= d && d <= 0.99d && !this.i) {
                this.i = true;
                int i4 = Build.VERSION.SDK_INT;
                ViewPager2 viewPager2 = this.a;
                if (i4 >= 30) {
                    lp.K(viewPager2, ie6.GESTURE_START);
                }
                int i5 = this.h;
                viewPager2.e(z ? i5 - 1 : i5 + 1, true);
            } else if (ek8.K(viewStub)) {
                g11Var.setVisibility(8);
            }
        } else if (g11Var.getVisibility() != 0) {
            mt0.k(this.c, true, 0L, null, 6);
        }
        g11Var.setTranslationY((((Number) this.f.invoke()).floatValue() - i2) + (dh4.c().getDisplayMetrics().density * (-50.0f)));
        float f3 = ((g11Var.x0 - r0) * f2) + g11Var.c;
        float f4 = ((g11Var.o - r3) * f2) + g11Var.a;
        float f5 = ((g11Var.w0 - r4) * f2) + g11Var.b;
        int iX = a24.X(f3);
        h11 h11Var = g11Var.z0;
        h11Var.setPadding(iX, iX, iX, iX);
        ViewGroup.LayoutParams layoutParams = h11Var.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = a24.X(f4);
        layoutParams.height = a24.X(f5);
        h11Var.setLayoutParams(layoutParams);
        float f6 = f2 * 3.0f;
        g11Var.y0.setAlpha(f6 <= 1.0f ? f6 : 1.0f);
    }

    @Override // defpackage.qbf
    public final void c(int i) {
        ac1 ac1Var;
        raf rafVar;
        ViewPager2 viewPager2 = this.a;
        boolean z = viewPager2.J0;
        udd.q("CallModeScrollTag", "viewpager position changed position=" + i + " isUserInputEnabled=" + z);
        if (z && (ac1Var = (ac1) this.d.G(i)) != null && (rafVar = ac1Var.a) != null && rafVar != raf.b) {
            this.e.invoke(rafVar);
        }
        viewPager2.setUserInputEnabled(true);
    }
}
