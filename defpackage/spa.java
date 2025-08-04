package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import one.me.sdk.zoom.ZoomableDraweeView;

/* loaded from: classes.dex */
public final class spa extends ZoomableDraweeView {
    public final String K0;
    public final GestureDetector L0;
    public rpa M0;
    public tp6 N0;
    public boolean O0;

    public spa(Context context) {
        super(context);
        this.K0 = spa.class.getName();
        GestureDetector gestureDetector = new GestureDetector(context, new tz(15, this));
        this.L0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        z66 z66Var = new z66(getResources());
        z66Var.l = jlc.j;
        z66Var.b = 0;
        setHierarchy(z66Var.a());
    }

    private final ywa getControllerBuilder() {
        ywa ywaVar = a06.a.get();
        tp6 tp6Var = this.N0;
        boolean z = false;
        if (tp6Var != null && tp6Var.e) {
            z = true;
        }
        ywaVar.j = z;
        Uri uri = tp6Var != null ? tp6Var.b : null;
        if (uri != null) {
            ywaVar.e = ur6.d(uri).a();
        } else {
            ywaVar.e = null;
        }
        ywaVar.k = true;
        ywaVar.l = getController();
        return ywaVar;
    }

    public final boolean getFailure() {
        return this.O0;
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView
    public final void n(Throwable th) {
        super.n(th);
        this.O0 = true;
        udd.s(this.K0, "Set photo attach failed", th);
        rpa rpaVar = this.M0;
        if (rpaVar != null) {
            rpaVar.p();
        }
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView
    public final void o(oq6 oq6Var) {
        super.o(oq6Var);
        this.O0 = false;
        rpa rpaVar = this.M0;
        if (rpaVar != null) {
            rpaVar.g();
        }
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        getDrawable().setBounds(0, 0, getWidth(), getHeight());
        super.onDraw(canvas);
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, defpackage.on4, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.L0.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public final void r(tp6 tp6Var, boolean z) {
        boolean z2 = !tp6Var.equals(this.N0) || z;
        this.N0 = tp6Var;
        this.O0 = false;
        if (z2) {
            ywa controllerBuilder = getControllerBuilder();
            Uri uri = tp6Var.g;
            if (uri != null) {
                controllerBuilder.f = ur6.d(uri).a();
            }
            setController(controllerBuilder.a());
        }
    }

    public final void setListener(rpa rpaVar) {
        this.M0 = rpaVar;
    }
}
