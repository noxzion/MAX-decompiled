package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class c7e extends n27 implements mhe {
    public boolean A0;
    public final RectF B0;
    public final Paint C0;
    public final Paint D0;
    public PorterDuffColorFilter E0;
    public final t97 F0;
    public final WeakReference Y;
    public final Context Z;
    public final s16 w0;
    public final u16 x0;
    public final t97 y0;
    public boolean z0;

    public c7e(t97 t97Var, WeakReference weakReference, im imVar, a09 a09Var, b09 b09Var) {
        super(0, 4);
        this.Y = weakReference;
        this.Z = imVar;
        this.w0 = a09Var;
        this.x0 = b09Var;
        this.y0 = t97Var;
        this.z0 = true;
        this.A0 = true;
        this.B0 = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.C0 = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.D0 = paint2;
        km4.y0.n(imVar).g();
        this.E0 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.F0 = ez3.O(3, new nya(t97Var, 24, this));
    }

    @Override // defpackage.n27
    public final void a(RecyclerView recyclerView, b7c b7cVar) {
        super.a(recyclerView, b7cVar);
        this.A0 = true;
        this.z0 = true;
    }

    @Override // defpackage.n27
    public final float d(float f) {
        return Float.MAX_VALUE;
    }

    @Override // defpackage.n27
    public final float e() {
        return 1.0f;
    }

    @Override // defpackage.n27
    public final boolean g() {
        return ((Boolean) this.w0.invoke()).booleanValue();
    }

    @Override // defpackage.n27
    public final void h(Canvas canvas, RecyclerView recyclerView, b7c b7cVar, float f, float f2, int i, boolean z) {
        float f3;
        if (b7cVar instanceof ao8) {
            ao8 ao8Var = (ao8) b7cVar;
            dcf dcfVar = ao8Var.O0;
            dcfVar.getClass();
            if (dcfVar == dcf.o || dcfVar == dcf.X || dcfVar == dcf.b) {
                float fI = gwf.i(f, -(dh4.c().getDisplayMetrics().density * 96.0f), 0.0f);
                super.h(canvas, recyclerView, b7cVar, fI, f2, i, z);
                float fAbs = Math.abs(fI) / (dh4.c().getDisplayMetrics().density * 96.0f);
                Paint paint = this.C0;
                paint.setAlpha((int) (255 * fAbs));
                paint.setColorFilter(this.E0);
                s59 s59Var = km4.y0;
                Context context = this.Z;
                int iAlpha = Color.alpha(s59Var.n(context).g().a().o().a.g);
                Paint paint2 = this.D0;
                paint2.setColor(s59Var.n(context).g().a().o().a.g);
                paint2.setAlpha((int) (iAlpha * fAbs));
                View view = ao8Var.M0;
                float right = (dh4.c().getDisplayMetrics().density * 8.0f) + view.getRight() + fI + ((1 - fAbs) * dh4.c().getDisplayMetrics().density * 32.0f) + (dh4.c().getDisplayMetrics().density * 20.0f);
                View view2 = b7cVar.a;
                int bottom = ((RecyclerView) view2.getParent()).getBottom();
                float f4 = (dh4.c().getDisplayMetrics().density * 20.0f) + (dh4.c().getDisplayMetrics().density * 8.0f);
                float f5 = (dh4.c().getDisplayMetrics().density * 20.0f) + f4;
                if (view.getHeight() < f5 || bottom - view2.getTop() < f5) {
                    float top = (dh4.c().getDisplayMetrics().density * 20.0f) + view2.getTop();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    f3 = top + ((layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null) != null ? r2.topMargin : 0);
                } else if (view2.getBottom() < bottom) {
                    float bottom2 = view2.getBottom();
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    f3 = bottom2 - (((layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null) != null ? r2.bottomMargin : 0) + f4);
                } else {
                    f3 = bottom - f4;
                }
                canvas.drawCircle(right, f3, dh4.c().getDisplayMetrics().density * 20.0f, paint2);
                float f6 = dh4.c().getDisplayMetrics().density * 20.0f;
                RectF rectF = this.B0;
                float f7 = f6 / 2.0f;
                rectF.set(right - f7, f3 - f7, right + f7, f3 + f7);
                canvas.drawBitmap((Bitmap) this.F0.getValue(), (Rect) null, rectF, paint);
                boolean z2 = fI < (-(dh4.c().getDisplayMetrics().density * 70.0f));
                WeakReference weakReference = this.Y;
                if (z2 && this.z0) {
                    View view3 = (View) weakReference.get();
                    if (view3 != null) {
                        lp.K(view3, ie6.CONFIRM);
                    }
                    this.z0 = false;
                } else if (!z2) {
                    this.z0 = true;
                }
                if (z || fI >= (-(dh4.c().getDisplayMetrics().density * 70.0f)) || !this.A0) {
                    return;
                }
                this.A0 = false;
                View view4 = (View) weakReference.get();
                if (view4 != null) {
                    view4.post(new zo5(view4, 10, view4));
                }
                this.x0.invoke(Integer.valueOf(ao8Var.h()));
            }
        }
    }

    @Override // defpackage.n27
    public final boolean i(b7c b7cVar, b7c b7cVar2) {
        return false;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.E0 = new PorterDuffColorFilter(pdaVar.getIcon().f, PorterDuff.Mode.SRC_IN);
    }
}
