package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class f94 implements h28 {
    public final Context a;

    public /* synthetic */ f94(Context context) {
        this.a = context;
    }

    @Override // defpackage.h28
    public j28 b(f28 f28Var) {
        Context context;
        int i = oze.a;
        if (i < 23 || (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            return new lk9().b(f28Var);
        }
        int iG = c49.g(f28Var.c.n);
        ez3.M("Creating an asynchronous MediaCodec adapter for track type " + oze.H(iG));
        ud udVar = new ud(iG);
        udVar.b = true;
        return udVar.b(f28Var);
    }
}
