package ru.ok.messages.views.widgets.audiowave;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import defpackage.a24;
import defpackage.db4;
import defpackage.dh4;
import defpackage.dr0;
import defpackage.fja;
import defpackage.mhe;
import defpackage.pda;
import defpackage.r60;
import defpackage.r7e;
import defpackage.wce;
import defpackage.xq0;
import defpackage.xy6;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lru/ok/messages/views/widgets/audiowave/AudioWaveView;", "Landroid/view/View;", "Lmhe;", "Lr60;", "listener", "Ljue;", "setListener", "(Lr60;)V", "", "F0", "Z", "isIncomingMessage", "()Z", "setIncomingMessage", "(Z)V", "", "getDataWidth", "()I", "dataWidth", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class AudioWaveView extends View implements mhe {
    public final Paint A0;
    public final Paint B0;
    public final Paint C0;
    public final Path D0;
    public boolean E0;

    /* renamed from: F0, reason: from kotlin metadata */
    public boolean isIncomingMessage;
    public boolean G0;
    public r60 H0;
    public final byte[] I0;
    public final int[] a;
    public final float b;
    public final float c;
    public final float o;
    public final float w0;
    public byte[] x0;
    public int y0;
    public final Paint z0;

    public AudioWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    private final int getDataWidth() {
        if (this.x0 == null) {
            return 0;
        }
        return (int) (((r0.length - 1) * this.c) + (r0.length * this.o));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int[] r0 = r4.a
            r4.getLocationOnScreen(r0)
            r1 = 0
            r0 = r0[r1]
            float r5 = r5.getRawX()
            int r4 = r4.getWidth()
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            if (r4 != 0) goto L17
        L15:
            r5 = r2
            goto L29
        L17:
            int r3 = r0 + r4
            float r3 = (float) r3
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 < 0) goto L20
            r5 = r1
            goto L29
        L20:
            float r0 = (float) r0
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 > 0) goto L26
            goto L15
        L26:
            float r5 = r5 - r0
            float r4 = (float) r4
            float r5 = r5 / r4
        L29:
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 != 0) goto L35
            r4 = 0
            r2 = 1
            long r4 = r4 - r2
            float r4 = (float) r4
            float r5 = r1 / r4
        L35:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.views.widgets.audiowave.AudioWaveView.a(android.view.MotionEvent):float");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        Path path = this.D0;
        if (path.isEmpty()) {
            return;
        }
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float width2 = ((0 / 0) * getWidth()) + 0.5f;
        boolean z = this.G0;
        float fX = a24.X(6 * getContext().getResources().getDisplayMetrics().density);
        if (this.G0) {
            fX += a24.X(2 * getContext().getResources().getDisplayMetrics().density);
        }
        if (z) {
            canvas.save();
            float fX2 = a24.X(2 * getContext().getResources().getDisplayMetrics().density) + fX;
            width = width2 < fX2 ? fX2 : width2;
            if (width > getWidth() - fX2) {
                width = getWidth() - fX2;
            }
            r60 r60Var = this.H0;
            if (r60Var != null) {
                r60Var.a(width);
            }
        } else {
            width = 0.0f;
        }
        Paint paint = this.z0;
        if (!z) {
            canvas.drawPath(path, paint);
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.clipRect(0.0f, 0.0f, width2, canvas.getHeight());
            canvas.drawPath(path, this.A0);
            canvas.restoreToCount(iSave);
            iSave = canvas.save();
            try {
                canvas.clipRect(width2, 0.0f, canvas.getWidth(), canvas.getHeight());
                canvas.drawPath(path, paint);
                canvas.restoreToCount(iSave);
                canvas.drawCircle(width, measuredHeight, this.w0 + fX, this.C0);
                canvas.drawCircle(width, measuredHeight, fX, this.B0);
            } finally {
            }
        } finally {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        wce wceVarE;
        dr0 dr0Var;
        wce wceVarE2;
        if (this.isIncomingMessage) {
            if (isInEditMode()) {
                wceVarE2 = db4.e0;
            } else {
                Context context = getContext();
                r7e r7eVar = wce.a0;
                wceVarE2 = fja.E(context);
            }
            dr0Var = wceVarE2.h;
        } else {
            if (isInEditMode()) {
                wceVarE = db4.e0;
            } else {
                Context context2 = getContext();
                r7e r7eVar2 = wce.a0;
                wceVarE = fja.E(context2);
            }
            dr0Var = wceVarE.g;
        }
        this.z0.setColor(dr0Var.a.f);
        Paint paint = this.B0;
        xq0 xq0Var = dr0Var.a;
        paint.setColor(xq0Var.e);
        this.C0.setColor(dr0Var.d.b);
        this.A0.setColor(xq0Var.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.G0
            if (r0 == 0) goto L59
            int r0 = r5.getAction()
            r1 = 1
            if (r0 == 0) goto L42
            r2 = 0
            if (r0 == r1) goto L2c
            r3 = 2
            if (r0 == r3) goto L15
            r3 = 3
            if (r0 == r3) goto L2c
            goto L58
        L15:
            boolean r0 = r4.G0
            if (r0 != 0) goto L1a
            goto L58
        L1a:
            boolean r0 = r4.E0
            if (r0 == 0) goto L20
            r4.E0 = r2
        L20:
            r60 r0 = r4.H0
            if (r0 == 0) goto L58
            float r4 = r4.a(r5)
            r0.d(r4)
            goto L58
        L2c:
            r4.E0 = r2
            r4.G0 = r2
            r60 r0 = r4.H0
            if (r0 == 0) goto L3a
            r4.a(r5)
            r0.b()
        L3a:
            android.view.ViewParent r4 = r4.getParent()
            r4.requestDisallowInterceptTouchEvent(r2)
            goto L58
        L42:
            r4.E0 = r1
            r4.G0 = r1
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            r60 r0 = r4.H0
            if (r0 == 0) goto L58
            float r4 = r4.a(r5)
            r0.e(r4)
        L58:
            return r1
        L59:
            boolean r4 = super.onTouchEvent(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.views.widgets.audiowave.AudioWaveView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setIncomingMessage(boolean z) {
        this.isIncomingMessage = z;
    }

    public final void setListener(r60 listener) {
        this.H0 = listener;
    }

    public AudioWaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0);
        this.a = new int[2];
        this.D0 = new Path();
        setLayerType(1, null);
        this.b = dh4.c().getDisplayMetrics().density * 5.0f;
        this.c = dh4.c().getDisplayMetrics().density * 2.0f;
        float f = dh4.c().getDisplayMetrics().density * 2.0f;
        this.o = f;
        this.w0 = dh4.c().getDisplayMetrics().density * 2.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(f);
        this.z0 = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.B0 = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        this.C0 = paint3;
        this.A0 = new Paint(paint);
        xy6.c(this);
        if (xy6.w(this)) {
            setScaleX(-1.0f);
        }
        this.I0 = new byte[0];
    }
}
