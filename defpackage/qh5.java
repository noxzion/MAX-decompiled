package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;

/* loaded from: classes.dex */
public final /* synthetic */ class qh5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ FirebaseMessaging b;
    public final /* synthetic */ vde c;

    public /* synthetic */ qh5(FirebaseMessaging firebaseMessaging, vde vdeVar, int i) {
        this.a = i;
        this.b = firebaseMessaging;
        this.c = vdeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FirebaseMessaging firebaseMessaging = this.b;
                vde vdeVar = this.c;
                ea6 ea6Var = FirebaseMessaging.k;
                firebaseMessaging.getClass();
                try {
                    mif mifVar = firebaseMessaging.c;
                    mifVar.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("delete", "1");
                    gwf.a(mifVar.e(mifVar.n(z29.h((ih5) mifVar.a), "*", bundle)));
                    ea6 ea6VarC = FirebaseMessaging.c(firebaseMessaging.b);
                    String strD = firebaseMessaging.d();
                    String strH = z29.h(firebaseMessaging.a);
                    synchronized (ea6VarC) {
                        String strF = ea6.F(strD, strH);
                        SharedPreferences.Editor editorEdit = ((SharedPreferences) ea6VarC.b).edit();
                        editorEdit.remove(strF);
                        editorEdit.commit();
                    }
                    vdeVar.b(null);
                    return;
                } catch (Exception e) {
                    vdeVar.a(e);
                    return;
                }
            default:
                vde vdeVar2 = this.c;
                ea6 ea6Var2 = FirebaseMessaging.k;
                FirebaseMessaging firebaseMessaging2 = this.b;
                firebaseMessaging2.getClass();
                try {
                    vdeVar2.b(firebaseMessaging2.a());
                    return;
                } catch (Exception e2) {
                    vdeVar2.a(e2);
                    return;
                }
        }
    }
}
