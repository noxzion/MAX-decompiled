package defpackage;

import com.google.firebase.messaging.FirebaseMessaging;

/* loaded from: classes.dex */
public final /* synthetic */ class ph5 implements tx9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ ph5(FirebaseMessaging firebaseMessaging, int i) {
        this.a = i;
        this.b = firebaseMessaging;
    }

    @Override // defpackage.tx9
    public final void a(Object obj) throws NumberFormatException {
        boolean z;
        switch (this.a) {
            case 0:
                xme xmeVar = (xme) obj;
                if (!this.b.e.k() || xmeVar.h.a() == null) {
                    return;
                }
                synchronized (xmeVar) {
                    z = xmeVar.g;
                }
                if (z) {
                    return;
                }
                xmeVar.f(0L);
                return;
            default:
                h13 h13Var = (h13) obj;
                ea6 ea6Var = FirebaseMessaging.k;
                FirebaseMessaging firebaseMessaging = this.b;
                firebaseMessaging.getClass();
                if (h13Var != null) {
                    h2g.q(h13Var.a);
                    firebaseMessaging.f();
                    return;
                }
                return;
        }
    }
}
