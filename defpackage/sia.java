package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.a;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* loaded from: classes.dex */
public final class sia extends qbf {
    public final LinearLayoutManager a;
    public tbf b;

    public sia(LinearLayoutManager linearLayoutManager) {
        this.a = linearLayoutManager;
    }

    @Override // defpackage.qbf
    public final void a(int i) {
    }

    @Override // defpackage.qbf
    public final void b(int i, float f, int i2) {
        if (this.b == null) {
            return;
        }
        float f2 = -f;
        int i3 = 0;
        while (true) {
            LinearLayoutManager linearLayoutManager = this.a;
            if (i3 >= linearLayoutManager.w()) {
                return;
            }
            View viewV = linearLayoutManager.v(i3);
            if (viewV == null) {
                Locale locale = Locale.US;
                throw new IllegalStateException(rf0.g("LayoutManager returned a null child at pos ", i3, "/", linearLayoutManager.w(), " while transforming pages"));
            }
            float fM = (a.M(viewV) - i) + f2;
            j9 j9Var = (j9) this.b;
            tn3 tn3Var = ((ig0) j9Var.c).K0;
            boolean z = tn3Var.j() > 1;
            int iX = a24.X(20 * dh4.c().getDisplayMetrics().density);
            int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
            int i4 = iX + iX2;
            float f3 = fM * (-i4);
            ViewPager2 viewPager2 = (ViewPager2) j9Var.b;
            if (viewPager2.getOrientation() == 0) {
                ViewGroup.LayoutParams layoutParams = viewV.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (viewV instanceof p4a) {
                    marginLayoutParams.setMarginStart(0);
                    marginLayoutParams.setMarginEnd(0);
                } else if (!z) {
                    marginLayoutParams.setMarginStart(iX2);
                    marginLayoutParams.setMarginEnd(iX2);
                } else if (viewPager2.getCurrentItem() == 0) {
                    marginLayoutParams.setMarginStart(iX2);
                    marginLayoutParams.setMarginEnd(i4);
                } else if (viewPager2.getCurrentItem() == tn3Var.j() - 1) {
                    marginLayoutParams.setMarginStart(i4);
                    marginLayoutParams.setMarginEnd(iX2);
                }
                viewV.setLayoutParams(marginLayoutParams);
                if (!z) {
                    f3 = 0.0f;
                } else if (xy6.w(viewPager2)) {
                    f3 = -f3;
                }
                viewV.setTranslationX(f3);
            }
            i3++;
        }
    }

    @Override // defpackage.qbf
    public final void c(int i) {
    }
}
