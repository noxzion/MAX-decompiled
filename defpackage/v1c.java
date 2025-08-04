package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class v1c extends LinearLayout implements mhe {
    public final mz9 a;
    public final TextView b;

    public v1c(Context context) {
        super(context, null);
        mz9 mz9Var = new mz9(context);
        mz9Var.setId(View.generateViewId());
        float f = 64;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, 0, 0, a24.X(8 * dh4.c().getDisplayMetrics().density));
        mz9Var.setLayoutParams(layoutParams);
        mz9Var.setAvatarShape(dz9.a);
        this.a = mz9Var;
        TextView textView = new TextView(context);
        textView.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        setHorizontalGravity(17);
        textView.setLayoutParams(layoutParams2);
        float f2 = 82;
        textView.setMaxWidth(a24.X(dh4.c().getDisplayMetrics().density * f2));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        nte.s.b(textView, yq4.b);
        textView.setTextColor(km4.y0.r(textView).getText().e);
        this.b = textView;
        setOrientation(1);
        setLayoutParams(new ViewGroup.LayoutParams(a24.X(f2 * dh4.c().getDisplayMetrics().density), -2));
        addView(mz9Var);
        addView(textView);
    }

    public final mz9 getAvatar() {
        return this.a;
    }

    public final TextView getName() {
        return this.b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (tge.c(this.b)) {
            setVerified(true);
        }
        super.onMeasure(i, i2);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.b.setTextColor(pdaVar.getText().e);
    }

    public final void setAbbreviation(ub0 ub0Var) {
        this.a.g(ub0Var, true);
    }

    public final void setAvatar(String str) {
        this.a.setAvatarUrl(str);
    }

    public final void setAvatarShape(gz9 gz9Var) {
        this.a.setAvatarShape(gz9Var);
    }

    public final void setName(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public final void setOnline(boolean z) {
        this.a.setOnlineBadgeVisibility(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setVerified(boolean r5) {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.b
            float r1 = defpackage.tge.e(r0)
            int r1 = defpackage.xy6.C(r1)
            r2 = 0
            if (r5 == 0) goto L1a
            b1f r3 = defpackage.tge.a(r0)
            if (r3 == 0) goto L16
            int r3 = r3.a
            goto L17
        L16:
            r3 = r2
        L17:
            if (r3 != r1) goto L1a
            return
        L1a:
            if (r5 == 0) goto L36
            b1f r5 = defpackage.tge.a(r0)
            if (r5 == 0) goto L24
            int r2 = r5.a
        L24:
            if (r2 == r1) goto L36
            b1f r5 = new b1f
            android.content.Context r4 = r4.getContext()
            u1c r2 = new u1c
            r3 = 0
            r2.<init>(r3)
            r5.<init>(r4, r1, r2)
            goto L37
        L36:
            r5 = 0
        L37:
            defpackage.tge.d(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1c.setVerified(boolean):void");
    }
}
