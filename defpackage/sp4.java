package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class sp4 implements cn0 {
    @Override // defpackage.nbc
    public final void g(Object obj) {
        ((Bitmap) obj).recycle();
    }

    @Override // defpackage.e0b
    public final Object get(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
    }
}
