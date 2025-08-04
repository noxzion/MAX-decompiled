package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import com.facebook.imagepipeline.nativecode.NativeRoundingFilter;

/* loaded from: classes2.dex */
public final class pha extends ii0 {
    public final /* synthetic */ int c = 1;
    public Object d;

    public pha() {
    }

    @Override // defpackage.k1b
    public final ov0 b() {
        switch (this.c) {
            case 0:
                return new ngd(String.valueOf(((Uri) this.d).hashCode()));
            default:
                if (((ngd) this.d) == null) {
                    this.d = new ngd("RoundAsCirclePostprocessor#AntiAliased");
                }
                return (ngd) this.d;
        }
    }

    @Override // defpackage.ii0
    public final void c(Bitmap bitmap) throws Throwable {
        switch (this.c) {
            case 0:
                Bitmap bitmapT = xs7.t((Uri) this.d);
                if (bitmapT != null) {
                    Canvas canvas = new Canvas(bitmap);
                    float width = bitmap.getWidth() / bitmapT.getWidth();
                    canvas.scale(width, width);
                    canvas.drawBitmap(bitmapT, 0.0f, 0.0f, (Paint) null);
                    break;
                }
                break;
            default:
                NativeRoundingFilter.toCircleFast(bitmap, true);
                break;
        }
    }

    public pha(Uri uri) {
        this.d = uri;
    }

    public /* synthetic */ pha(boolean z) {
    }
}
