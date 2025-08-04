package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class mr implements xm4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nr b;

    public mr(nr nrVar, int i) {
        this.b = nrVar;
        this.a = i;
    }

    @Override // defpackage.xm4
    public final Drawable f(Drawable drawable) {
        return this.b.b(drawable, this.a);
    }

    @Override // defpackage.xm4
    public final Drawable j() {
        return this.b.a(this.a);
    }
}
