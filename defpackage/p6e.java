package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class p6e extends Drawable {
    public final yie a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;

    public p6e(String str, int i, int i2, int i3, yie yieVar) {
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.a = yieVar;
    }

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final p6e mutate() {
        yie yieVar = this.a;
        yieVar.getClass();
        Paint paint = new Paint(yieVar.g);
        yie yieVar2 = new yie(yieVar.a, yieVar.b, yieVar.c);
        yieVar2.g = paint;
        yieVar2.j = true;
        return new p6e(this.b, this.c, this.d, this.e, yieVar2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        yie yieVar = this.a;
        if (!yieVar.j) {
            udd.T(yie.class.getSimpleName(), "error: cant' render svg, incorrect data!", new Object[0]);
            return;
        }
        float f = yieVar.f;
        int iSave = canvas.save();
        canvas.scale(f, f, 0.0f, 0.0f);
        try {
            canvas.drawPaint(yieVar.g);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.g.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.g.setColorFilter(colorFilter);
    }

    public p6e(String str, int i, int i2) {
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = 1;
        if (o6e.$EnumSwitchMapping$0[hr1.t(1)] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        yie yieVar = new yie(str, i, i2);
        this.a = yieVar;
    }
}
