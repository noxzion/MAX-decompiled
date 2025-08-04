package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class bk7 implements wm4 {
    @Override // defpackage.wm4
    public final Drawable a(b13 b13Var) {
        r54 r54Var = b13Var instanceof r54 ? (r54) b13Var : null;
        if (r54Var != null) {
            return r54Var.J();
        }
        return null;
    }

    @Override // defpackage.wm4
    public final boolean b(b13 b13Var) {
        return b13Var instanceof r54;
    }
}
