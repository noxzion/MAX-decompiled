package ru.ok.messages.media.attaches;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.at7;
import defpackage.bf3;
import defpackage.fja;
import defpackage.jlc;
import defpackage.k93;
import defpackage.o2a;
import defpackage.pgc;
import defpackage.r7e;
import defpackage.re3;
import defpackage.vl;
import defpackage.wce;
import defpackage.xe3;
import defpackage.y66;
import defpackage.yqb;
import defpackage.zg4;

/* loaded from: classes2.dex */
public class ShareAttachHeaderView extends ConstraintLayout {
    public zg4 K0;
    public int L0;
    public int M0;
    public AppCompatTextView N0;
    public AppCompatTextView O0;
    public AppCompatTextView P0;
    public SimpleDraweeView Q0;
    public wce R0;

    public ShareAttachHeaderView(Context context) {
        super(context);
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        boolean z = this.Q0.getVisibility() == 0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - (z ? this.L0 - (this.M0 * 2) : 0), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.P0.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.N0.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        if (z) {
            int measuredHeight = this.N0.getMeasuredHeight() + this.P0.getMeasuredHeight();
            if (measuredHeight < this.L0) {
                this.Q0.getLayoutParams().width = measuredHeight;
                this.Q0.getLayoutParams().height = measuredHeight;
            } else {
                this.Q0.getLayoutParams().width = this.L0;
                this.Q0.getLayoutParams().height = this.L0;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setImageVisibility(int i) {
        this.Q0.setVisibility(i);
    }

    public final void w() {
        k93 k93VarB = vl.b();
        getContext();
        this.K0 = zg4.b();
        ((o2a) k93VarB).d();
        zg4 zg4Var = this.K0;
        this.L0 = zg4Var.y;
        this.M0 = zg4Var.h;
        Context context = getContext();
        r7e r7eVar = wce.a0;
        this.R0 = fja.E(context);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        this.Q0 = simpleDraweeView;
        simpleDraweeView.setId(yqb.view_share_attach__iv_small_image);
        ((y66) this.Q0.getHierarchy()).h(jlc.g);
        y66 y66Var = (y66) this.Q0.getHierarchy();
        float f = this.K0.d;
        pgc pgcVarA = pgc.a(f, f, f, f);
        pgcVarA.h = true;
        y66Var.n(pgcVarA);
        at7.g(this.Q0, this.M0);
        int i = this.K0.y;
        re3 re3Var = new re3(this.M0 + i, i);
        re3Var.X = true;
        re3Var.W = true;
        addView(this.Q0, re3Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.P0 = appCompatTextView;
        appCompatTextView.setId(yqb.view_share_attach__tv_host);
        this.P0.setIncludeFontPadding(false);
        this.P0.setMaxLines(1);
        this.P0.setTextColor(this.R0.v);
        this.P0.setTextSize(0, this.K0.H);
        AppCompatTextView appCompatTextView2 = this.P0;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatTextView2.setEllipsize(truncateAt);
        this.P0.setGravity(8388611);
        this.P0.setTextAlignment(5);
        re3 re3Var2 = new re3(-2, -2);
        re3Var2.W = true;
        re3Var2.X = true;
        re3Var2.E = 0.0f;
        addView(this.P0, re3Var2);
        AppCompatTextView appCompatTextView3 = new AppCompatTextView(getContext(), null);
        this.N0 = appCompatTextView3;
        appCompatTextView3.setId(yqb.view_share_attach__tv_title);
        this.N0.setIncludeFontPadding(false);
        this.N0.setMaxLines(2);
        this.N0.setTextSize(0, this.K0.I);
        this.N0.setTypeface(Typeface.DEFAULT_BOLD);
        this.N0.setEllipsize(truncateAt);
        this.N0.setGravity(8388611);
        this.N0.setTextAlignment(5);
        re3 re3Var3 = new re3(-2, -2);
        re3Var3.W = true;
        re3Var3.X = true;
        re3Var3.E = 0.0f;
        addView(this.N0, re3Var3);
        AppCompatTextView appCompatTextView4 = new AppCompatTextView(getContext(), null);
        this.O0 = appCompatTextView4;
        appCompatTextView4.setId(yqb.view_share_attach__tv_description);
        this.O0.setMaxLines(3);
        this.O0.setTextColor(this.R0.v);
        this.O0.setTextSize(0, this.K0.I);
        this.O0.setEllipsize(truncateAt);
        this.O0.setGravity(8388611);
        this.O0.setTextAlignment(5);
        re3 re3Var4 = new re3(-2, -2);
        re3Var4.W = true;
        re3Var4.X = true;
        re3Var4.E = 0.0f;
        addView(this.O0, re3Var4);
        bf3 bf3Var = new bf3();
        bf3Var.c(this);
        bf3Var.d(this.Q0.getId(), 3, 0, 3);
        bf3Var.d(this.Q0.getId(), 7, 0, 7);
        bf3Var.g(this.Q0.getId()).d.y = "1:1";
        bf3Var.d(this.P0.getId(), 6, 0, 6);
        bf3Var.d(this.P0.getId(), 3, 0, 3);
        bf3Var.d(this.P0.getId(), 7, this.Q0.getId(), 6);
        bf3Var.d(this.N0.getId(), 6, 0, 6);
        bf3Var.d(this.N0.getId(), 3, this.P0.getId(), 4);
        bf3Var.d(this.N0.getId(), 7, this.Q0.getId(), 6);
        int i2 = yqb.view_share_attach_header__vertical_barrier;
        int[] iArr = {this.Q0.getId(), this.P0.getId(), this.N0.getId()};
        xe3 xe3Var = bf3Var.g(i2).d;
        xe3Var.h0 = 1;
        xe3Var.f0 = 3;
        xe3Var.g0 = 0;
        xe3Var.a = false;
        xe3Var.i0 = iArr;
        bf3Var.d(this.O0.getId(), 6, 0, 6);
        bf3Var.d(this.O0.getId(), 3, yqb.view_share_attach_header__vertical_barrier, 3);
        bf3Var.d(this.O0.getId(), 7, 0, 7);
        bf3Var.d(this.O0.getId(), 4, 0, 4);
        bf3Var.a(this);
    }

    public ShareAttachHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        w();
    }
}
