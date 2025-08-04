package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.RenderScript;

/* loaded from: classes2.dex */
public final class gce implements ko0 {
    public final Paint a;
    public final t97 b;

    public gce(Context context) {
        Paint paint = new Paint();
        paint.setDither(true);
        paint.setAntiAlias(true);
        this.a = paint;
        this.b = ez3.O(2, new shd(context, 8));
    }

    @Override // defpackage.ko0
    public final void a(int i) {
        this.a.setAlpha(i);
    }

    @Override // defpackage.ko0
    public final void b() {
        r7e r7eVar = ((yp6) this.b.getValue()).a;
        if (r7eVar.a()) {
            ((RenderScript) r7eVar.getValue()).destroy();
        }
    }

    @Override // defpackage.ko0
    public final void c(Canvas canvas, Bitmap bitmap) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.a);
    }

    @Override // defpackage.ko0
    public final void d(Bitmap bitmap, float f) {
        ((yp6) this.b.getValue()).a(bitmap, a24.X(f));
    }
}
