package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class fzf {
    public static final Set b = Collections.newSetFromMap(new WeakHashMap());
    public final la6 a;

    public fzf(la6 la6Var) {
        this.a = la6Var;
    }

    public final n4g a(n4g n4gVar) {
        la6 la6Var = this.a;
        la6Var.getClass();
        boolean z = true;
        if (!n4gVar.r && !((Boolean) BasePendingResult.s.get()).booleanValue()) {
            z = false;
        }
        n4gVar.r = z;
        qa6 qa6Var = la6Var.y0;
        qa6Var.getClass();
        ozf ozfVar = new ozf(new xzf(n4gVar), qa6Var.x0.get(), la6Var);
        z59 z59Var = qa6Var.B0;
        z59Var.sendMessage(z59Var.obtainMessage(4, ozfVar));
        return n4gVar;
    }
}
