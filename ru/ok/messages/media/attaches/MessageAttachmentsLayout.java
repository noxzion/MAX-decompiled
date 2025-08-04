package ru.ok.messages.media.attaches;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.a24;
import defpackage.eu5;
import defpackage.jlc;
import defpackage.k93;
import defpackage.mmb;
import defpackage.mn8;
import defpackage.o2a;
import defpackage.tic;
import defpackage.uy;
import defpackage.vl;
import defpackage.wk0;
import defpackage.y66;
import defpackage.yqb;
import defpackage.zg4;

/* loaded from: classes2.dex */
public class MessageAttachmentsLayout extends ViewGroup {
    public final mn8 a;
    public final SimpleDraweeView b;
    public final uy c;
    public final k93 o;

    static {
        vl.o.getResources().getDimension(mmb.message_max_attach_width);
        vl.o.getResources().getDimension(mmb.message_min_attach_height);
    }

    public MessageAttachmentsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = vl.b();
        getContext();
        zg4.b();
        ((o2a) this.o).d();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        this.b = simpleDraweeView;
        ((y66) simpleDraweeView.getHierarchy()).h(jlc.g);
        this.c = new uy(this.b, null);
        this.o.a(10, 2);
        a24.Z(this.b, 1000L, new eu5(14, this));
        this.b.setOnLongClickListener(new wk0(3, this));
        addView(this.b, new FrameLayout.LayoutParams(-1, -1));
        mn8 mn8Var = new mn8(getContext());
        this.a = mn8Var;
        mn8Var.setId(yqb.view_message__view_attaches);
        addView(this.a);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public mn8 getView() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uy uyVar = this.c;
        if (uyVar != null) {
            uyVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uy uyVar = this.c;
        if (uyVar != null) {
            tic.b(uyVar.t);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, i2);
        setMeasuredDimension(this.a.getMeasuredWidth(), this.a.getMeasuredHeight());
    }
}
