package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.a;

/* loaded from: classes2.dex */
public final class hw8 extends hd7 {
    public final boolean p;

    public hw8(int i, Context context, boolean z) {
        super(context);
        this.p = z;
        if (i >= 0) {
            this.a = i;
        }
    }

    @Override // defpackage.hd7
    public final void j(View view, l34 l34Var) {
        int iL;
        int iH = h();
        a aVar = this.c;
        if (aVar == null || !aVar.f()) {
            iL = 0;
        } else {
            n6c n6cVar = (n6c) view.getLayoutParams();
            iL = l(a.F(view) - ((ViewGroup.MarginLayoutParams) n6cVar).topMargin, a.z(view) + ((ViewGroup.MarginLayoutParams) n6cVar).bottomMargin, aVar.L(), aVar.o - aVar.I(), iH);
        }
        int iE = e(iL);
        if (iE > 0) {
            int i = -iL;
            if (iE > 300) {
                iE = 300;
            }
            l34Var.e(0, i, iE, this.i);
        }
    }

    public final int l(int i, int i2, int i3, int i4, int i5) {
        int iL;
        if (i5 == -1) {
            return me4.c(30, dh4.c().getDisplayMetrics().density, i3 - i);
        }
        boolean z = this.p;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            }
            int i6 = i4 - i2;
            return (i6 - (i2 - i) >= i3 || z) ? i6 : i3 - i;
        }
        if (!z && (iL = l(i, i2, i3, i4, -1)) > 0) {
            return iL;
        }
        int iL2 = l(i, i2, i3, i4, 1);
        if (iL2 < 0) {
            return iL2;
        }
        return 0;
    }
}
