package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* loaded from: classes2.dex */
public final class yie {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public float f = 1.0f;
    public Paint g;
    public final r7e h;
    public final Shader.TileMode i;
    public boolean j;

    public yie(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i;
        this.e = i2;
        Paint paint = new Paint(2);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.g = paint;
        this.h = new r7e(new q6e(0, this));
        this.i = Shader.TileMode.REPEAT;
    }
}
