package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* loaded from: classes.dex */
public final class dk7 implements iq6 {
    public final Context a;
    public final zr7 b;

    public dk7(Context context, zr7 zr7Var) {
        this.a = context;
        this.b = zr7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.iq6
    public final b13 a(ax4 ax4Var, int i, tjb tjbVar, gq6 gq6Var) {
        Context context = this.a;
        try {
            String str = ax4Var.z0;
            if (str == null) {
                throw new IllegalStateException("No source in encoded image".toString());
            }
            Drawable drawableB = gq3.b(context, Integer.parseInt(Uri.parse(str).getPathSegments().get(0)));
            mhe mheVar = drawableB instanceof mhe ? (mhe) drawableB : null;
            s59 s59Var = km4.y0;
            if (mheVar != null) {
                mheVar.onThemeChanged(s59Var.n(context).g());
            }
            if (drawableB != 0) {
                return new r54(drawableB, (t0c) s59Var.n(context).x0, this.b);
            }
            return null;
        } catch (Throwable th) {
            m75.c("DrawableImageDecoder", "Cannot decode drawable", th);
            return null;
        }
    }
}
