package ru.ok.messages.media.attaches;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import defpackage.a06;
import defpackage.a10;
import defpackage.at7;
import defpackage.byc;
import defpackage.cz0;
import defpackage.e13;
import defpackage.ete;
import defpackage.fr6;
import defpackage.g10;
import defpackage.i22;
import defpackage.j0d;
import defpackage.jlc;
import defpackage.k0;
import defpackage.k93;
import defpackage.kd9;
import defpackage.knc;
import defpackage.lhd;
import defpackage.luf;
import defpackage.mbe;
import defpackage.md4;
import defpackage.nbe;
import defpackage.o10;
import defpackage.o2a;
import defpackage.oq6;
import defpackage.pv0;
import defpackage.sz;
import defpackage.tic;
import defpackage.to8;
import defpackage.tr6;
import defpackage.ty;
import defpackage.tz;
import defpackage.u10;
import defpackage.udd;
import defpackage.uy;
import defpackage.uz;
import defpackage.v06;
import defpackage.vl;
import defpackage.vo8;
import defpackage.xhd;
import defpackage.xm8;
import defpackage.xs7;
import defpackage.z03;
import defpackage.z66;
import java.util.Collections;
import one.me.sdk.zoom.ZoomableDraweeView;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;

/* loaded from: classes2.dex */
public class AttachPhotoView extends ZoomableDraweeView implements ty {
    public static final /* synthetic */ int Y0 = 0;
    public final k93 K0;
    public final GestureDetector L0;
    public uz M0;
    public final uy N0;
    public xm8 O0;
    public o10 P0;
    public boolean Q0;
    public boolean R0;
    public boolean S0;
    public tr6 T0;
    public boolean U0;
    public i22 V0;
    public byc W0;
    public final lhd X0;

    public AttachPhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.K0 = vl.b();
        GestureDetector gestureDetector = new GestureDetector(context, new tz(0, this));
        this.L0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        z66 z66Var = new z66(getResources());
        z66Var.l = jlc.j;
        z66Var.b = 0;
        setHierarchy(z66Var.a());
        this.N0 = new uy(this, this);
        this.X0 = new lhd(26, (knc) ((o2a) this.K0).getAccessor().c(knc.class));
    }

    private Animatable getAnimatable() {
        if (getController() != null) {
            return ((k0) getController()).c();
        }
        return null;
    }

    @Override // defpackage.ty
    public final void a(o10 o10Var) {
        s(g10.b);
    }

    @Override // defpackage.ty
    public final void b(o10 o10Var) {
        v06 v06VarS1;
        if (this.U0) {
            to8 to8VarL = ((o2a) this.K0).l();
            vo8 vo8Var = this.O0.a;
            to8VarL.getClass();
            to8VarL.t(vo8Var, o10Var.q, new cz0());
            return;
        }
        if (TextUtils.isEmpty(o10Var.b.x0) || !TextUtils.isEmpty(o10Var.r) || getAnimatable() != null) {
            if (getAnimatable() == null) {
                setController(this.N0.c(getController(), true, false, false).a());
                uz uzVar = this.M0;
                if (uzVar != null) {
                    ((FrgAttachPhoto) uzVar).F1(false);
                }
            } else if (getAnimatable().isRunning()) {
                getAnimatable().stop();
            } else {
                getAnimatable().start();
            }
            invalidate();
            return;
        }
        uz uzVar2 = this.M0;
        if (uzVar2 != null) {
            FrgAttachPhoto frgAttachPhoto = (FrgAttachPhoto) uzVar2;
            kd9 kd9Var = frgAttachPhoto.O1;
            if (kd9Var != null && kd9Var.a() && (v06VarS1 = frgAttachPhoto.s1()) != null) {
                ((ActAttachesView) v06VarS1).e();
            }
            frgAttachPhoto.G1(true);
        }
    }

    @Override // defpackage.ty
    public final void c(o10 o10Var) {
        if (o10Var.n.e()) {
            setController(this.N0.c(getController(), true, false, ete.T(o10Var, this.O0)).a());
        } else {
            s(g10.a);
        }
    }

    @Override // defpackage.ty
    public final void d(o10 o10Var) {
    }

    @Override // defpackage.ty
    public final void e(o10 o10Var, xm8 xm8Var) {
        uz uzVar = this.M0;
        if (uzVar != null) {
            FrgAttachPhoto frgAttachPhoto = (FrgAttachPhoto) uzVar;
            luf lufVarU = frgAttachPhoto.u1.u();
            vo8 vo8Var = frgAttachPhoto.G1.a;
            long j = vo8Var.x0;
            xhd xhdVar = md4.o;
            lufVarU.a(new j0d(j, Collections.singletonList(Long.valueOf(vo8Var.b)), null, true, vo8Var.Y0));
        }
    }

    @Override // defpackage.ty
    public final boolean k(o10 o10Var) {
        return getAnimatable() != null && getAnimatable().isRunning();
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView
    public final void n(Throwable th) {
        super.n(th);
        udd.s("ru.ok.messages.media.attaches.AttachPhotoView", "Set photo attach failed, messageId " + this.O0.a.b, th);
        if (th instanceof NullPointerException) {
            return;
        }
        s(g10.o);
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView
    public final void o(oq6 oq6Var) {
        boolean zN0;
        super.o(oq6Var);
        if (oq6Var instanceof z03) {
            xs7.f((z03) oq6Var, this.P0);
        }
        if (ete.G(this.P0)) {
            return;
        }
        if (!this.P0.f() || TextUtils.isEmpty(this.P0.b.x0)) {
            fr6 fr6VarU = a06.u();
            tr6 tr6Var = this.T0;
            if (tr6Var == null) {
                fr6VarU.getClass();
                zN0 = false;
            } else {
                e13 e13Var = fr6VarU.f.get(fr6VarU.h.l(tr6Var, null));
                try {
                    zN0 = e13.n0(e13Var);
                } finally {
                    e13.S(e13Var);
                }
            }
            if (!zN0 || this.P0.n.c()) {
                return;
            }
            s(g10.c);
            if (((o2a) this.K0).n().c.g.getBoolean("app.media.save.to.gallery", false)) {
                sz szVar = new sz(this, 0, oq6Var);
                pv0 pv0Var = new pv0(23);
                mbe mbeVarQ = ((o2a) this.K0).q();
                mbeVarQ.getClass();
                tic.a(szVar, ((nbe) mbeVarQ).a(), null, pv0Var, null);
            }
        }
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uy uyVar = this.N0;
        if (uyVar != null) {
            uyVar.i();
        }
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uy uyVar = this.N0;
        if (uyVar != null) {
            tic.b(uyVar.t);
        }
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        byc bycVar;
        getDrawable().setBounds(0, 0, getWidth(), getHeight());
        super.onDraw(canvas);
        if (!this.P0.n.c()) {
            this.N0.b(canvas, getDrawable().getBounds(), this.U0);
        }
        if (!this.U0 || (bycVar = this.W0) == null) {
            return;
        }
        bycVar.draw(canvas);
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        o10 o10Var;
        boolean zJ = ete.J(this.P0);
        if (!this.Q0 || (!this.P0.f() && !zJ)) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size <= 0 || size2 <= 0 || (o10Var = this.P0) == null) {
            super.onMeasure(i, i2);
            return;
        }
        a10 a10Var = zJ ? o10Var.j.d.b : o10Var.b;
        int[] iArrS = at7.s(size, size2, a10Var.c, a10Var.o);
        setMeasuredDimension(iArrS[0], iArrS[1]);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        byc bycVar = this.W0;
        if (bycVar != null) {
            bycVar.setBounds(0, 0, i, i2);
        }
    }

    @Override // one.me.sdk.zoom.ZoomableDraweeView, defpackage.on4, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.L0;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        if (!this.P0.n.c()) {
            return true;
        }
        if (this.P0.f() && this.P0.b.X) {
            return true;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(defpackage.o10 r8, defpackage.xm8 r9) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.attaches.AttachPhotoView.r(o10, xm8):void");
    }

    public final void s(g10 g10Var) {
        xm8 xm8VarU = ((o2a) this.K0).l().u(this.O0.a, this.P0.q, g10Var);
        this.O0 = xm8VarU;
        uz uzVar = this.M0;
        int i = 0;
        if (uzVar != null) {
            FrgAttachPhoto frgAttachPhoto = (FrgAttachPhoto) uzVar;
            if (frgAttachPhoto.s1() != null) {
                ((ActAttachesView) frgAttachPhoto.s1()).m0(xm8VarU);
            }
            frgAttachPhoto.G1 = xm8VarU;
            int i2 = 0;
            while (true) {
                if (i2 >= frgAttachPhoto.G1.a.D0.v()) {
                    break;
                }
                if (frgAttachPhoto.G1.a.D0.u(i2).q.equals(frgAttachPhoto.H1.q)) {
                    frgAttachPhoto.H1 = frgAttachPhoto.G1.a.D0.u(i2);
                    break;
                }
                i2++;
            }
        }
        while (true) {
            if (i >= this.O0.a.D0.v()) {
                i = -1;
                break;
            } else if (this.O0.a.D0.u(i).q.equals(this.P0.q)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            r(this.O0.a.D0.u(i), this.O0);
        }
    }

    public void setListener(uz uzVar) {
        this.M0 = uzVar;
    }

    public void setWrapContentMeasure(boolean z) {
        o10 o10Var;
        this.Q0 = z;
        boolean zJ = ete.J(this.P0);
        if (getMeasuredWidth() <= 0 || getMeasuredHeight() <= 0 || (o10Var = this.P0) == null || !(o10Var.f() || zJ)) {
            requestLayout();
            return;
        }
        a10 a10Var = zJ ? this.P0.j.d.b : this.P0.b;
        int[] iArrS = at7.s(getMeasuredWidth(), getMeasuredHeight(), a10Var.c, a10Var.o);
        int i = iArrS[0] / 2;
        int i2 = iArrS[1] / 2;
        layout((getMeasuredWidth() / 2) - i, (getMeasuredHeight() / 2) - i2, (getMeasuredWidth() / 2) + i, (getMeasuredHeight() / 2) + i2);
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable instanceof u10) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
