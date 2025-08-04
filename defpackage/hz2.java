package defpackage;

import android.content.Context;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class hz2 extends f6c {
    public final wce X;
    public final zg4 Y;
    public final List Z;
    public final Context o;

    public hz2(Context context, ArrayList arrayList) {
        this.o = context;
        this.Z = arrayList;
        r7e r7eVar = wce.a0;
        this.X = fja.E(context);
        this.Y = zg4.b();
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.Z.size();
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        gz2 gz2Var = (gz2) b7cVar;
        cv0 cv0Var = (cv0) this.Z.get(i);
        fz2 fz2Var = new fz2(this, i, cv0Var, 0);
        boolean z = cv0Var.d;
        AppCompatCheckBox appCompatCheckBox = gz2Var.J0;
        appCompatCheckBox.setChecked(z);
        gz2Var.K0.setText(cv0Var.a);
        gz2Var.L0.setText(cv0Var.c);
        gz2Var.a.setOnClickListener(new ub(gz2Var, 16, fz2Var));
        appCompatCheckBox.setOnClickListener(fz2Var);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        Context context = this.o;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new n6c(-1, -2));
        wce wceVar = this.X;
        RippleDrawable rippleDrawableC = swb.C(0, wceVar.i);
        linearLayout.setWeightSum(1.0f);
        linearLayout.setBackground(rippleDrawableC);
        xy6.c(linearLayout);
        zg4 zg4Var = this.Y;
        at7.g(linearLayout, zg4Var.m);
        at7.f(linearLayout, zg4Var.r);
        at7.e(linearLayout, zg4Var.j);
        at7.h(linearLayout, zg4Var.j);
        AppCompatCheckBox appCompatCheckBox = new AppCompatCheckBox(context, null);
        nge ngeVar = nte.k;
        ngeVar.b(appCompatCheckBox, yq4.b);
        int i2 = wceVar.k;
        appCompatCheckBox.setHighlightColor(i2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 16;
        xy6.c(appCompatCheckBox);
        at7.f(appCompatCheckBox, zg4Var.d);
        linearLayout.addView(appCompatCheckBox, layoutParams);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setTextColor(wceVar.F);
        ngeVar.b(appCompatTextView, yq4.b);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatTextView.setEllipsize(truncateAt);
        appCompatTextView.setSingleLine(true);
        appCompatTextView.setLines(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 8388627;
        xy6.c(appCompatTextView);
        appCompatTextView.setTextAlignment(5);
        linearLayout.addView(appCompatTextView, layoutParams2);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setTextColor(i2);
        ngeVar.b(appCompatTextView2, yq4.b);
        appCompatTextView2.setEllipsize(truncateAt);
        appCompatTextView2.setSingleLine(true);
        appCompatTextView2.setLines(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 8388627;
        xy6.c(appCompatCheckBox);
        appCompatTextView.setTextAlignment(5);
        linearLayout.addView(appCompatTextView2, layoutParams3);
        return new gz2(linearLayout, appCompatCheckBox, appCompatTextView, appCompatTextView2);
    }
}
