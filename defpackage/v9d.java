package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class v9d extends LinearLayout implements mhe {
    public final mz9 a;
    public final AppCompatTextView b;
    public final AppCompatTextView c;
    public final AppCompatTextView o;
    public final AppCompatTextView w0;
    public final LinearLayout x0;

    public v9d(Context context) {
        super(context, null);
        mz9 mz9Var = new mz9(context);
        mz9Var.setId(yaa.k);
        float f = 96;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 1;
        float f2 = 12;
        layoutParams.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f2);
        layoutParams.topMargin = a24.X(f2 * dh4.c().getDisplayMetrics().density);
        mz9Var.setLayoutParams(layoutParams);
        mz9Var.setAvatarShape(dz9.a);
        this.a = mz9Var;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(yaa.n);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = a24.X(6 * dh4.c().getDisplayMetrics().density);
        appCompatTextView.setLayoutParams(layoutParams2);
        float f3 = 20;
        appCompatTextView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f3), appCompatTextView.getPaddingTop(), a24.X(dh4.c().getDisplayMetrics().density * f3), appCompatTextView.getPaddingBottom());
        appCompatTextView.setGravity(1);
        nte.b.b(appCompatTextView, yq4.b);
        s59 s59Var = km4.y0;
        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
        appCompatTextView.setMaxLines(2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatTextView.setEllipsize(truncateAt);
        this.b = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setId(yaa.p);
        appCompatTextView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        appCompatTextView2.setGravity(1);
        nge ngeVar = nte.m;
        ngeVar.b(appCompatTextView2, yq4.b);
        s59Var.r(appCompatTextView2);
        appCompatTextView2.setTextColor(-16745729);
        this.c = appCompatTextView2;
        AppCompatTextView appCompatTextView3 = new AppCompatTextView(context, null);
        appCompatTextView3.setId(yaa.m);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        float f4 = 4;
        layoutParams3.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f4));
        layoutParams3.setMarginEnd(a24.X(f4 * dh4.c().getDisplayMetrics().density));
        appCompatTextView3.setLayoutParams(layoutParams3);
        appCompatTextView3.setText("·");
        appCompatTextView3.setGravity(1);
        ngeVar.b(appCompatTextView3, yq4.b);
        appCompatTextView3.setTextColor(s59Var.r(appCompatTextView3).getText().g);
        this.o = appCompatTextView3;
        AppCompatTextView appCompatTextView4 = new AppCompatTextView(context, null);
        appCompatTextView4.setId(yaa.o);
        appCompatTextView4.setLayoutParams(new k23(-2, -2));
        appCompatTextView4.setGravity(1);
        ngeVar.b(appCompatTextView4, yq4.b);
        s59Var.r(appCompatTextView4);
        appCompatTextView4.setTextColor(-16745729);
        appCompatTextView4.setEllipsize(truncateAt);
        appCompatTextView4.setMaxLines(1);
        this.w0 = appCompatTextView4;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(yaa.l);
        linearLayout.setLayoutParams(new k23(-2, -2));
        linearLayout.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f3), linearLayout.getPaddingTop(), a24.X(f3 * dh4.c().getDisplayMetrics().density), linearLayout.getPaddingBottom());
        linearLayout.setOrientation(0);
        linearLayout.addView(appCompatTextView2);
        linearLayout.addView(appCompatTextView3);
        linearLayout.addView(appCompatTextView4);
        this.x0 = linearLayout;
        setId(yaa.j);
        k23 k23Var = new k23(-1, -2);
        setMinimumHeight(a24.X(172 * dh4.c().getDisplayMetrics().density));
        k23Var.a = 2;
        k23Var.b = -0.3f;
        ((FrameLayout.LayoutParams) k23Var).bottomMargin = a24.X(24 * dh4.c().getDisplayMetrics().density);
        setLayoutParams(k23Var);
        setClipToPadding(false);
        setGravity(1);
        setOrientation(1);
        addView(mz9Var);
        addView(appCompatTextView);
        addView(linearLayout);
    }

    private final void setDivider(boolean z) {
        this.o.setVisibility(z ? 0 : 8);
    }

    private final void setNickname(String str) {
        AppCompatTextView appCompatTextView = this.w0;
        appCompatTextView.setVisibility(true ^ (str == null || str.length() == 0) ? 0 : 8);
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
    }

    private final void setPhoneNumber(String str) {
        AppCompatTextView appCompatTextView = this.c;
        appCompatTextView.setVisibility(true ^ (str == null || str.length() == 0) ? 0 : 8);
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.b.setTextColor(pdaVar.getText().e);
        this.c.setTextColor(-16745729);
        this.w0.setTextColor(-16745729);
        this.o.setTextColor(pdaVar.getText().g);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        this.x0.setAlpha(f);
        this.a.setAlpha(f);
    }

    public final void setAvatarClickedListener(s16 s16Var) {
        a24.Z(this.a, 300L, new q6(23, s16Var));
    }

    public final void setNicknameClickListener(s16 s16Var) {
        a24.Z(this.w0, 300L, new q6(22, s16Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTopBarContent(defpackage.u9d r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.b
            mz9 r1 = r5.a
            r1.setAvatarUrl(r0)
            ub0 r0 = new ub0
            long r2 = r6.a
            java.lang.CharSequence r4 = r6.d
            r0.<init>(r4, r2)
            r2 = 1
            r1.g(r0, r2)
            androidx.appcompat.widget.AppCompatTextView r0 = r5.b
            java.lang.String r1 = r6.c
            r0.setText(r1)
            java.lang.String r0 = r6.e
            r5.setPhoneNumber(r0)
            java.lang.String r6 = r6.f
            r5.setNickname(r6)
            r1 = 0
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 != 0) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L32
        L31:
            r0 = r2
        L32:
            r0 = r0 ^ r2
            if (r0 == 0) goto L45
            if (r6 == 0) goto L40
            int r6 = r6.length()
            if (r6 != 0) goto L3e
            goto L40
        L3e:
            r6 = r1
            goto L41
        L40:
            r6 = r2
        L41:
            r6 = r6 ^ r2
            if (r6 == 0) goto L45
            goto L46
        L45:
            r2 = r1
        L46:
            r5.setDivider(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9d.setTopBarContent(u9d):void");
    }

    public final void setUserPhoneClickListener(s16 s16Var) {
        a24.Z(this.c, 300L, new q6(21, s16Var));
    }
}
