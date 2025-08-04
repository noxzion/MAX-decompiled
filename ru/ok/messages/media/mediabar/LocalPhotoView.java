package ru.ok.messages.media.mediabar;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import defpackage.jlc;
import defpackage.ql7;
import defpackage.tz;
import defpackage.z66;
import one.me.sdk.zoom.ZoomableDraweeView;

/* loaded from: classes2.dex */
public class LocalPhotoView extends ZoomableDraweeView {
    public static final /* synthetic */ int M0 = 0;
    public final GestureDetector K0;
    public ql7 L0;

    public LocalPhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        GestureDetector gestureDetector = new GestureDetector(context, new tz(12, this));
        this.K0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        z66 z66Var = new z66(getResources());
        z66Var.l = jlc.j;
        z66Var.b = 0;
        setHierarchy(z66Var.a());
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        getDrawable().setBounds(0, 0, getWidth(), getHeight());
        super.onDraw(canvas);
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, defpackage.on4, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.K0.onTouchEvent(motionEvent);
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setListener(ql7 ql7Var) {
        this.L0 = ql7Var;
    }
}
