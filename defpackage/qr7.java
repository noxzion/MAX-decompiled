package defpackage;

import com.jakewharton.processphoenix.ProcessPhoenix;
import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;

/* loaded from: classes.dex */
public final class qr7 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ MainActivity Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr7(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.Y = mainActivity;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        qr7 qr7Var = (qr7) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        qr7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qr7 qr7Var = new qr7(this.Y, continuation);
        qr7Var.X = ((Boolean) obj).booleanValue();
        return qr7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (this.X) {
            ProcessPhoenix.b(this.Y);
        }
        return jue.a;
    }
}
