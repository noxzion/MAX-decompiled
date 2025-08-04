package ru.ok.messages.media.attaches;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.dh4;
import defpackage.fja;
import defpackage.in8;
import defpackage.jlc;
import defpackage.k93;
import defpackage.ln8;
import defpackage.mn8;
import defpackage.o2a;
import defpackage.pgc;
import defpackage.po0;
import defpackage.r7e;
import defpackage.sad;
import defpackage.vl;
import defpackage.wce;
import defpackage.y66;
import defpackage.yqb;
import defpackage.zg4;

/* loaded from: classes2.dex */
public class ShareAttachView extends FrameLayout implements in8, View.OnClickListener {
    public final ShareAttachBigImageBgView A0;
    public final ShareMediaView B0;
    public final wce C0;
    public boolean D0;
    public final zg4 a;
    public final LinearLayout b;
    public final FrameLayout c;
    public final ShareAttachHeaderView o;
    public final View w0;
    public final View x0;
    public final ShareAttachHeaderView y0;
    public final ShareAttachBigImageView z0;

    public ShareAttachView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.D0 = true;
        getContext();
        this.a = zg4.b();
        Context context2 = getContext();
        r7e r7eVar = wce.a0;
        this.C0 = fja.E(context2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        addView(this.b, new FrameLayout.LayoutParams(this.D0 ? -1 : -2, -2));
        ShareAttachHeaderView shareAttachHeaderView = new ShareAttachHeaderView(getContext());
        this.o = shareAttachHeaderView;
        zg4 zg4Var = this.a;
        int i = zg4Var.h;
        shareAttachHeaderView.setPadding(i, i, i, zg4Var.f);
        this.b.addView(this.o, new LinearLayout.LayoutParams(this.D0 ? -1 : -2, -2));
        View view = new View(getContext());
        this.w0 = view;
        view.setBackgroundColor(this.C0.p);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.a.a);
        layoutParams.setMarginStart(this.a.h);
        layoutParams.setMarginEnd(this.a.h);
        this.b.addView(this.w0, layoutParams);
        ShareAttachHeaderView shareAttachHeaderView2 = new ShareAttachHeaderView(getContext());
        this.y0 = shareAttachHeaderView2;
        int i2 = this.a.h;
        shareAttachHeaderView2.setPadding(i2, i2, i2, 0);
        this.b.addView(this.y0, new LinearLayout.LayoutParams(this.D0 ? -1 : -2, -2));
        this.c = new FrameLayout(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = this.a.f;
        this.b.addView(this.c, layoutParams2);
        ShareAttachBigImageBgView shareAttachBigImageBgView = new ShareAttachBigImageBgView(getContext());
        k93 k93VarB = vl.b();
        int i3 = po0.f;
        k93VarB.a(25, 1);
        ((o2a) k93VarB).d();
        this.A0 = shareAttachBigImageBgView;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        this.c.addView(this.A0, layoutParams3);
        ShareAttachBigImageView shareAttachBigImageView = new ShareAttachBigImageView(getContext());
        k93 k93VarB2 = vl.b();
        shareAttachBigImageView.getContext();
        zg4.b();
        ((o2a) k93VarB2).d();
        this.z0 = shareAttachBigImageView;
        ((y66) shareAttachBigImageView.getHierarchy()).h(jlc.g);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams4.gravity = 17;
        this.c.addView(this.z0, layoutParams4);
        ShareMediaView shareMediaView = new ShareMediaView(getContext());
        shareMediaView.getContext();
        zg4.b();
        shareMediaView.c1 = dh4.b(r1);
        this.B0 = shareMediaView;
        shareMediaView.setId(yqb.view_share_attach__media);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.gravity = 17;
        this.c.addView(this.B0, layoutParams5);
        View view2 = new View(getContext());
        this.x0 = view2;
        view2.setBackgroundColor(this.C0.p);
        this.c.addView(this.x0, new FrameLayout.LayoutParams(-1, this.a.a));
        setClickable(true);
        y66 y66Var = (y66) this.A0.getHierarchy();
        this.a.getClass();
        float fB = dh4.b((int) 9.0f);
        this.a.getClass();
        pgc pgcVarA = pgc.a(0.0f, 0.0f, fB, dh4.b(r1));
        pgcVarA.h = true;
        y66Var.n(pgcVarA);
        this.A0.setOnClickListener(this);
        this.B0.setAttachClickListener(this);
    }

    public mn8 getMediaView() {
        return this.B0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.B0.getVisibility();
        callOnClick();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View.MeasureSpec.getSize(i);
        throw null;
    }

    public void setEmbeddedPlayer(boolean z) {
        this.B0.setEmbeddedPlayer(z);
    }

    public void setMatchHeaderWidthToParentWidth(boolean z) {
        if (this.D0 == z) {
            return;
        }
        this.D0 = z;
        this.b.setLayoutParams(new FrameLayout.LayoutParams(z ? -1 : -2, -2));
        this.y0.setLayoutParams(new LinearLayout.LayoutParams(z ? -1 : -2, -2));
        this.o.setLayoutParams(new LinearLayout.LayoutParams(z ? -1 : -2, -2));
    }

    public void setMediaClickListener(sad sadVar) {
    }

    public void setPipRequestListener(ln8 ln8Var) {
        this.B0.setPipRequestListener(ln8Var);
    }
}
