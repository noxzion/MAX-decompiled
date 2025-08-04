package defpackage;

import android.graphics.Canvas;

/* loaded from: classes.dex */
public final class ngc extends mgc {
    @Override // defpackage.mgc, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        n06.s();
        if (!this.b && !this.c && this.o <= 0.0f) {
            super.draw(canvas);
            n06.s();
            return;
        }
        f();
        d();
        canvas.clipPath(this.X);
        super.draw(canvas);
        n06.s();
    }
}
