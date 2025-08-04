package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;

/* loaded from: classes.dex */
public final class r18 implements Runnable {
    public final /* synthetic */ Bundle X;
    public final /* synthetic */ x3a Y;
    public final /* synthetic */ u18 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int o;

    public r18(int i, int i2, v18 v18Var, x3a x3aVar, Bundle bundle, String str) {
        this.Y = x3aVar;
        this.a = v18Var;
        this.b = str;
        this.c = i;
        this.o = i2;
        this.X = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        u18 u18Var = this.a;
        IBinder binder = ((v18) u18Var).a.getBinder();
        x3a x3aVar = this.Y;
        ((wd8) x3aVar.b).X.remove(binder);
        l18 l18Var = new l18((wd8) x3aVar.b, this.b, this.c, this.o, (v18) u18Var);
        wd8 wd8Var = (wd8) x3aVar.b;
        wd8Var.Y = l18Var;
        nu7 nu7VarB = wd8Var.b(this.X);
        wd8Var.Y = null;
        if (nu7VarB == null) {
            try {
                ((v18) u18Var).a(2, null);
                return;
            } catch (RemoteException unused) {
                return;
            }
        }
        try {
            wd8Var.X.put(binder, l18Var);
            binder.linkToDeath(l18Var, 0);
            uc8 uc8Var = wd8Var.w0;
            if (uc8Var != null) {
                Bundle bundle = (Bundle) nu7VarB.b;
                v18 v18Var = (v18) u18Var;
                v18Var.getClass();
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putInt("extra_service_version", 2);
                Bundle bundle2 = new Bundle();
                bundle2.putString("data_media_item_id", "androidx.media3.session.MediaLibraryService");
                bundle2.putParcelable("data_media_session_token", wa7.a(uc8Var, MediaSessionCompat.Token.CREATOR));
                bundle2.putBundle("data_root_hints", bundle);
                v18Var.a(1, bundle2);
            }
        } catch (RemoteException unused2) {
            wd8Var.X.remove(binder);
        }
    }
}
