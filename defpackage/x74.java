package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class x74 implements i83 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pjb b;

    public /* synthetic */ x74(pjb pjbVar, int i) {
        this.a = i;
        this.b = pjbVar;
    }

    @Override // defpackage.i83
    public final Object h(uwb uwbVar) {
        switch (this.a) {
            case 0:
                return new z74((Context) uwbVar.a(Context.class), ((ih5) uwbVar.a(ih5.class)).c(), uwbVar.b(pjb.a(gf6.class)), uwbVar.c(dc4.class), (Executor) uwbVar.f(this.b));
            default:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(this.b, uwbVar);
        }
    }
}
