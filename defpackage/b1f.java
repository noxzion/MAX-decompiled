package defpackage;

import android.content.Context;
import one.me.sdk.richvector.EnhancedVectorDrawable;

/* loaded from: classes.dex */
public final class b1f extends EnhancedVectorDrawable implements mhe {
    public final int a;
    public final u16 b;

    public b1f(Context context, int i, u16 u16Var) {
        super(context, i == 1 ? phc.h2 : phc.i2);
        this.a = i;
        this.b = u16Var;
        onThemeChanged(km4.y0.n(context).g());
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        a1f a1fVar = (a1f) this.b.invoke(pdaVar);
        xs7.P(this, "mark_path", a1fVar.a);
        xs7.P(this, "background_path", a1fVar.b);
    }
}
