package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class v62 extends View implements mhe {
    public final int a;
    public final int b;
    public final int c;
    public final TextPaint o;
    public final Drawable w0;
    public List x0;

    public v62(Context context) {
        super(context, null);
        this.a = a24.X(4 * dh4.c().getDisplayMetrics().density);
        float f = 12;
        this.b = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.c = a24.X(6 * dh4.c().getDisplayMetrics().density);
        TextPaint textPaint = new TextPaint(1);
        nte.r.a(textPaint, context.getResources().getDisplayMetrics(), yq4.b);
        this.o = textPaint;
        Drawable drawableB = gq3.b(getContext(), phc.h);
        drawableB.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        this.w0 = drawableB;
        this.x0 = hw4.a;
        onThemeChanged(km4.y0.r(this));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String string;
        super.onDraw(canvas);
        TextPaint textPaint = this.o;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int i = (int) (fontMetrics.descent - fontMetrics.ascent);
        int i2 = this.a;
        int i3 = i + i2;
        int paddingTop = getPaddingTop() + i2;
        for (CharSequence charSequence : this.x0) {
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            float f = fontMetrics.ascent;
            float f2 = paddingTop - f;
            float f3 = ((f + fontMetrics.descent) / 2) + f2;
            int i4 = this.b;
            int paddingLeft = getPaddingLeft();
            int paddingLeft2 = getPaddingLeft() + i4;
            Drawable drawable = this.w0;
            drawable.setBounds(paddingLeft, (int) (f3 - (i4 / 2)), paddingLeft2, (int) (f3 + (i4 / 2)));
            drawable.draw(canvas);
            canvas.drawText(string, getPaddingLeft() + i4 + this.c, f2, textPaint);
            paddingTop += i3;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Float fValueOf;
        String string;
        TextPaint textPaint = this.o;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + ((int) (this.x0.size() * ((fontMetrics.descent - fontMetrics.ascent) + this.a)));
        List<CharSequence> list = this.x0;
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        for (CharSequence charSequence : list) {
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            arrayList.add(Float.valueOf(textPaint.measureText(string)));
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        setMeasuredDimension(View.resolveSize((int) (getPaddingLeft() + this.b + this.c + (fValueOf != null ? fValueOf.floatValue() : 0.0f) + getPaddingRight()), i), View.resolveSize(paddingBottom, i2));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.o.setColor(pdaVar.getText().g);
        this.w0.setTint(pdaVar.a().o().e.g);
        invalidate();
    }
}
