package one.me.sdk.zoom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import defpackage.a76;
import defpackage.awf;
import defpackage.bs3;
import defpackage.bwf;
import defpackage.cwf;
import defpackage.dwf;
import defpackage.e07;
import defpackage.ek8;
import defpackage.gn4;
import defpackage.j0;
import defpackage.j1c;
import defpackage.k0;
import defpackage.k18;
import defpackage.m75;
import defpackage.o5;
import defpackage.oq6;
import defpackage.ow5;
import defpackage.tz;
import defpackage.uc4;
import defpackage.y66;
import defpackage.zbe;

/* loaded from: classes2.dex */
public class ZoomableDraweeView extends a76 implements awf {
    public static final /* synthetic */ int J0 = 0;
    public final RectF A0;
    public boolean B0;
    public GestureDetector C0;
    public dwf D0;
    public volatile zbe E0;
    public final Runnable F0;
    public final o5 G0;
    public gn4 H0;
    public bwf I0;
    public final RectF z0;

    public ZoomableDraweeView(Context context) {
        super(context);
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.E0 = null;
        this.F0 = new cwf(this, 0);
        this.G0 = new o5(5, this);
        this.I0 = new uc4(new j1c(new k18()));
        m();
    }

    @Override // defpackage.awf
    public void f(Matrix matrix) {
        m75.d(ZoomableDraweeView.class, Integer.valueOf(hashCode()), "onTransformChanged: view %x");
        if (this.H0 != null && e07.u(((uc4) this.I0).k) > 1.1f) {
            p(this.H0);
        }
        invalidate();
    }

    public bwf getZoomableController() {
        return this.I0;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        removeCallbacks(this.E0);
        this.E0 = new zbe(this, 25, drawable);
        ek8.T(this, this.E0);
    }

    public final void m() {
        ((uc4) this.I0).b = this;
        this.C0 = new GestureDetector(getContext(), new tz(18, this));
    }

    public void n(Throwable th) {
        m75.d(ZoomableDraweeView.class, Integer.valueOf(hashCode()), "onFinalImageSet: view %x");
        dwf dwfVar = this.D0;
        if (dwfVar != null) {
            dwfVar.e(th);
        }
        requestLayout();
        postInvalidate();
    }

    public void o(oq6 oq6Var) {
        m75.d(ZoomableDraweeView.class, Integer.valueOf(hashCode()), "onFinalImageSet: view %x");
        if (!((uc4) this.I0).c) {
            q();
            bwf bwfVar = this.I0;
            boolean z = this.B0;
            uc4 uc4Var = (uc4) bwfVar;
            uc4Var.c = z;
            if (!z) {
                uc4Var.reset();
            }
        }
        requestLayout();
        postInvalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int iSave = 0;
        boolean z = this.B0 && !((uc4) this.I0).k.isIdentity();
        if (z) {
            iSave = canvas.save();
            canvas.concat(((uc4) this.I0).k);
        }
        super.onDraw(canvas);
        if (z) {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m75.d(ZoomableDraweeView.class, Integer.valueOf(hashCode()), "onLayout: view %x");
        super.onLayout(z, i, i2, i3, i4);
        q();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
    @Override // defpackage.on4, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.sdk.zoom.ZoomableDraweeView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(gn4 gn4Var) {
        gn4 controller = getController();
        if (controller instanceof k0) {
            k0 k0Var = (k0) controller;
            o5 o5Var = this.G0;
            k0Var.getClass();
            o5Var.getClass();
            bs3 bs3Var = k0Var.f;
            if (bs3Var instanceof j0) {
                j0 j0Var = (j0) bs3Var;
                synchronized (j0Var) {
                    int iIndexOf = j0Var.a.indexOf(o5Var);
                    if (iIndexOf != -1) {
                        j0Var.a.set(iIndexOf, null);
                    }
                }
            } else if (bs3Var == o5Var) {
                k0Var.f = null;
            }
        }
        if (gn4Var instanceof k0) {
            ((k0) gn4Var).a(this.G0);
        }
        this.H0 = null;
        super.setController(gn4Var);
    }

    public final void q() {
        ow5 ow5Var = ((y66) getHierarchy()).f;
        Matrix matrix = ow5.o;
        ow5Var.n(matrix);
        Rect bounds = ow5Var.getBounds();
        RectF rectF = this.z0;
        rectF.set(bounds);
        matrix.mapRect(rectF);
        float width = getWidth();
        float height = getHeight();
        RectF rectF2 = this.A0;
        rectF2.set(0.0f, 0.0f, width, height);
        ((uc4) this.I0).h.set(rectF);
        ((uc4) this.I0).g.set(rectF2);
        m75.f(ZoomableDraweeView.class, "updateZoomableControllerBounds: view %x, view bounds: %s, image bounds: %s", Integer.valueOf(hashCode()), rectF2, rectF);
    }

    @Override // defpackage.on4
    public void setController(gn4 gn4Var) {
        p(null);
        uc4 uc4Var = (uc4) this.I0;
        uc4Var.c = false;
        uc4Var.reset();
        p(gn4Var);
    }

    public void setListener(dwf dwfVar) {
        this.D0 = dwfVar;
    }

    public void setZoomEnabled(boolean z) {
        this.B0 = z;
        bwf bwfVar = this.I0;
        if (bwfVar != null) {
            uc4 uc4Var = (uc4) bwfVar;
            uc4Var.c = z;
            if (z) {
                return;
            }
            uc4Var.reset();
        }
    }

    public void setZoomableController(bwf bwfVar) {
        bwfVar.getClass();
        ((uc4) this.I0).b = null;
        this.I0 = bwfVar;
        ((uc4) bwfVar).b = this;
    }

    public ZoomableDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.E0 = null;
        this.F0 = new cwf(this, 0);
        this.G0 = new o5(5, this);
        this.I0 = new uc4(new j1c(new k18()));
        m();
    }

    public ZoomableDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.E0 = null;
        this.F0 = new cwf(this, 0);
        this.G0 = new o5(5, this);
        this.I0 = new uc4(new j1c(new k18()));
        m();
    }
}
