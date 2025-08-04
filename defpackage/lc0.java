package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class lc0 {
    public static final int j;
    public static final jc0 k = new jc0(20);
    public final w6a a;
    public final t52 b;
    public final pc0 c;
    public final tf3 d;
    public final String e;
    public final CharSequence f;
    public final Long g;
    public final int h;
    public final boolean i;

    static {
        int dimension = (int) Resources.getSystem().getDimension(R.dimen.notification_large_icon_width);
        if (dimension == 0) {
            dimension = Math.round(64 * Resources.getSystem().getDisplayMetrics().density);
        }
        j = dimension;
    }

    public lc0(w6a w6aVar, t52 t52Var, pc0 pc0Var, CharSequence charSequence) {
        this.h = -1;
        this.a = w6aVar;
        this.c = pc0Var;
        this.f = charSequence;
        this.g = null;
        this.i = false;
        this.b = t52Var;
    }

    public static Bitmap a(Context context, w6a w6aVar, t52 t52Var, pc0 pc0Var, tf3 tf3Var, String str, String str2, qmc qmcVar) throws InterruptedException {
        int i = j;
        lc0 lc0Var = str != null ? new lc0(w6aVar, t52Var, pc0Var, str) : tf3Var != null ? new lc0(w6aVar, t52Var, pc0Var, tf3Var) : new lc0(w6aVar, t52Var, pc0Var, (CharSequence) null);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (lc0Var.b(str2) == null) {
            Drawable drawableC = lc0Var.c(context);
            drawableC.setBounds(0, 0, i, i);
            drawableC.draw(canvas);
        } else {
            ov9 ov9VarR = new n73(2, new ic0(lc0Var, str2, i, context)).r(qmcVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Objects.requireNonNull(timeUnit, "unit is null");
            iu7.a0(new xv9(ov9VarR, 1000L, timeUnit, qmcVar), new hc0(i, 0, canvas), new ic0(canvas, lc0Var, context, i), z3d.i);
        }
        return bitmapCreateBitmap;
    }

    public final Uri b(String str) {
        String str2 = this.e;
        if (str2 != null) {
            return at7.x(str2);
        }
        fj0 fj0Var = fj0.c;
        tf3 tf3Var = this.d;
        if (tf3Var != null) {
            return at7.x(tf3Var.q(str, fj0Var));
        }
        return null;
    }

    public final Drawable c(Context context) {
        int i;
        tf3 tf3Var = this.d;
        Bitmap bitmap = tf3Var != null ? (Bitmap) k.get(Long.valueOf(tf3Var.n() ^ this.b.J())) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                return new BitmapDrawable(context.getResources(), bitmap.copy(bitmap.getConfig(), false));
            } catch (Throwable th) {
                udd.S("lc0", "couldnt use cached bitmap", th);
            }
        }
        if (this.e != null && (i = this.h) != -1) {
            return gq3.b(context, i);
        }
        boolean z = this.i;
        w6a w6aVar = this.a;
        pc0 pc0Var = this.c;
        if (tf3Var != null) {
            return new qc0(pc0Var, tf3Var, z);
        }
        CharSequence charSequence = this.f;
        if (r1g.p(charSequence)) {
            return gq3.b(context, 0);
        }
        Long l = this.g;
        if (l == null || l.longValue() == 0) {
            return new qc0(pc0Var, w6aVar, charSequence);
        }
        return new qc0(this.c, this.a, this.f, l.longValue(), this.i);
    }

    public lc0(w6a w6aVar, t52 t52Var, pc0 pc0Var, tf3 tf3Var) {
        this.g = null;
        this.h = -1;
        this.a = w6aVar;
        this.c = pc0Var;
        this.d = tf3Var;
        this.b = t52Var;
    }

    public lc0(w6a w6aVar, t52 t52Var, pc0 pc0Var, String str) {
        this.g = null;
        this.a = w6aVar;
        this.c = pc0Var;
        this.e = str;
        this.h = 0;
        this.b = t52Var;
    }
}
