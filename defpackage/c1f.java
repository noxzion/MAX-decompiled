package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* loaded from: classes.dex */
public final class c1f extends ImageSpan implements mhe {
    public final u16 X;
    public final Resources Y;
    public b1f Z;
    public final Context a;
    public final int b;
    public final boolean c;
    public final boolean o;

    public c1f(Context context, int i, boolean z, u16 u16Var) {
        super(context, i == 1 ? phc.h2 : phc.i2, 2);
        this.a = context;
        this.b = i;
        this.c = true;
        this.o = z;
        this.X = u16Var;
        this.Y = Resources.getSystem();
        this.Z = new b1f(context, i, u16Var);
        onThemeChanged(km4.y0.n(context).g());
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int iSave = canvas.save();
        try {
            int i6 = paint.getFontMetricsInt().descent;
            float f2 = 2;
            canvas.translate(f, ((i4 + i6) - ((i6 - r3.ascent) / f2)) - ((this.Z.getBounds().bottom - this.Z.getBounds().top) / f2));
            this.Z.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return this.Z;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int iC = xy6.C(paint.getTextSize() / this.Y.getDisplayMetrics().density);
        if (iC != this.b) {
            this.Z = new b1f(this.a, iC, this.X);
        }
        int iX = a24.X(sxe.f(iC) * dh4.c().getDisplayMetrics().density);
        int i3 = this.c ? iX : 0;
        if (!this.o) {
            iX = 0;
        }
        b1f b1fVar = this.Z;
        float fI = sxe.i(iC);
        b1fVar.setBounds(i3, 0, me4.c(fI, dh4.c().getDisplayMetrics().density, i3), a24.X(dh4.c().getDisplayMetrics().density * fI));
        return rf0.b(fI, dh4.c().getDisplayMetrics().density, i3, iX);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        b1f b1fVar = this.Z;
        if (!(b1fVar instanceof b1f)) {
            b1fVar = null;
        }
        if (b1fVar != null) {
            b1fVar.onThemeChanged(pdaVar);
        }
    }
}
