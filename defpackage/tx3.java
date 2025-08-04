package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class tx3 extends kw7 {
    public final RectF v;

    public tx3(ead eadVar, RectF rectF) {
        super(eadVar);
        this.v = rectF;
    }

    @Override // defpackage.kw7, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        ux3 ux3Var = new ux3(this);
        ux3Var.invalidateSelf();
        return ux3Var;
    }

    public tx3(tx3 tx3Var) {
        super(tx3Var);
        this.v = tx3Var.v;
    }
}
