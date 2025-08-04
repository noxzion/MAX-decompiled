package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class t4g implements c1g {
    public final vbe a;

    public t4g(vbe vbeVar) {
        this.a = vbeVar;
    }

    @Override // defpackage.c1g
    public final Object n() {
        Context context = (Context) this.a.a;
        if (context != null) {
            return context;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
