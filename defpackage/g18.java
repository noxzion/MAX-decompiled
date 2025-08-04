package defpackage;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class g18 extends MediaBrowser.ConnectionCallback {
    public final /* synthetic */ jj7 a;

    public g18(jj7 jj7Var) {
        this.a = jj7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [mn6] */
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnected() {
        kn6 kn6Var;
        jj7 jj7Var = this.a;
        h18 h18Var = (h18) jj7Var.b;
        int i = 0;
        if (h18Var != null) {
            MediaBrowser mediaBrowser = h18Var.b;
            try {
                Bundle extras = mediaBrowser.getExtras();
                if (extras != null) {
                    extras.getInt("extra_service_version", 0);
                    IBinder binder = extras.getBinder("extra_messenger");
                    if (binder != null) {
                        qe4 qe4Var = new qe4(binder, h18Var.c);
                        h18Var.f = qe4Var;
                        f18 f18Var = h18Var.d;
                        Messenger messenger = new Messenger(f18Var);
                        h18Var.g = messenger;
                        f18Var.getClass();
                        f18Var.c = new WeakReference(messenger);
                        try {
                            Context context = h18Var.a;
                            Bundle bundle = new Bundle();
                            bundle.putString("data_package_name", context.getPackageName());
                            bundle.putInt("data_calling_pid", Process.myPid());
                            bundle.putBundle("data_root_hints", (Bundle) qe4Var.c);
                            qe4Var.E(6, bundle, messenger);
                        } catch (RemoteException unused) {
                        }
                    }
                    IBinder binder2 = extras.getBinder("extra_session_binder");
                    int i2 = oc8.d;
                    if (binder2 == null) {
                        kn6Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder2.queryLocalInterface(IMediaSession.DESCRIPTOR);
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof mn6)) {
                            kn6 kn6Var2 = new kn6();
                            kn6Var2.c = binder2;
                            kn6Var = kn6Var2;
                        } else {
                            kn6Var = (mn6) iInterfaceQueryLocalInterface;
                        }
                    }
                    if (kn6Var != null) {
                        MediaSession.Token sessionToken = mediaBrowser.getSessionToken();
                        oyb.k(sessionToken != null);
                        if (!(sessionToken instanceof MediaSession.Token)) {
                            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
                        }
                        h18Var.h = new uc8(sessionToken, kn6Var);
                    }
                }
            } catch (IllegalStateException unused2) {
            }
        }
        u48 u48Var = (u48) jj7Var.c;
        j18 j18Var = u48Var.h;
        if (j18Var != null) {
            h18 h18Var2 = j18Var.a;
            if (h18Var2.h == null) {
                MediaSession.Token sessionToken2 = h18Var2.b.getSessionToken();
                oyb.k(sessionToken2 != null);
                if (!(sessionToken2 instanceof MediaSession.Token)) {
                    throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
                }
                h18Var2.h = new uc8(sessionToken2, null);
            }
            zo5 zo5Var = new zo5(u48Var, 16, h18Var2.h);
            r38 r38Var = u48Var.b;
            r38Var.G(zo5Var);
            r38Var.X.post(new r48(u48Var, i));
        }
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionFailed() {
        jj7 jj7Var = this.a;
        Object obj = jj7Var.b;
        ((u48) jj7Var.c).b.release();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionSuspended() {
        jj7 jj7Var = this.a;
        h18 h18Var = (h18) jj7Var.b;
        if (h18Var != null) {
            h18Var.f = null;
            h18Var.g = null;
            h18Var.h = null;
            f18 f18Var = h18Var.d;
            f18Var.getClass();
            f18Var.c = new WeakReference(null);
        }
        ((u48) jj7Var.c).b.release();
    }
}
