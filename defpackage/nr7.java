package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;

/* loaded from: classes.dex */
public final class nr7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MainActivity Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr7(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.Y = mainActivity;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nr7) n((Uri) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nr7 nr7Var = new nr7(this.Y, continuation);
        nr7Var.X = obj;
        return nr7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Uri uri = (Uri) this.X;
        String name = this.Y.getClass().getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "handle mytracker link " + uri, null);
        }
        return ((ef7) ((ff7) o2a.a.getAccessor().c(ff7.class)).b.getValue()).e(uri);
    }
}
