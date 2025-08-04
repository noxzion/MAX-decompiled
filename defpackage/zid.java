package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class zid extends u78 implements xid, g9f, h9f {
    public final m3f A0;
    public final sxa B0;
    public final ry7 C0;
    public final OneMeDraweeView D0;
    public final t97 E0;
    public boolean F0;
    public final c2f G0;
    public final t97 H0;
    public q40 I0;
    public g37 J0;

    public zid(Context context) {
        m3f m3fVar = new m3f();
        super(context);
        this.A0 = m3fVar;
        sxa sxaVar = new sxa(context);
        this.B0 = sxaVar;
        ry7 ry7Var = new ry7(context);
        ry7Var.setUseMaxDimensionsOnMeasure(true);
        ry7Var.setIgnoreCropCriteria(true);
        ry7Var.setOverlayDrawable(sxaVar);
        this.C0 = ry7Var;
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        this.D0 = oneMeDraweeView;
        this.E0 = ez3.O(3, new shd(context, 3));
        c2f c2fVar = new c2f(context);
        c2fVar.setDrawableEnabled(false);
        c2fVar.setBackgroundEnabled(true);
        this.G0 = c2fVar;
        this.H0 = ez3.O(3, new shd(context, 4));
        m3fVar.b = this;
        addView(oneMeDraweeView, new ViewGroup.LayoutParams(-1, -2));
        addView(ry7Var, new ViewGroup.LayoutParams(-1, -1));
        addView(c2fVar, new ViewGroup.LayoutParams(-2, -2));
        oneMeDraweeView.setupNewController(true);
    }

    private final qo0 getBlurPostProcessor() {
        return (qo0) this.E0.getValue();
    }

    private final c2f getTransferStatusView() {
        return (c2f) this.H0.getValue();
    }

    public static final void v(zid zidVar, ez ezVar) {
        wid widVar = (wid) zidVar.getModel();
        if (hhd.f(widVar != null ? Long.valueOf(widVar.a) : null, ezVar != null ? Long.valueOf(ezVar.a()) : null)) {
            if (!(ezVar instanceof az) && !(ezVar instanceof dz)) {
                t97 t97Var = zidVar.H0;
                if (t97Var.a()) {
                    ((c2f) t97Var.getValue()).setVisibility(8);
                    return;
                }
                return;
            }
            jjd.e(zidVar, zidVar.getTransferStatusView(), new ViewGroup.LayoutParams(-2, -2));
            zidVar.getTransferStatusView().setVisibility(0);
            c2f transferStatusView = zidVar.getTransferStatusView();
            CharSequence charSequenceA = ezVar.b().a(zidVar.getContext());
            if (charSequenceA == null) {
                charSequenceA = "";
            }
            transferStatusView.setContent(charSequenceA);
        }
    }

    @Override // defpackage.f78
    public final int b(int i, int i2) {
        ry7 ry7Var = this.C0;
        boolean zR = ry7Var.r();
        OneMeDraweeView oneMeDraweeView = this.D0;
        int measuredHeight = zR ? ((oneMeDraweeView.getMeasuredHeight() - ry7Var.getMeasuredHeight()) / 2) + i2 : i2;
        int measuredWidth = (!this.F0 || ry7Var.r()) ? i : (getMeasuredWidth() - ry7Var.getMeasuredWidth()) / 2;
        if (this.F0) {
            n1g.D(oneMeDraweeView, i, i2, 0, 12);
        }
        n1g.D(ry7Var, measuredWidth, measuredHeight, 0, 12);
        m3f m3fVar = this.A0;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.T(measuredWidth, measuredHeight);
        }
        t97 t97Var = this.H0;
        if (t97Var.a()) {
            float f = 4;
            n1g.D((c2f) t97Var.getValue(), me4.c(f, dh4.c().getDisplayMetrics().density, measuredWidth), me4.c(f, dh4.c().getDisplayMetrics().density, ry7Var.getTop()), 0, 12);
        }
        float f2 = 4;
        int iC = me4.c(f2, dh4.c().getDisplayMetrics().density, i);
        int measuredHeight2 = ry7Var.getMeasuredHeight() + i2;
        c2f c2fVar = this.G0;
        n1g.D(c2fVar, iC, me4.p(f2, dh4.c().getDisplayMetrics().density, measuredHeight2 - c2fVar.getMeasuredHeight()), 0, 12);
        return this.F0 ? oneMeDraweeView.getMeasuredHeight() : ry7Var.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        OneMeDraweeView oneMeDraweeView = this.D0;
        if (view == oneMeDraweeView && !this.F0) {
            return false;
        }
        if (view != this.C0 && view != oneMeDraweeView && view != this.A0.R()) {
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

    @Override // defpackage.g9f
    public final float[] e(boolean z) {
        return mk9.Y;
    }

    @Override // defpackage.h9f
    public View getPreviewView() {
        return this.C0;
    }

    @Override // defpackage.h9f
    public final boolean j() {
        return this.A0.j();
    }

    @Override // defpackage.h9f
    public final boolean m() {
        return ek8.L((t97) this.A0.c);
    }

    @Override // defpackage.h9f
    public final void o(b9f b9fVar, rz rzVar, long j, boolean z, boolean z2) {
        this.A0.o(b9fVar, rzVar, j, z, true);
    }

    @Override // defpackage.h9f
    public final boolean r() {
        return this.A0.r();
    }

    @Override // defpackage.f78
    public final long s(int i, int i2, int i3, int i4) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        c2f c2fVar = this.G0;
        c2fVar.measure(iMakeMeasureSpec, i4);
        t97 t97Var = this.H0;
        if (t97Var.a()) {
            ((c2f) t97Var.getValue()).measure(i3, i4);
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        ry7 ry7Var = this.C0;
        ry7Var.measure(iMakeMeasureSpec2, i4);
        m3f m3fVar = this.A0;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.U(View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
        }
        int blurOffset = ry7Var.getBlurOffset();
        OneMeDraweeView oneMeDraweeView = this.D0;
        if (blurOffset == 0) {
            boolean z = ry7Var.getMeasuredWidth() < i;
            this.F0 = z;
            if (z) {
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
            }
        } else {
            if (ry7Var.I0 > 0) {
                this.F0 = true;
                int blurOffset2 = (ry7Var.getBlurOffset() * 2) + ry7Var.getMeasuredWidth();
                if (i < blurOffset2) {
                    i = blurOffset2;
                }
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
            } else if (ry7Var.r()) {
                this.F0 = true;
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec((ry7Var.getBlurOffset() * 2) + ry7Var.getMeasuredHeight(), 1073741824));
            } else {
                this.F0 = false;
            }
        }
        return az6.a(Math.max(this.F0 ? oneMeDraweeView.getMeasuredWidth() : ry7Var.getMeasuredWidth(), Math.max(ek8.D(t97Var), c2fVar.getMeasuredWidth() + getDate().getMeasuredWidth())), Math.max(this.F0 ? oneMeDraweeView.getMeasuredHeight() : ry7Var.getMeasuredHeight(), Math.max(getDate().getMeasuredHeight(), ek8.C(t97Var))));
    }

    @Override // defpackage.h9f
    public void setVideoClickListener(i26 i26Var) {
        this.A0.o = i26Var;
    }

    @Override // defpackage.h9f
    public void setVideoLongClickListener(i26 i26Var) {
        this.A0.X = i26Var;
    }

    @Override // defpackage.h9f
    public final void t() {
        this.A0.t();
    }

    @Override // defpackage.f78
    public final void u(sy7 sy7Var) {
        wid widVar = (wid) sy7Var;
        q1f q1fVar = widVar.c;
        this.C0.setImageAttach(new tp6(0L, q1fVar.b, q1fVar.c, q1fVar.d, false, q1fVar.e, q1fVar.h, q1fVar.i, false, null, null, 3328));
        OneMeDraweeView oneMeDraweeView = this.D0;
        ur6 ur6VarD = ur6.d(q1fVar.b);
        ur6VarD.d = q1fVar.i;
        ur6VarD.l = getBlurPostProcessor();
        oneMeDraweeView.o(ur6VarD.a(), null);
        ((y66) oneMeDraweeView.getHierarchy()).h(jlc.g);
        long jE = zp4.e(q1fVar.f);
        String[] strArr = dhe.b;
        this.G0.setContent(d8.a(jE));
        zqd zqdVar = widVar.d;
        if ((zqdVar.getValue() instanceof az) || (zqdVar.getValue() instanceof dz)) {
            return;
        }
        t97 t97Var = this.H0;
        if (t97Var.a()) {
            ((c2f) t97Var.getValue()).setVisibility(8);
        }
    }
}
