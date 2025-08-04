package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;

/* loaded from: classes.dex */
public final class sz3 implements wm0 {
    public static final p3e o = am7.v(new d93(1));
    public final rh7 a;
    public final nz3 b;
    public final BitmapFactory.Options c;

    /* JADX WARN: Illegal instructions before constructor call */
    public sz3(Context context) {
        rh7 rh7Var = (rh7) o.get();
        oyb.l(rh7Var);
        this(rh7Var, new f64(context), null);
    }

    @Override // defpackage.wm0
    public final ch7 c(Uri uri) {
        return ((g69) this.a).a(new rz3(this, 1, uri));
    }

    @Override // defpackage.wm0
    public final ch7 n(byte[] bArr) {
        return ((g69) this.a).a(new rz3(this, 0, bArr));
    }

    public sz3(rh7 rh7Var, f64 f64Var, BitmapFactory.Options options) {
        this.a = rh7Var;
        this.b = f64Var;
        this.c = options;
    }
}
