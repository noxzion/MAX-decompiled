package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final class qud {
    public final View a;
    public final boolean b = false;
    public int c;
    public int d;
    public final ms e;
    public ktd f;

    public qud(View view) {
        this.a = view;
        ms msVar = new ms(9);
        msVar.b = 0;
        msVar.c = 0;
        this.e = msVar;
    }

    public final ms a(int i, int i2) {
        int iMin;
        ms msVar = this.e;
        msVar.b = i;
        msVar.c = i2;
        ktd ktdVar = this.f;
        if (ktdVar == null) {
            return msVar;
        }
        boolean z = this.b;
        int i3 = ktdVar.x0;
        if (z) {
            iMin = this.d;
        } else {
            iMin = this.c;
            if (i3 >= iMin && i3 <= (iMin = this.d)) {
                iMin = i3;
            }
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view = this.a;
        if (mode == 1073741824) {
            iMin = (int) Math.min(iMin, (View.MeasureSpec.getSize(i2) - view.getPaddingBottom()) - view.getPaddingTop());
        }
        msVar.b = View.MeasureSpec.makeMeasureSpec(view.getPaddingRight() + view.getPaddingLeft() + ((int) ((ktdVar.w0 / i3) * iMin)), 1073741824);
        msVar.c = View.MeasureSpec.makeMeasureSpec(view.getPaddingBottom() + view.getPaddingTop() + iMin, 1073741824);
        return msVar;
    }

    public final void b(ktd ktdVar) {
        this.f = ktdVar;
        c();
    }

    public final void c() {
        ktd ktdVar = this.f;
        if (ktdVar != null && ktdVar.y0) {
            this.c = a24.X(158 * dh4.c().getDisplayMetrics().density);
            this.d = a24.X(194 * dh4.c().getDisplayMetrics().density);
        } else {
            float f = 170;
            this.c = a24.X(dh4.c().getDisplayMetrics().density * f);
            this.d = a24.X(f * dh4.c().getDisplayMetrics().density);
        }
    }
}
