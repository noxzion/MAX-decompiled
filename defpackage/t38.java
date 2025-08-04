package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class t38 extends ResultReceiver {
    public final /* synthetic */ int a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t38(int i, Handler handler, Object obj) {
        super(handler);
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        mn6 mn6Var = null;
        switch (this.a) {
            case 0:
                v38 v38Var = (v38) ((WeakReference) this.b).get();
                if (v38Var == null || bundle == null) {
                    return;
                }
                synchronized (v38Var.b) {
                    uc8 uc8Var = v38Var.e;
                    IBinder binder = bundle.getBinder(MediaSessionCompat.KEY_EXTRA_BINDER);
                    int i2 = oc8.d;
                    if (binder != null) {
                        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface(IMediaSession.DESCRIPTOR);
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof mn6)) {
                            kn6 kn6Var = new kn6();
                            kn6Var.c = binder;
                            mn6Var = kn6Var;
                        } else {
                            mn6Var = (mn6) iInterfaceQueryLocalInterface;
                        }
                    }
                    synchronized (uc8Var.a) {
                        uc8Var.c = mn6Var;
                    }
                    uc8 uc8Var2 = v38Var.e;
                    i1f i1fVarK = fja.k(bundle);
                    synchronized (uc8Var2.a) {
                        uc8Var2.o = i1fVarK;
                    }
                    v38Var.a();
                }
                return;
            case 1:
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                ((a4d) this.b).l(new p2d(i, bundle));
                return;
            default:
                ((vde) this.b).d(null);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t38(Handler handler) {
        super(handler);
        this.a = 0;
    }
}
