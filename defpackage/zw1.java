package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* loaded from: classes.dex */
public final class zw1 extends hd7 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw1(Object obj, Context context, int i) {
        super(context);
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.hd7
    public int b(View view, int i) {
        switch (this.p) {
            case 0:
                ((CarouselLayoutManager) this.q).getClass();
                return 0;
            default:
                return super.b(view, i);
        }
    }

    @Override // defpackage.hd7
    public int c(View view, int i) {
        switch (this.p) {
            case 0:
                ((CarouselLayoutManager) this.q).getClass();
                return 0;
            default:
                return super.c(view, i);
        }
    }

    @Override // defpackage.hd7
    public float d(DisplayMetrics displayMetrics) {
        switch (this.p) {
            case 1:
                return 100.0f / displayMetrics.densityDpi;
            case 2:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.d(displayMetrics);
        }
    }

    @Override // defpackage.hd7
    public int f(int i) {
        switch (this.p) {
            case 1:
                return Math.min(100, super.f(i));
            default:
                return super.f(i);
        }
    }

    @Override // defpackage.hd7
    public PointF g(int i) {
        switch (this.p) {
            case 0:
                return ((CarouselLayoutManager) this.q).a(i);
            default:
                return super.g(i);
        }
    }

    @Override // defpackage.hd7
    public void j(View view, l34 l34Var) {
        switch (this.p) {
            case 1:
                e04 e04Var = (e04) this.q;
                int[] iArrB = e04Var.b(e04Var.a.getLayoutManager(), view);
                int i = iArrB[0];
                int i2 = iArrB[1];
                int iE = e(Math.max(Math.abs(i), Math.abs(i2)));
                if (iE > 0) {
                    l34Var.e(i, i2, iE, this.i);
                    break;
                }
                break;
            case 2:
                e04 e04Var2 = (e04) this.q;
                RecyclerView recyclerView = e04Var2.a;
                if (recyclerView != null) {
                    int[] iArrB2 = e04Var2.b(recyclerView.getLayoutManager(), view);
                    int i3 = iArrB2[0];
                    int i4 = iArrB2[1];
                    int iE2 = e(Math.max(Math.abs(i3), Math.abs(i4)));
                    if (iE2 > 0) {
                        l34Var.e(i3, i4, iE2, this.i);
                        break;
                    }
                }
                break;
            default:
                super.j(view, l34Var);
                break;
        }
    }
}
