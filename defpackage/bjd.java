package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class bjd extends vf8 implements xid, h9f {
    public final m3f G0;
    public final sxa H0;
    public final ry7 I0;
    public boolean J0;
    public final OneMeDraweeView K0;
    public final t97 L0;
    public final c2f M0;
    public final t97 N0;
    public final int O0;
    public final int P0;
    public q40 Q0;
    public g37 R0;

    public bjd(Context context) {
        m3f m3fVar = new m3f();
        super(context);
        this.G0 = m3fVar;
        sxa sxaVar = new sxa(context);
        this.H0 = sxaVar;
        ry7 ry7Var = new ry7(context);
        ry7Var.setUseMaxDimensionsOnMeasure(true);
        ry7Var.setOverlayDrawable(sxaVar);
        this.I0 = ry7Var;
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        this.K0 = oneMeDraweeView;
        this.L0 = ez3.O(3, new shd(context, 5));
        c2f c2fVar = new c2f(context);
        c2fVar.setDrawableEnabled(false);
        c2fVar.setBackgroundEnabled(true);
        this.M0 = c2fVar;
        this.N0 = ez3.O(3, new shd(context, 6));
        float f = 4;
        this.O0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.P0 = a24.X(f * dh4.c().getDisplayMetrics().density);
        m3fVar.b = this;
        addView(oneMeDraweeView, new ViewGroup.LayoutParams(-1, -2));
        addView(ry7Var, new ViewGroup.LayoutParams(-1, -1));
        addView(c2fVar, new ViewGroup.LayoutParams(-2, -2));
        setTransitionGroup(true);
        oneMeDraweeView.setupNewController(true);
    }

    private final qo0 getBlurPostProcessor() {
        return (qo0) this.L0.getValue();
    }

    private final c2f getTransferStatusView() {
        return (c2f) this.N0.getValue();
    }

    public static final void x(bjd bjdVar, ez ezVar) {
        wid widVar = (wid) bjdVar.getModel();
        if (hhd.f(widVar != null ? Long.valueOf(widVar.a) : null, ezVar != null ? Long.valueOf(ezVar.a()) : null)) {
            if (!(ezVar instanceof az) && !(ezVar instanceof dz)) {
                t97 t97Var = bjdVar.N0;
                if (t97Var.a()) {
                    ((c2f) t97Var.getValue()).setVisibility(8);
                    return;
                }
                return;
            }
            jjd.e(bjdVar, bjdVar.getTransferStatusView(), new ViewGroup.LayoutParams(-2, -2));
            bjdVar.getTransferStatusView().setVisibility(0);
            c2f transferStatusView = bjdVar.getTransferStatusView();
            CharSequence charSequenceA = ezVar.b().a(bjdVar.getContext());
            if (charSequenceA == null) {
                charSequenceA = "";
            }
            transferStatusView.setContent(charSequenceA);
        }
    }

    @Override // defpackage.f78
    public final int b(int i, int i2) {
        ry7 ry7Var = this.I0;
        boolean zR = ry7Var.r();
        OneMeDraweeView oneMeDraweeView = this.K0;
        int measuredHeight = zR ? ((oneMeDraweeView.getMeasuredHeight() - ry7Var.getMeasuredHeight()) / 2) + i2 : i2;
        int measuredWidth = (!this.J0 || ry7Var.r()) ? i : (getMeasuredWidth() - ry7Var.getMeasuredWidth()) / 2;
        if (this.J0) {
            n1g.D(oneMeDraweeView, i, i2, 0, 12);
        }
        n1g.D(ry7Var, measuredWidth, measuredHeight, 0, 12);
        m3f m3fVar = this.G0;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.T(measuredWidth, measuredHeight);
        }
        t97 t97Var = this.N0;
        boolean zA = t97Var.a();
        int i3 = this.O0;
        int i4 = this.P0;
        if (zA) {
            n1g.D((c2f) t97Var.getValue(), measuredWidth + i4, ry7Var.getTop() + i3, 0, 12);
        }
        int measuredHeight2 = ry7Var.getMeasuredHeight() + i2;
        c2f c2fVar = this.M0;
        n1g.D(c2fVar, i + i4, (measuredHeight2 - c2fVar.getMeasuredHeight()) - i3, 0, 12);
        return this.J0 ? oneMeDraweeView.getMeasuredHeight() : ry7Var.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        OneMeDraweeView oneMeDraweeView = this.K0;
        if (view == oneMeDraweeView && !this.J0) {
            return false;
        }
        if (view != this.I0 && view != oneMeDraweeView && view != this.G0.R()) {
            return super.drawChild(canvas, view, j);
        }
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = 2;
        float f2 = (measuredWidth - ((dh4.c().getDisplayMetrics().density * 1.0f) * f)) / measuredWidth;
        float f3 = (measuredHeight - ((1.0f * dh4.c().getDisplayMetrics().density) * f)) / measuredHeight;
        Matrix matrixA = b28.a();
        matrixA.reset();
        matrixA.setScale(f2, f3, measuredWidth / 2.0f, measuredHeight / 2.0f);
        Path pathB = b28.b();
        pathB.reset();
        pathB.set(((on8) getBackground()).a());
        pathB.transform(b28.a());
        Path pathB2 = b28.b();
        int iSave = canvas.save();
        canvas.clipPath(pathB2);
        try {
            super.drawChild(canvas, view, j);
            canvas.restoreToCount(iSave);
            return true;
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // defpackage.h9f
    public View getPreviewView() {
        return this.I0;
    }

    @Override // defpackage.vfe, defpackage.ho8
    public final boolean h(MotionEvent motionEvent) {
        return mcf.c(this.I0, this).contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    @Override // defpackage.h9f
    public final boolean j() {
        return this.G0.j();
    }

    @Override // defpackage.h9f
    public final boolean m() {
        return ek8.L((t97) this.G0.c);
    }

    @Override // defpackage.h9f
    public final void o(b9f b9fVar, rz rzVar, long j, boolean z, boolean z2) {
        this.G0.o(b9fVar, rzVar, j, z, true);
    }

    @Override // defpackage.h9f
    public final boolean r() {
        return this.G0.r();
    }

    @Override // defpackage.f78
    public final long s(int i, int i2, int i3, int i4) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        c2f c2fVar = this.M0;
        c2fVar.measure(iMakeMeasureSpec, i4);
        t97 t97Var = this.N0;
        if (t97Var.a()) {
            ((c2f) t97Var.getValue()).measure(i3, i4);
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        ry7 ry7Var = this.I0;
        ry7Var.measure(iMakeMeasureSpec2, i4);
        m3f m3fVar = this.G0;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.U(View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
        }
        int blurOffset = ry7Var.getBlurOffset();
        OneMeDraweeView oneMeDraweeView = this.K0;
        if (blurOffset == 0) {
            boolean z = ry7Var.getMeasuredWidth() < i;
            this.J0 = z;
            if (z) {
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
            }
        } else {
            if (ry7Var.I0 > 0) {
                this.J0 = true;
                int blurOffset2 = (ry7Var.getBlurOffset() * 2) + ry7Var.getMeasuredWidth();
                if (i < blurOffset2) {
                    i = blurOffset2;
                }
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
            } else if (ry7Var.r()) {
                this.J0 = true;
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec((ry7Var.getBlurOffset() * 2) + ry7Var.getMeasuredHeight(), 1073741824));
            } else {
                this.J0 = false;
            }
        }
        return az6.a(Math.max(this.J0 ? oneMeDraweeView.getMeasuredWidth() : ry7Var.getMeasuredWidth(), Math.max(ek8.D(t97Var), c2fVar.getMeasuredWidth() + getDate$message_list_release().getMeasuredWidth())), Math.max(this.J0 ? oneMeDraweeView.getMeasuredHeight() : ry7Var.getMeasuredHeight(), Math.max(getDate$message_list_release().getMeasuredHeight(), ek8.C(t97Var))));
    }

    @Override // defpackage.h9f
    public void setVideoClickListener(i26 i26Var) {
        this.G0.o = i26Var;
    }

    @Override // defpackage.h9f
    public void setVideoLongClickListener(i26 i26Var) {
        this.G0.X = i26Var;
    }

    @Override // defpackage.h9f
    public final void t() {
        this.G0.t();
    }

    @Override // defpackage.f78
    public final void u(sy7 sy7Var) {
        wid widVar = (wid) sy7Var;
        q1f q1fVar = widVar.c;
        this.I0.setImageAttach(new tp6(0L, q1fVar.b, q1fVar.c, q1fVar.d, false, q1fVar.e, q1fVar.h, q1fVar.i, false, null, null, 3328));
        OneMeDraweeView oneMeDraweeView = this.K0;
        ur6 ur6VarD = ur6.d(q1fVar.b);
        ur6VarD.d = q1fVar.i;
        ur6VarD.l = getBlurPostProcessor();
        oneMeDraweeView.o(ur6VarD.a(), null);
        ((y66) oneMeDraweeView.getHierarchy()).h(jlc.g);
        long jE = zp4.e(q1fVar.f);
        String[] strArr = dhe.b;
        this.M0.setContent(d8.a(jE));
        zqd zqdVar = widVar.d;
        if ((zqdVar.getValue() instanceof az) || (zqdVar.getValue() instanceof dz)) {
            return;
        }
        t97 t97Var = this.N0;
        if (t97Var.a()) {
            ((c2f) t97Var.getValue()).setVisibility(8);
        }
    }
}
