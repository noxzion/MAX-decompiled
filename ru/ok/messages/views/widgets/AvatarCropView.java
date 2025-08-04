package ru.ok.messages.views.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import defpackage.gc0;
import defpackage.j1c;
import defpackage.k18;
import defpackage.km4;
import defpackage.kw3;
import defpackage.o2a;
import defpackage.oq6;
import defpackage.vl;
import defpackage.xhc;
import defpackage.yzc;
import defpackage.zg4;
import one.me.sdk.zoom.ZoomableDraweeView;
import ru.ok.messages.views.ActAvatarCrop;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public class AvatarCropView extends ZoomableDraweeView {
    public final int K0;
    public final int L0;
    public final int M0;
    public final int N0;
    public final Path O0;
    public final Paint P0;
    public final Paint Q0;
    public final Rect R0;
    public int S0;
    public int T0;
    public gc0 U0;

    public AvatarCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.T0 = 0;
        getContext();
        zg4 zg4VarB = zg4.b();
        int i = zg4VarB.n;
        this.K0 = i;
        this.L0 = zg4VarB.D;
        this.M0 = i;
        this.N0 = zg4VarB.A;
        yzc yzcVar = ((o2a) vl.b()).n().b;
        yzcVar.getClass();
        setZoomableController(new kw3(new j1c(new k18()), (int) yzcVar.o(PmsKey.f77minimagesidesize, 64)));
        this.O0 = new Path();
        this.R0 = new Rect();
        Paint paint = new Paint();
        this.P0 = paint;
        paint.setColor(km4.y0.r(this).b().d);
        this.P0.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.Q0 = paint2;
        paint2.setColor(getResources().getColor(xhc.f));
        this.Q0.setStyle(Paint.Style.STROKE);
        this.Q0.setAntiAlias(true);
        this.Q0.setStrokeWidth(zg4VarB.a);
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, defpackage.awf
    public final void f(Matrix matrix) {
        super.f(matrix);
        ((ActAvatarCrop) this.U0).c1.setVisibility(0);
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView
    public final void o(oq6 oq6Var) {
        super.o(oq6Var);
        this.S0 = oq6Var.getWidth();
        ((kw3) getZoomableController()).e();
        if (this.T0 == 0) {
            ((kw3) getZoomableController()).d(this.S0);
        }
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.clipPath(this.O0, Region.Op.DIFFERENCE);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.P0);
        canvas.restore();
        if (this.T0 != 1) {
            canvas.drawCircle(this.R0.centerX(), this.R0.centerY(), this.R0.width() / 2, this.Q0);
            return;
        }
        canvas.drawRect((getMeasuredWidth() / 2) - (this.R0.width() / 2), (getMeasuredHeight() / 2) - (this.R0.height() / 2), (this.R0.width() / 2) + (getMeasuredWidth() / 2), (this.R0.height() / 2) + (getMeasuredHeight() / 2), this.Q0);
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ((kw3) getZoomableController()).e();
        if (this.S0 <= 0 || this.T0 != 0) {
            return;
        }
        ((kw3) getZoomableController()).d(this.S0);
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMin;
        int measuredHeight;
        super.onMeasure(i, i2);
        if (this.T0 == 1) {
            iMin = getMeasuredWidth() - (this.M0 * 2);
            measuredHeight = getMeasuredHeight() - (this.N0 * 2);
        } else {
            iMin = Math.min(getMeasuredWidth() - (this.K0 * 2), getMeasuredHeight() - (this.L0 * 2));
            measuredHeight = iMin;
        }
        this.O0.reset();
        if (this.T0 == 1) {
            int i3 = iMin / 2;
            int i4 = measuredHeight / 2;
            this.O0.addRect((getMeasuredWidth() / 2) - i3, (getMeasuredHeight() / 2) - i4, (getMeasuredWidth() / 2) + i3, (getMeasuredHeight() / 2) + i4, Path.Direction.CCW);
        } else {
            this.O0.addCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, iMin / 2, Path.Direction.CCW);
        }
        int i5 = iMin / 2;
        int i6 = measuredHeight / 2;
        this.R0.set((getMeasuredWidth() / 2) - i5, (getMeasuredHeight() / 2) - i6, (getMeasuredWidth() / 2) + i5, (getMeasuredHeight() / 2) + i6);
        ((kw3) getZoomableController()).m = this.R0;
    }

    public void setMode(int i) {
        this.T0 = i;
        if (i == 1) {
            this.Q0.setAlpha(255);
            ((kw3) getZoomableController()).o = false;
        } else {
            this.Q0.setAlpha(50);
            ((kw3) getZoomableController()).o = true;
        }
    }

    public void setTransformChangeListener(gc0 gc0Var) {
        this.U0 = gc0Var;
    }
}
