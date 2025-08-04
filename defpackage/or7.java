package defpackage;

import android.content.Intent;
import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;
import one.me.android.deeplink.LinkInterceptorActivity;

/* loaded from: classes.dex */
public final class or7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MainActivity Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or7(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.Y = mainActivity;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        or7 or7Var = (or7) n((ne7) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        or7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        or7 or7Var = new or7(this.Y, continuation);
        or7Var.X = obj;
        return or7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ne7 ne7Var = (ne7) this.X;
        int i = LinkInterceptorActivity.O0;
        MainActivity mainActivity = this.Y;
        Intent intent = new Intent(mainActivity, (Class<?>) LinkInterceptorActivity.class);
        intent.putExtra("link:result", ne7Var);
        mainActivity.startActivity(intent);
        g37 g37Var = mainActivity.d1;
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        mainActivity.d1 = null;
        return jue.a;
    }
}
