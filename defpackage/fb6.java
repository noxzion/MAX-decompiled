package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import one.me.sdk.vendor.StoreServicesInfo$ServicesNotAvailableException;

/* loaded from: classes2.dex */
public final class fb6 implements ezd {
    public final Context a;
    public final r7e c;
    public final String b = fb6.class.getName();
    public int d = -1;
    public int e = -1;
    public final String f = "Google Play Services";

    public fb6(Context context, t97 t97Var, t97 t97Var2) {
        this.a = context;
        this.c = new r7e(new k61(this, t97Var2, t97Var, 2));
    }

    public final boolean a() {
        if (this.d == -1) {
            this.d = ma6.d.b(this.a, na6.a);
        }
        return this.d == 0;
    }

    public final Object b(z8e z8eVar) throws StoreServicesInfo$ServicesNotAvailableException {
        FirebaseMessaging firebaseMessaging;
        if (!a()) {
            throw new StoreServicesInfo$ServicesNotAvailableException();
        }
        cjc cjcVar = new cjc(urd.y(z8eVar));
        ea6 ea6Var = FirebaseMessaging.k;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = FirebaseMessaging.getInstance(ih5.b());
        }
        firebaseMessaging.getClass();
        vde vdeVar = new vde();
        firebaseMessaging.f.execute(new qh5(firebaseMessaging, vdeVar, 1));
        vdeVar.a.i(new mn(this, cjcVar, false, 18));
        return cjcVar.a();
    }
}
