package ru.ok.messages.video.widgets;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.cic;
import defpackage.i03;
import defpackage.n10;
import defpackage.o2a;
import defpackage.re3;
import defpackage.vl;
import defpackage.w6a;
import defpackage.xhc;
import defpackage.xhe;
import defpackage.yqb;
import defpackage.zg4;

/* loaded from: classes2.dex */
public class LiveVideoPlaceHolderView extends ConstraintLayout implements xhe {
    public w6a K0;
    public i03 L0;
    public AppCompatTextView M0;
    public AppCompatTextView N0;
    public GradientDrawable O0;
    public n10 P0;

    public LiveVideoPlaceHolderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        w();
    }

    @Override // defpackage.xhe
    public final void c() {
        this.O0.setColor(getContext().getResources().getColor(xhc.c));
        this.M0.setTextColor(-1);
        this.N0.setTextColor(-1);
    }

    public void setCorners(float[] fArr) {
        this.O0.setCornerRadii(fArr);
    }

    public final void w() {
        this.K0 = (w6a) ((o2a) vl.b()).getAccessor().c(w6a.class);
        this.L0 = ((o2a) vl.b()).n().a;
        getContext();
        zg4 zg4VarB = zg4.b();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.O0 = gradientDrawable;
        setBackground(gradientDrawable);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.M0 = appCompatTextView;
        appCompatTextView.setId(yqb.view_not_started_live_video__title);
        this.M0.setGravity(17);
        this.M0.setTextSize(0, zg4VarB.J);
        this.M0.setText(getResources().getText(cic.Z2));
        re3 re3Var = new re3(0, -2);
        re3Var.i = 0;
        re3Var.t = 0;
        re3Var.v = 0;
        re3Var.k = yqb.view_not_started_live_video__subtitle;
        re3Var.K = 2;
        int i = zg4VarB.e;
        ((ViewGroup.MarginLayoutParams) re3Var).leftMargin = i;
        ((ViewGroup.MarginLayoutParams) re3Var).rightMargin = i;
        addView(this.M0, re3Var);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(getContext(), null);
        this.N0 = appCompatTextView2;
        appCompatTextView2.setId(yqb.view_not_started_live_video__subtitle);
        this.N0.setGravity(17);
        this.N0.setTextSize(0, zg4VarB.J);
        this.N0.setTypeface(null, 1);
        re3 re3Var2 = new re3(0, -2);
        re3Var2.j = yqb.view_not_started_live_video__title;
        re3Var2.t = 0;
        re3Var2.v = 0;
        re3Var2.l = 0;
        int i2 = zg4VarB.e;
        ((ViewGroup.MarginLayoutParams) re3Var2).leftMargin = i2;
        ((ViewGroup.MarginLayoutParams) re3Var2).rightMargin = i2;
        addView(this.N0, re3Var2);
        c();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x() {
        /*
            r12 = this;
            n10 r0 = r12.P0
            if (r0 == 0) goto L93
            boolean r1 = r0.g
            if (r1 == 0) goto L93
            i03 r1 = r12.L0
            long r1 = r1.m()
            long r3 = r0.k
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L16
            goto L93
        L16:
            w6a r0 = r12.K0
            n10 r1 = r12.P0
            long r1 = r1.k
            i03 r3 = r0.c
            long r4 = r3.m()
            java.util.Locale r3 = r3.u()
            java.lang.String[] r6 = defpackage.dhe.b
            long r1 = r1 - r4
            r4 = 0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 > 0) goto L32
            java.lang.String r0 = "0:00:00"
            goto L82
        L32:
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r4 = r4.toHours(r1)
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            long r6 = r6 * r4
            long r6 = r1 - r6
            r8 = 60000(0xea60, double:2.9644E-319)
            long r10 = r6 / r8
            long r8 = r8 * r10
            long r6 = r6 - r8
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            r8 = 86400000(0x5265c00, double:4.2687272E-316)
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 >= 0) goto L66
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.Long r1 = java.lang.Long.valueOf(r10)
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "%d:%02d:%02d"
            java.lang.String r0 = java.lang.String.format(r3, r1, r0)
            goto L82
        L66:
            r1 = 24
            long r6 = r4 / r1
            long r1 = r1 * r6
            long r4 = r4 - r1
            int r1 = (int) r6
            int r2 = defpackage.fsb.tt_dates_days
            android.content.Context r0 = r0.a
            java.lang.String r1 = defpackage.xs7.r(r2, r1, r0)
            int r2 = (int) r4
            int r3 = defpackage.fsb.tt_dates_hours
            java.lang.String r0 = defpackage.xs7.r(r3, r2, r0)
            java.lang.String r2 = " "
            java.lang.String r0 = defpackage.me4.i(r1, r2, r0)
        L82:
            androidx.appcompat.widget.AppCompatTextView r1 = r12.N0
            r1.setText(r0)
            androidx.appcompat.widget.AppCompatTextView r0 = r12.M0
            r1 = 0
            r0.setVisibility(r1)
            androidx.appcompat.widget.AppCompatTextView r0 = r12.N0
            r0.setVisibility(r1)
            goto L9f
        L93:
            androidx.appcompat.widget.AppCompatTextView r0 = r12.M0
            r1 = 8
            r0.setVisibility(r1)
            androidx.appcompat.widget.AppCompatTextView r0 = r12.N0
            r0.setVisibility(r1)
        L9f:
            n10 r0 = r12.P0
            if (r0 == 0) goto Lb3
            java.lang.String r0 = r0.d
            boolean r0 = defpackage.r1g.p(r0)
            if (r0 == 0) goto Lb3
            android.graphics.drawable.GradientDrawable r12 = r12.O0
            r0 = 255(0xff, float:3.57E-43)
            r12.setAlpha(r0)
            goto Lba
        Lb3:
            android.graphics.drawable.GradientDrawable r12 = r12.O0
            r0 = 127(0x7f, float:1.78E-43)
            r12.setAlpha(r0)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.video.widgets.LiveVideoPlaceHolderView.x():void");
    }
}
