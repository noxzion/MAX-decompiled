package ru.ok.messages.media.attaches;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import defpackage.dh4;
import defpackage.ete;
import defpackage.jj7;
import defpackage.jlc;
import defpackage.ln4;
import defpackage.mn8;
import defpackage.o10;
import defpackage.p10;
import defpackage.pgc;
import defpackage.vo8;
import defpackage.vy;
import defpackage.xm8;
import defpackage.y66;
import defpackage.zg4;

/* loaded from: classes2.dex */
public class ShareMediaView extends mn8 {
    public float c1;

    public ShareMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getContext();
        zg4.b();
        this.c1 = dh4.b((int) 9.0f);
    }

    @Override // defpackage.mn8
    public final void n(xm8 xm8Var) {
        jj7 jj7Var;
        vo8 vo8Var = xm8Var.a;
        o10 o10Var = vo8Var.i().g;
        xm8 xm8Var2 = this.C0;
        boolean z = xm8Var2 == null || xm8Var2.a.b != vo8Var.b || ete.d(xm8Var2, xm8Var);
        boolean z2 = z || this.C0 == null || (jj7Var = this.A0) == null || mn8.G(o10Var, jj7Var.u(0));
        p10 p10Var = new p10();
        p10Var.a(o10Var);
        jj7 jj7VarC = p10Var.c();
        this.A0 = jj7VarC;
        this.C0 = xm8Var;
        vy vyVarT = t(xm8Var, 0, jj7VarC.u(0));
        if (z2) {
            ln4 ln4Var = vyVarT.o;
            ln4Var.getClass();
            ((y66) ln4Var).h(jlc.g);
            o10 o10VarU = this.A0.u(0);
            if (ete.z(o10VarU) > ete.B(o10VarU)) {
                ln4 ln4Var2 = vyVarT.o;
                ln4Var2.getClass();
                ((y66) ln4Var2).n(pgc.a(0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                ln4 ln4Var3 = vyVarT.o;
                ln4Var3.getClass();
                float f = this.c1;
                ((y66) ln4Var3).n(pgc.a(0.0f, 0.0f, f, f));
            }
            Q(this.A0.u(0), vyVarT, false);
        }
        if (z) {
            N();
        }
        requestLayout();
    }

    @Override // defpackage.mn8, android.view.View
    public final void onMeasure(int i, int i2) {
        o10 o10VarU = this.A0.u(0);
        if (ete.z(o10VarU) > ete.B(o10VarU)) {
            int size = (int) ((View.MeasureSpec.getSize(i) * 2.0f) / 3.0f);
            setMeasuredDimension((int) ((ete.B(o10VarU) / ete.z(o10VarU)) * size), size);
        } else {
            int size2 = View.MeasureSpec.getSize(i);
            setMeasuredDimension(size2, (int) ((ete.z(o10VarU) / ete.B(o10VarU)) * size2));
        }
        ((vy) this.o.c(0)).Z.d(getMeasuredWidth(), getMeasuredHeight());
        J();
    }

    @Override // defpackage.mn8
    public final int u(o10 o10Var) {
        return 0;
    }
}
