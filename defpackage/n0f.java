package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* loaded from: classes.dex */
public final class n0f extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public n0f(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        o0f o0fVar = new o0f();
        o0fVar.a = (VectorDrawable) this.a.newDrawable();
        return o0fVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        o0f o0fVar = new o0f();
        o0fVar.a = (VectorDrawable) this.a.newDrawable(resources);
        return o0fVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        o0f o0fVar = new o0f();
        o0fVar.a = (VectorDrawable) this.a.newDrawable(resources, theme);
        return o0fVar;
    }
}
