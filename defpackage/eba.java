package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Iterator;
import one.me.appearancesettings.AppearanceSettingsScreen;

/* loaded from: classes2.dex */
public final class eba extends View implements mhe {
    public boolean A0;
    public float B0;
    public float C0;
    public final Paint D0;
    public final TextPaint E0;
    public final ArrayList F0;
    public final int a;
    public final qjd b;
    public final tjd c;
    public final Paint o;
    public int w0;
    public int x0;
    public final dba y0;
    public final dba z0;

    /* JADX WARN: Type inference failed for: r4v7, types: [dba] */
    /* JADX WARN: Type inference failed for: r4v8, types: [dba] */
    public eba(Context context) {
        super(context);
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.b = new qjd();
        this.c = new tjd();
        Paint paint = new Paint();
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(dh4.c().getDisplayMetrics().density * 4.0f);
        this.o = paint;
        final int i = 0;
        this.y0 = new Runnable(this) { // from class: dba
            public final /* synthetic */ eba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.b();
                        break;
                    default:
                        this.b.b();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.z0 = new Runnable(this) { // from class: dba
            public final /* synthetic */ eba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.b();
                        break;
                    default:
                        this.b.b();
                        break;
                }
            }
        };
        this.C0 = -1.0f;
        Paint paint2 = new Paint();
        paint2.setShadowLayer(dh4.c().getDisplayMetrics().density * 4.0f, 0.0f, 0.0f, r1g.G(-16777216, 0.12f));
        this.D0 = paint2;
        TextPaint textPaint = new TextPaint();
        nte.i.a(textPaint, getResources().getDisplayMetrics(), yq4.b);
        this.E0 = textPaint;
        this.F0 = new ArrayList();
        float f = 16;
        setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), getPaddingBottom());
        onThemeChanged(km4.y0.r(this));
    }

    private final void setLastThumbSnap(float f) {
        tjd tjdVar = this.c;
        float f2 = tjdVar.d;
        k77 k77Var = tjd.g[2];
        sjd sjdVar = tjdVar.c;
        float fFloatValue = ((Number) sjdVar.b).floatValue() / 2;
        int i = tjdVar.e;
        for (int i2 = 0; i2 < i; i2++) {
            qjd qjdVar = this.b;
            RectF rectF = qjdVar.b;
            float fA = qjdVar.q.a(i2);
            rectF.left = fA;
            rectF.right = fA;
            rectF.top = qjdVar.n;
            rectF.bottom = qjdVar.o;
            if (Math.abs(rectF.centerX() - f) <= fFloatValue) {
                float fB = tjdVar.b();
                k77 k77Var2 = tjd.g[2];
                tjdVar.c((((Number) sjdVar.b).floatValue() * i2) + fB);
                if (tjdVar.d != f2) {
                    dba dbaVar = this.y0;
                    removeCallbacks(dbaVar);
                    removeCallbacks(this.z0);
                    post(dbaVar);
                }
            }
        }
        this.B0 = f;
    }

    public final boolean a() {
        ViewParent parent = getParent();
        while (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    public final void b() {
        Iterator it = this.F0.iterator();
        while (it.hasNext()) {
            nq nqVar = (nq) it.next();
            float f = this.c.d;
            nqVar.getClass();
            nqVar.a.setVisibility(((f > 1.0f ? 1 : (f == 1.0f ? 0 : -1)) == 0) ^ true ? 0 : 8);
            k77[] k77VarArr = AppearanceSettingsScreen.Z;
            ip ipVar = (ip) nqVar.b.Y.getValue();
            int iJ = gwf.j(a24.X(f), 0, 5);
            qpc qpcVar = (qpc) ipVar;
            qpcVar.j(iJ, "app.extra.text.size.mode");
            qpcVar.i.c(Integer.valueOf(iJ));
        }
    }

    public final float getValue() {
        return this.c.d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        TextPaint textPaint = this.E0;
        textPaint.setTextSize(TypedValue.applyDimension(2, 12.0f, dh4.c().getDisplayMetrics()));
        qjd qjdVar = this.b;
        PointF pointF = qjdVar.a;
        float f = qjdVar.e;
        pointF.x = f;
        float f2 = (qjdVar.d / 2.0f) + qjdVar.j;
        pointF.y = f2;
        canvas.drawText("A", f, f2, textPaint);
        textPaint.setTextSize(TypedValue.applyDimension(2, 18.0f, dh4.c().getDisplayMetrics()));
        PointF pointF2 = qjdVar.a;
        float f3 = (qjdVar.c - qjdVar.g) - qjdVar.l;
        pointF2.x = f3;
        float f4 = (qjdVar.d / 2.0f) + qjdVar.m;
        pointF2.y = f4;
        canvas.drawText("A", f3, f4, textPaint);
        RectF rectF = qjdVar.r;
        pointF2.x = qjdVar.s;
        pointF2.y = rectF.centerY();
        float f5 = pointF2.x;
        Paint paint = this.o;
        paint.setColor(this.w0);
        canvas.drawLine(rectF.left, rectF.top, f5, rectF.bottom, paint);
        int i = this.c.e;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF2 = qjdVar.b;
            float fA = qjdVar.q.a(i2);
            rectF2.left = fA;
            rectF2.right = fA;
            rectF2.top = qjdVar.n;
            rectF2.bottom = qjdVar.o;
            if (fA > f5) {
                paint.setColor(this.x0);
            }
            canvas.drawLine(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, paint);
        }
        canvas.drawLine(f5, rectF.top, rectF.right, rectF.bottom, paint);
        float f6 = dh4.c().getDisplayMetrics().density * 12.0f;
        pointF2.x = qjdVar.s;
        float fCenterY = rectF.centerY();
        pointF2.y = fCenterY;
        canvas.drawCircle(pointF2.x, fCenterY, f6, this.D0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.E0;
        textPaint.setTextSize(dh4.c().getDisplayMetrics().density * 12.0f);
        textPaint.measureText("A");
        float f = 20;
        a24.X(dh4.c().getDisplayMetrics().density * f);
        float fMeasureText = textPaint.measureText("A");
        float f2 = textPaint.getFontMetrics().descent;
        float fG = gwf.g(fMeasureText, 0.0f);
        qjd qjdVar = this.b;
        qjdVar.getClass();
        qjdVar.i = fG + a24.X(dh4.c().getDisplayMetrics().density * f);
        qjdVar.j = f2;
        qjdVar.d();
        qjdVar.b(qjdVar.p);
        textPaint.setTextSize(dh4.c().getDisplayMetrics().density * 18.0f);
        textPaint.measureText("A");
        a24.X(dh4.c().getDisplayMetrics().density * f);
        float fMeasureText2 = textPaint.measureText("A");
        float f3 = textPaint.getFontMetrics().descent;
        float fG2 = gwf.g(fMeasureText2, 0.0f);
        qjdVar.l = fG2;
        qjdVar.k = fG2 + a24.X(f * dh4.c().getDisplayMetrics().density);
        qjdVar.m = f3;
        qjdVar.d();
        qjdVar.b(qjdVar.p);
        setMeasuredDimension(View.MeasureSpec.getSize(i), a24.X(68 * dh4.c().getDisplayMetrics().density));
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        if (measuredWidth < 0) {
            measuredWidth = 0;
        }
        qjdVar.c = measuredWidth;
        if (measuredHeight < 0) {
            measuredHeight = 0;
        }
        qjdVar.d = measuredHeight;
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        qjdVar.e = paddingLeft;
        if (paddingTop < 0) {
            paddingTop = 0;
        }
        qjdVar.f = paddingTop;
        if (paddingRight < 0) {
            paddingRight = 0;
        }
        qjdVar.g = paddingRight;
        if (paddingBottom < 0) {
            paddingBottom = 0;
        }
        qjdVar.h = paddingBottom;
        qjdVar.d();
        qjdVar.b(qjdVar.p);
        qjdVar.c(qjdVar.s);
        tjd tjdVar = this.c;
        qjdVar.b(tjdVar.e);
        RectF rectF = qjdVar.r;
        if (this.A0) {
            return;
        }
        qjdVar.c(qjdVar.a((rectF.width() * tjdVar.f) + rectF.left));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        pdaVar.getIcon();
        this.w0 = -16745729;
        r0e r0eVarH = pdaVar.h();
        this.x0 = j33.f(r0eVarH.j, pdaVar.b().f);
        this.o.setColor(this.w0);
        this.D0.setColor(-1);
        this.E0.setColor(pdaVar.getText().f);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.isEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r6.getAction()
            qjd r2 = r5.b
            r3 = 1
            if (r0 == 0) goto L76
            if (r0 == r3) goto L63
            r4 = 2
            if (r0 == r4) goto L1b
            r4 = 3
            if (r0 == r4) goto L63
            goto La6
        L1b:
            boolean r0 = r5.A0
            if (r0 != 0) goto L3f
            boolean r0 = r5.a()
            if (r0 == 0) goto L38
            float r0 = r6.getX()
            float r4 = r5.C0
            float r0 = r0 - r4
            float r0 = java.lang.Math.abs(r0)
            int r4 = r5.a
            float r4 = (float) r4
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L38
            return r1
        L38:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
        L3f:
            r5.A0 = r3
            float r6 = r6.getX()
            float r6 = r2.a(r6)
            float r0 = r5.B0
            float r0 = r6 - r0
            float r0 = java.lang.Math.abs(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto La6
            he6 r0 = defpackage.he6.CLOCK_TICK
            defpackage.lp.K(r5, r0)
            r5.setLastThumbSnap(r6)
            r2.c(r6)
            goto La6
        L63:
            r5.A0 = r1
            float r6 = r6.getX()
            float r6 = r2.a(r6)
            r5.setLastThumbSnap(r6)
            float r6 = r5.B0
            r2.c(r6)
            goto La6
        L76:
            float r0 = r6.getX()
            r5.C0 = r0
            boolean r0 = r5.a()
            if (r0 == 0) goto L83
            goto La6
        L83:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            r5.requestFocus()
            r5.A0 = r3
            float r0 = r6.getX()
            float r0 = r2.a(r0)
            r5.setLastThumbSnap(r0)
            float r6 = r6.getX()
            r2.c(r6)
            ie6 r6 = defpackage.ie6.GESTURE_START
            defpackage.lp.K(r5, r6)
        La6:
            r5.invalidate()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eba.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setStepSize(float f) {
        tjd tjdVar = this.c;
        float f2 = tjdVar.d;
        tjdVar.c.o1(tjdVar, tjd.g[2], Float.valueOf(f));
        int i = tjdVar.e;
        qjd qjdVar = this.b;
        qjdVar.b(i);
        RectF rectF = qjdVar.r;
        qjdVar.c(qjdVar.a((rectF.width() * tjdVar.f) + rectF.left));
        if (f2 != tjdVar.d) {
            removeCallbacks(this.y0);
            dba dbaVar = this.z0;
            removeCallbacks(dbaVar);
            post(dbaVar);
        }
        postInvalidate();
    }

    public final void setValue(float f) {
        tjd tjdVar = this.c;
        float f2 = tjdVar.d;
        tjdVar.c(f);
        int i = tjdVar.e;
        qjd qjdVar = this.b;
        qjdVar.b(i);
        RectF rectF = qjdVar.r;
        qjdVar.c(qjdVar.a((rectF.width() * tjdVar.f) + rectF.left));
        if (f2 != tjdVar.d) {
            removeCallbacks(this.y0);
            dba dbaVar = this.z0;
            removeCallbacks(dbaVar);
            post(dbaVar);
        }
        postInvalidate();
    }

    public final void setValueFrom(float f) {
        tjd tjdVar = this.c;
        float f2 = tjdVar.d;
        tjdVar.a.o1(tjdVar, tjd.g[0], Float.valueOf(f));
        int i = tjdVar.e;
        qjd qjdVar = this.b;
        qjdVar.b(i);
        RectF rectF = qjdVar.r;
        qjdVar.c(qjdVar.a((rectF.width() * tjdVar.f) + rectF.left));
        if (f2 != tjdVar.d) {
            removeCallbacks(this.y0);
            dba dbaVar = this.z0;
            removeCallbacks(dbaVar);
            post(dbaVar);
        }
        postInvalidate();
    }

    public final void setValueTo(float f) {
        tjd tjdVar = this.c;
        float f2 = tjdVar.d;
        tjdVar.b.o1(tjdVar, tjd.g[1], Float.valueOf(f));
        int i = tjdVar.e;
        qjd qjdVar = this.b;
        qjdVar.b(i);
        RectF rectF = qjdVar.r;
        qjdVar.c(qjdVar.a((rectF.width() * tjdVar.f) + rectF.left));
        if (f2 != tjdVar.d) {
            removeCallbacks(this.y0);
            dba dbaVar = this.z0;
            removeCallbacks(dbaVar);
            post(dbaVar);
        }
        postInvalidate();
    }
}
