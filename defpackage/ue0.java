package defpackage;

import android.content.Context;
import kotlinx.coroutines.internal.ContextScope;
import me.leolin.shortcutbadger.ShortcutBadger;

/* loaded from: classes.dex */
public final class ue0 implements pp7 {
    public final Context a;
    public final bv2 b;
    public final xg0 c;
    public final ContextScope o;

    public ue0(Context context, bv2 bv2Var, xg0 xg0Var, pae paeVar, ku3 ku3Var) {
        this.a = context;
        this.b = bv2Var;
        this.c = xg0Var;
        this.o = n1g.a(((n3a) paeVar).a().limitedParallelism(1, "badge-count").plus(ku3Var));
    }

    @Override // defpackage.pp7
    public final void a() {
        ShortcutBadger.removeCount(this.a);
    }
}
