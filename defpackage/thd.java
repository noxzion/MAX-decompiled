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
public final class thd extends u78 implements rhd, ho8, h9f {
    public final m3f A0;
    public final ry7 B0;
    public final OneMeDraweeView C0;
    public final t97 D0;
    public boolean E0;
    public final t97 F0;

    public thd(Context context) {
        m3f m3fVar = new m3f();
        super(context);
        this.A0 = m3fVar;
        ry7 ry7Var = new ry7(context);
        this.B0 = ry7Var;
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        this.C0 = oneMeDraweeView;
        this.D0 = ez3.O(3, new t2a(context, 29));
        this.F0 = ez3.O(3, new shd(context, 0));
        m3fVar.b = this;
        addView(oneMeDraweeView, -1, -2);
        addView(ry7Var, new ViewGroup.LayoutParams(-1, -1));
        oneMeDraweeView.setupNewController(true);
    }

    private final qo0 getBlurPostProcessor() {
        return (qo0) this.D0.getValue();
    }

    private final ih8 getMediaType() {
        return (ih8) this.F0.getValue();
    }

    @Override // defpackage.f78
    public final int b(int i, int i2) {
        ry7 ry7Var = this.B0;
        boolean zR = ry7Var.r();
        OneMeDraweeView oneMeDraweeView = this.C0;
        int measuredHeight = zR ? ((oneMeDraweeView.getMeasuredHeight() - ry7Var.getMeasuredHeight()) / 2) + i2 : i2;
        int measuredWidth = (!this.E0 || ry7Var.r()) ? i : (getMeasuredWidth() - ry7Var.getMeasuredWidth()) / 2;
        if (this.E0) {
            n1g.D(oneMeDraweeView, i, i2, 0, 12);
        }
        n1g.D(ry7Var, measuredWidth, measuredHeight, 0, 12);
        m3f m3fVar = this.A0;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.T(measuredWidth, measuredHeight);
        }
        t97 t97Var = this.F0;
        if (t97Var.a()) {
            float f = 4;
            n1g.D((ih8) t97Var.getValue(), me4.c(f, dh4.c().getDisplayMetrics().density, ry7Var.getLeft()), ry7Var.getBottom() - (a24.X(f * dh4.c().getDisplayMetrics().density) + getMediaType().getMeasuredHeight()), 0, 12);
        }
        return this.E0 ? oneMeDraweeView.getMeasuredHeight() : ry7Var.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        OneMeDraweeView oneMeDraweeView = this.C0;
        if (view == oneMeDraweeView && !this.E0) {
            return false;
        }
        if (view != this.B0 && view != oneMeDraweeView && view != this.A0.R()) {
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
        return this.B0;
    }

    @Override // defpackage.ho8
    public final boolean h(MotionEvent motionEvent) {
        return true;
    }

    @Override // defpackage.h9f
    public final boolean j() {
        return this.B0.getImageAttach().e;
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
        ry7 ry7Var = this.B0;
        ry7Var.measure(iMakeMeasureSpec, i4);
        t97 t97Var = this.F0;
        if (t97Var.a()) {
            ((ih8) t97Var.getValue()).measure(i3, i4);
        }
        m3f m3fVar = this.A0;
        if (ek8.L((t97) m3fVar.c)) {
            m3fVar.U(View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
        }
        int blurOffset = ry7Var.getBlurOffset();
        OneMeDraweeView oneMeDraweeView = this.C0;
        if (blurOffset == 0) {
            boolean z = ry7Var.getMeasuredWidth() < i;
            this.E0 = z;
            if (z) {
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
            }
        } else {
            if (ry7Var.I0 > 0) {
                this.E0 = true;
                int blurOffset2 = (ry7Var.getBlurOffset() * 2) + ry7Var.getMeasuredWidth();
                if (i < blurOffset2) {
                    i = blurOffset2;
                }
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredHeight(), 1073741824));
            } else if (ry7Var.r()) {
                this.E0 = true;
                oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(ry7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec((ry7Var.getBlurOffset() * 2) + ry7Var.getMeasuredHeight(), 1073741824));
            } else {
                this.E0 = false;
            }
        }
        return az6.a(Math.max(this.E0 ? oneMeDraweeView.getMeasuredWidth() : ry7Var.getMeasuredWidth(), getDate().getMeasuredWidth() + ek8.D(t97Var)), Math.max(this.E0 ? oneMeDraweeView.getMeasuredHeight() : ry7Var.getMeasuredHeight(), Math.max(getDate().getMeasuredHeight(), ek8.C(t97Var))));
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
        tp6 tp6Var = ((qhd) sy7Var).c;
        this.B0.setImageAttach(tp6Var);
        OneMeDraweeView oneMeDraweeView = this.C0;
        ur6 ur6VarD = ur6.d(tp6Var.b);
        ur6VarD.d = tp6Var.h;
        ur6VarD.l = getBlurPostProcessor();
        oneMeDraweeView.o(ur6VarD.a(), null);
        ((y66) oneMeDraweeView.getHierarchy()).h(tp6Var.i);
        if (tp6Var.e) {
            jjd.e(this, getMediaType(), new ViewGroup.LayoutParams(-2, -2));
            getMediaType().setVisibility(0);
        } else {
            t97 t97Var = this.F0;
            if (t97Var.a()) {
                ((ih8) t97Var.getValue()).setVisibility(8);
            }
        }
    }
}
