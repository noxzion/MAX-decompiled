package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class ife {
    public float c;
    public float d;
    public final WeakReference f;
    public afe g;
    public final TextPaint a = new TextPaint(1);
    public final bx2 b = new bx2(1, this);
    public boolean e = true;

    public ife(hfe hfeVar) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(hfeVar);
    }

    public final float a(String str) {
        if (!this.e) {
            return this.c;
        }
        b(str);
        return this.c;
    }

    public final void b(String str) {
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void c(afe afeVar, Context context) {
        if (this.g != afeVar) {
            this.g = afeVar;
            if (afeVar != null) {
                TextPaint textPaint = this.a;
                bx2 bx2Var = this.b;
                afeVar.f(context, textPaint, bx2Var);
                hfe hfeVar = (hfe) this.f.get();
                if (hfeVar != null) {
                    textPaint.drawableState = hfeVar.getState();
                }
                afeVar.e(context, textPaint, bx2Var);
                this.e = true;
            }
            hfe hfeVar2 = (hfe) this.f.get();
            if (hfeVar2 != null) {
                hfeVar2.a();
                hfeVar2.onStateChange(hfeVar2.getState());
            }
        }
    }
}
