package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class d33 extends f6c {
    public final int Y;
    public final int Z;
    public final int o;
    public final int x0;
    public f33 y0;
    public int[] X = {-65536};
    public int w0 = -1;

    public d33(Context context, int i) {
        this.o = i;
        this.Y = wx3.d(context, 6);
        this.Z = wx3.d(context, 32);
        this.x0 = wx3.d(context, 2);
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.X.length;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        h33 h33Var = (h33) b7cVar;
        h33Var.J0.setColor(this.X[i]);
        View view = h33Var.a;
        view.animate().cancel();
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int measuredHeight;
        int paddingBottom;
        int i2 = this.w0;
        int i3 = this.Z;
        int i4 = this.Y;
        int i5 = this.o;
        if (i2 == -1) {
            if (i5 == 0) {
                measuredHeight = viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft();
                paddingBottom = viewGroup.getPaddingRight();
            } else {
                measuredHeight = viewGroup.getMeasuredHeight() - viewGroup.getPaddingTop();
                paddingBottom = viewGroup.getPaddingBottom();
            }
            int i6 = measuredHeight - paddingBottom;
            float f = (i4 * 2) + i3;
            float f2 = i6;
            float f3 = f2 / f;
            this.w0 = (int) (((f2 / (f3 - (f3 - (((int) f3) + 0.5f)))) - f) / 2.0f);
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new n6c(-2, -2));
        frameLayout.setClipToPadding(false);
        if (i5 == 0) {
            int i7 = this.w0 + i4;
            frameLayout.setPadding(i7, i4, i7, i4);
        } else {
            int i8 = this.w0 + i4;
            frameLayout.setPadding(i4, i8, i4, i8);
        }
        e33 e33Var = new e33(viewGroup.getContext());
        e33Var.c = wx3.d(e33Var.getContext(), 2);
        Paint paint = new Paint();
        e33Var.a = paint;
        paint.setColor(-65536);
        Paint paint2 = e33Var.a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        e33Var.a.setAntiAlias(true);
        e33Var.a.setDither(true);
        Paint paint3 = new Paint();
        e33Var.b = paint3;
        paint3.setColor(-1);
        e33Var.b.setStyle(style);
        e33Var.b.setAntiAlias(true);
        e33Var.b.setDither(true);
        e33Var.setClipToOutline(false);
        e33Var.setOutlineProvider(new i32(e33Var, 2));
        e33Var.setLayoutParams(new n6c(i3, i3));
        e33Var.setElevation(this.x0);
        frameLayout.addView(e33Var);
        return new h33(frameLayout, e33Var, this.y0);
    }
}
