package defpackage;

import com.google.firebase.messaging.FirebaseMessaging;
import java.util.concurrent.Executors;
import kotlin.coroutines.Continuation;
import one.me.sdk.vendor.StoreServicesInfo$ServicesNotAvailableException;

/* loaded from: classes2.dex */
public final class x8e extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b9e Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8e(b9e b9eVar, Continuation continuation) {
        super(2, continuation);
        this.Y = b9eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((x8e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new x8e(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        FirebaseMessaging firebaseMessaging;
        n6g n6gVarO;
        int i = 0;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        jue jueVar = jue.a;
        b9e b9eVar = this.Y;
        if (i2 == 0) {
            wx3.H(obj);
            ezd ezdVarG = b9eVar.g();
            this.X = 1;
            fb6 fb6Var = (fb6) ezdVarG;
            if (!fb6Var.a()) {
                throw new StoreServicesInfo$ServicesNotAvailableException();
            }
            cjc cjcVar = new cjc(urd.y(this));
            ea6 ea6Var = FirebaseMessaging.k;
            synchronized (FirebaseMessaging.class) {
                firebaseMessaging = FirebaseMessaging.getInstance(ih5.b());
            }
            if (firebaseMessaging.e() == null) {
                n6gVarO = gwf.o(null);
            } else {
                vde vdeVar = new vde();
                Executors.newSingleThreadExecutor(new zf9("Firebase-Messaging-Network-Io", 0)).execute(new qh5(firebaseMessaging, vdeVar, i));
                n6gVarO = vdeVar.a;
            }
            n6gVarO.i(new nu7(cjcVar, fb6Var));
            Object objA = cjcVar.a();
            if (objA != pu3Var) {
                objA = jueVar;
            }
            if (objA == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        ((lqc) b9eVar.b()).l("user.fcmToken", null);
        ((lqc) b9eVar.b()).l("user.pushDeviceType", null);
        return jueVar;
    }
}
