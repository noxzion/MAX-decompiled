package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.view.ViewGroup;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class yq8 extends ViewGroup implements io2 {
    public static final /* synthetic */ k77[] G0;
    public int A0;
    public Layout B0;
    public final t97 C0;
    public final Paint D0;
    public final TextPaint E0;
    public final gi F0;
    public final yj a;
    public Layout b;
    public Layout c;
    public Layout o;
    public Layout w0;
    public final t97 x0;
    public Layout y0;
    public Layout z0;

    static {
        hc9 hc9Var = new hc9(yq8.class, "drawMode", "getDrawMode()Lone/me/messages/list/ui/view/delegates/views/MessageLinkView$Mode;");
        m7c.a.getClass();
        G0 = new k77[]{hc9Var};
    }

    public yq8(Context context) {
        super(context);
        this.a = new yj(this);
        this.x0 = ez3.O(3, new cc3(context, 17));
        this.C0 = ez3.O(3, new cc3(context, 18));
        Paint paint = new Paint();
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(dh4.c().getDisplayMetrics().density * 2.0f);
        this.D0 = paint;
        TextPaint textPaint = new TextPaint();
        jp2.c.a(textPaint, context.getResources().getDisplayMetrics(), yq4.b);
        this.E0 = textPaint;
        this.F0 = new gi(2, this);
    }

    private final mz9 getAvatarView() {
        return (mz9) this.x0.getValue();
    }

    private final wq8 getDrawMode() {
        k77 k77Var = G0[0];
        return (wq8) this.a.b;
    }

    private final OneMeDraweeView getImageView() {
        return (OneMeDraweeView) this.C0.getValue();
    }

    private final void setDrawMode(wq8 wq8Var) {
        this.a.o1(this, G0[0], wq8Var);
    }

    @Override // defpackage.io2
    public final void a(dr0 dr0Var) {
        TextPaint paint;
        TextPaint paint2;
        TextPaint paint3;
        TextPaint paint4;
        TextPaint paint5;
        TextPaint paint6;
        TextPaint paint7;
        this.D0.setColor(dr0Var.d.a);
        Layout layout = this.b;
        gr0 gr0Var = dr0Var.b;
        if (layout != null && (paint7 = layout.getPaint()) != null) {
            paint7.setColor(gr0Var.h);
        }
        Layout layout2 = this.c;
        if (layout2 != null && (paint6 = layout2.getPaint()) != null) {
            paint6.setColor(gr0Var.i);
        }
        Layout layout3 = this.c;
        if (layout3 != null) {
            CharSequence text = layout3.getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned != null) {
                Object[] spans = spanned.getSpans(0, layout3.getText().length(), Object.class);
                if (spans != null) {
                    for (Object obj : spans) {
                        io2 io2Var = obj instanceof io2 ? (io2) obj : null;
                        if (io2Var != null) {
                            io2Var.a(dr0Var);
                        }
                    }
                }
            }
        }
        Layout layout4 = this.w0;
        if (layout4 != null && (paint5 = layout4.getPaint()) != null) {
            paint5.setColor(gr0Var.i);
        }
        Layout layout5 = this.o;
        if (layout5 != null && (paint4 = layout5.getPaint()) != null) {
            paint4.setColor(gr0Var.i);
        }
        Layout layout6 = this.y0;
        if (layout6 != null && (paint3 = layout6.getPaint()) != null) {
            paint3.setColor(gr0Var.i);
        }
        Layout layout7 = this.z0;
        if (layout7 != null && (paint2 = layout7.getPaint()) != null) {
            paint2.setColor(gr0Var.i);
        }
        Layout layout8 = this.B0;
        if (layout8 != null && (paint = layout8.getPaint()) != null) {
            paint.setColor(gr0Var.i);
        }
        invalidate();
    }

    public final void b(Canvas canvas, float f) {
        if (this.A0 > 1) {
            float f2 = 11;
            float fX = f + a24.X(dh4.c().getDisplayMetrics().density * f2);
            float bottom = getImageView().getBottom() - a24.X(f2 * dh4.c().getDisplayMetrics().density);
            TextPaint textPaint = this.E0;
            s59 s59Var = km4.y0;
            textPaint.setColor(s59Var.r(this).b().d);
            canvas.drawCircle(fX, bottom, a24.X(9 * dh4.c().getDisplayMetrics().density), textPaint);
            textPaint.setColor(s59Var.r(this).a().o().b.a);
            float f3 = 2;
            canvas.drawText(String.valueOf(this.A0), fX - (textPaint.measureText(String.valueOf(this.A0)) / f3), bottom - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
    }

    public final void c(Canvas canvas) {
        boolean zW = xy6.w(this);
        Paint paint = this.D0;
        float measuredWidth = zW ? getMeasuredWidth() - (paint.getStrokeWidth() / 2) : paint.getStrokeWidth() / 2;
        int iSave = canvas.save();
        try {
            canvas.drawLine(measuredWidth, dh4.c().getDisplayMetrics().density * 2.0f, measuredWidth, getMeasuredHeight() - (dh4.c().getDisplayMetrics().density * 2.0f), paint);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final void d(oq8 oq8Var) {
        jjd.f(this, getImageView(), -1);
        OneMeDraweeView imageView = getImageView();
        String str = oq8Var.a;
        imageView.setVisibility((str == null || str.length() == 0) ^ true ? 0 : 8);
        OneMeDraweeView imageView2 = getImageView();
        String str2 = oq8Var.a;
        tr6 tr6VarB = str2 != null ? tr6.b(str2) : null;
        Uri uri = oq8Var.d;
        imageView2.o(tr6VarB, uri != null ? tr6.a(uri) : null);
        this.A0 = oq8Var.b;
        this.B0 = oq8Var.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float strokeWidth;
        int iSave;
        super.dispatchDraw(canvas);
        wq8 drawMode = getDrawMode();
        wq8 wq8Var = wq8.Y;
        Paint paint = this.D0;
        float fC = 0.0f;
        if (drawMode == wq8Var || getDrawMode() == wq8.c) {
            strokeWidth = 0.0f;
        } else {
            c(canvas);
            strokeWidth = paint.getStrokeWidth() + a24.X(6 * dh4.c().getDisplayMetrics().density) + 0.0f;
            float fX = a24.X(2 * dh4.c().getDisplayMetrics().density) + 0.0f;
            iSave = canvas.save();
            canvas.translate(strokeWidth, fX);
            try {
                Layout layout = this.b;
                if (layout != null) {
                    layout.draw(canvas);
                }
                canvas.restoreToCount(iSave);
                fC = wx3.m(this.b) + fX;
            } finally {
            }
        }
        int iOrdinal = getDrawMode().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                float fX2 = fC + a24.X(2 * dh4.c().getDisplayMetrics().density);
                float fC2 = strokeWidth + me4.c(6, dh4.c().getDisplayMetrics().density, a24.X(28 * dh4.c().getDisplayMetrics().density));
                iSave = canvas.save();
                canvas.translate(fC2, fX2);
                try {
                    Layout layout2 = this.o;
                    if (layout2 != null) {
                        layout2.draw(canvas);
                    }
                    canvas.restoreToCount(iSave);
                    iSave = canvas.save();
                    canvas.translate(fC2, fX2 + wx3.m(this.o));
                    try {
                        Layout layout3 = this.w0;
                        if (layout3 != null) {
                            layout3.draw(canvas);
                        }
                        return;
                    } finally {
                    }
                } finally {
                }
            }
            if (iOrdinal == 2) {
                c(canvas);
                float strokeWidth2 = paint.getStrokeWidth() + a24.X(6 * dh4.c().getDisplayMetrics().density) + strokeWidth;
                b(canvas, strokeWidth2);
                float fC3 = strokeWidth2 + me4.c(4, dh4.c().getDisplayMetrics().density, a24.X(40 * dh4.c().getDisplayMetrics().density));
                float fX3 = fC + (a24.X(dh4.c().getDisplayMetrics().density * r0) * 2);
                float measuredHeight = (((getMeasuredHeight() - fX3) / 2) - ((wx3.m(this.B0) + wx3.m(this.b)) / 2)) + fX3;
                iSave = canvas.save();
                canvas.translate(fC3, measuredHeight);
                try {
                    Layout layout4 = this.b;
                    if (layout4 != null) {
                        layout4.draw(canvas);
                    }
                    canvas.restoreToCount(iSave);
                    iSave = canvas.save();
                    canvas.translate(fC3, measuredHeight + wx3.m(this.b));
                    try {
                        Layout layout5 = this.B0;
                        if (layout5 != null) {
                            layout5.draw(canvas);
                        }
                        return;
                    } finally {
                    }
                } finally {
                }
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    if (iOrdinal != 5) {
                        return;
                    }
                    iSave = canvas.save();
                    canvas.translate(strokeWidth, fC);
                    try {
                        Layout layout6 = this.y0;
                        if (layout6 != null) {
                            layout6.draw(canvas);
                        }
                        canvas.restoreToCount(iSave);
                        iSave = canvas.save();
                        canvas.translate(strokeWidth, fC + me4.c(2, dh4.c().getDisplayMetrics().density, wx3.m(this.y0)));
                        try {
                            Layout layout7 = this.z0;
                            if (layout7 != null) {
                                layout7.draw(canvas);
                            }
                            return;
                        } finally {
                        }
                    } finally {
                    }
                }
                iSave = canvas.save();
                canvas.translate(strokeWidth, fC);
                try {
                    Layout layout8 = this.y0;
                    if (layout8 != null) {
                        layout8.draw(canvas);
                    }
                    canvas.restoreToCount(iSave);
                    b(canvas, strokeWidth);
                    float fC4 = strokeWidth + me4.c(4, dh4.c().getDisplayMetrics().density, getImageView().getMeasuredWidth());
                    float fM = fC + wx3.m(this.y0) + a24.X(6 * dh4.c().getDisplayMetrics().density);
                    iSave = canvas.save();
                    canvas.translate(fC4, fM);
                    try {
                        Layout layout9 = this.z0;
                        if (layout9 != null) {
                            layout9.draw(canvas);
                        }
                        canvas.restoreToCount(iSave);
                        iSave = canvas.save();
                        canvas.translate(fC4, fM + wx3.m(this.z0));
                        try {
                            Layout layout10 = this.B0;
                            if (layout10 != null) {
                                layout10.draw(canvas);
                            }
                            return;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
        }
        if (getDrawMode() == wq8.o) {
            iSave = canvas.save();
            canvas.translate(strokeWidth, fC);
            try {
                Layout layout11 = this.y0;
                if (layout11 != null) {
                    layout11.draw(canvas);
                }
                canvas.restoreToCount(iSave);
                float fC5 = fC + me4.c(2, dh4.c().getDisplayMetrics().density, wx3.m(this.y0));
                iSave = canvas.save();
                canvas.translate(strokeWidth, fC5);
                try {
                    Layout layout12 = this.z0;
                    if (layout12 != null) {
                        layout12.draw(canvas);
                    }
                    canvas.restoreToCount(iSave);
                    fC = fC5 + me4.c(6, dh4.c().getDisplayMetrics().density, wx3.m(this.z0));
                } finally {
                }
            } finally {
            }
        }
        iSave = canvas.save();
        canvas.translate(strokeWidth, fC);
        try {
            Layout layout13 = this.c;
            if (layout13 != null) {
                layout13.draw(canvas);
            }
        } finally {
        }
    }

    public final void f(Layout layout, nq8 nq8Var) {
        setDrawMode(wq8.b);
        this.b = layout;
        this.o = nq8Var.a;
        this.w0 = nq8Var.b;
        jjd.f(this, getAvatarView(), -1);
        getAvatarView().setVisibility(0);
        getAvatarView().setAvatarUrl(nq8Var.e);
        getAvatarView().g(new ub0(nq8Var.d, nq8Var.c), true);
    }

    public final void g(Layout layout, oq8 oq8Var, mq8 mq8Var) {
        setDrawMode(wq8.X);
        this.b = layout;
        d(oq8Var);
        this.y0 = mq8Var.b();
        this.z0 = mq8Var.a();
    }

    public final void h(Layout layout, oq8 oq8Var) {
        setDrawMode(wq8.c);
        this.b = layout;
        d(oq8Var);
    }

    public final void i(Layout layout, Layout layout2, mq8 mq8Var) {
        setDrawMode(wq8.o);
        this.b = layout;
        this.c = layout2;
        this.y0 = mq8Var.b();
        this.z0 = mq8Var.a();
    }

    public final void j(Layout layout, Layout layout2) {
        setDrawMode(wq8.a);
        this.b = layout;
        this.c = layout2;
        a24.c0(this, layout2, this.F0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Layout layout = this.c;
        if (layout != null) {
            a24.c0(this, layout, this.F0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Layout layout = this.c;
        if (layout != null) {
            a24.d0(layout, this.F0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iC = me4.c(6, dh4.c().getDisplayMetrics().density, (int) this.D0.getStrokeWidth());
        float f = 2;
        int iM = wx3.m(this.b) + a24.X(dh4.c().getDisplayMetrics().density * f);
        int iOrdinal = getDrawMode().ordinal();
        if (iOrdinal == 1) {
            n1g.D(getAvatarView(), iC, me4.c(f, dh4.c().getDisplayMetrics().density, iM), 0, 12);
        } else if (iOrdinal == 2) {
            n1g.D(getImageView(), iC, (getMeasuredHeight() / 2) - (getImageView().getMeasuredHeight() / 2), 0, 12);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            n1g.D(getImageView(), iC, wx3.m(this.y0) + iM, 0, 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0194  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq8.onMeasure(int, int):void");
    }

    public final void setSingleForward(mq8 mq8Var) {
        setDrawMode(wq8.Y);
        this.y0 = mq8Var.b();
        this.z0 = mq8Var.a();
    }
}
