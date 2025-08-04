package defpackage;

import android.content.Intent;

/* loaded from: classes.dex */
public final class l37 implements m37 {
    public final Intent a;
    public final int b;
    public final /* synthetic */ r37 c;

    public l37(r37 r37Var, Intent intent, int i) {
        this.c = r37Var;
        this.a = intent;
        this.b = i;
    }

    @Override // defpackage.m37
    public final void a() {
        this.c.stopSelf(this.b);
    }

    @Override // defpackage.m37
    public final Intent getIntent() {
        return this.a;
    }
}
