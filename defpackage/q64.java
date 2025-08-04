package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* loaded from: classes.dex */
public final class q64 implements wm4 {
    public final Resources a;
    public final wm4 b;
    public final wm4 c = null;

    public q64(Resources resources, h54 h54Var) {
        this.a = resources;
        this.b = h54Var;
    }

    @Override // defpackage.wm4
    public final Drawable a(b13 b13Var) {
        try {
            n06.s();
            if (b13Var instanceof CloseableStaticBitmap) {
                CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) b13Var;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.a, closeableStaticBitmap.getUnderlyingBitmap());
                if ((closeableStaticBitmap.getRotationAngle() == 0 || closeableStaticBitmap.getRotationAngle() == -1) && (closeableStaticBitmap.getExifOrientation() == 1 || closeableStaticBitmap.getExifOrientation() == 0)) {
                    return bitmapDrawable;
                }
                return new pga(bitmapDrawable, closeableStaticBitmap.getRotationAngle(), closeableStaticBitmap.getExifOrientation());
            }
            wm4 wm4Var = this.b;
            if (wm4Var != null && wm4Var.b(b13Var)) {
                return wm4Var.a(b13Var);
            }
            wm4 wm4Var2 = this.c;
            if (wm4Var2 != null && wm4Var2.b(b13Var)) {
                return wm4Var2.a(b13Var);
            }
            n06.s();
            return null;
        } finally {
            n06.s();
        }
    }

    @Override // defpackage.wm4
    public final boolean b(b13 b13Var) {
        return true;
    }
}
