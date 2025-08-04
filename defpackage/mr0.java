package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class mr0 extends hi0 implements cn0 {
    public mr0(lk9 lk9Var, h0b h0bVar, mk9 mk9Var) {
        super(lk9Var, h0bVar, mk9Var);
        this.y0 = false;
        lk9Var.getClass();
        mk9Var.getClass();
    }

    @Override // defpackage.hi0
    public final Object a(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
    }

    @Override // defpackage.hi0
    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        bitmap.recycle();
    }

    @Override // defpackage.hi0
    public final int e(int i) {
        return i;
    }

    @Override // defpackage.hi0
    public final int f(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return bitmap.getAllocationByteCount();
    }

    @Override // defpackage.hi0
    public final int h(int i) {
        return i;
    }

    @Override // defpackage.hi0
    public final Object i(kr0 kr0Var) {
        Bitmap bitmap = (Bitmap) super.i(kr0Var);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    @Override // defpackage.hi0
    public final boolean k(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return !bitmap.isRecycled() && bitmap.isMutable();
    }
}
