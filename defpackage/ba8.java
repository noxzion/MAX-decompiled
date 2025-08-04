package defpackage;

import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class ba8 extends nb8 {
    public final String a;
    public final aa8 b;

    public ba8(String str, aa8 aa8Var) {
        this.a = str;
        this.b = aa8Var;
    }

    @Override // defpackage.nb8
    public final void f(int i) throws RemoteException {
        aa8 aa8Var;
        MediaRouter2.RoutingController routingController;
        Messenger messenger;
        String str = this.a;
        if (str == null || (aa8Var = this.b) == null || (routingController = aa8Var.g) == null || routingController.isReleased() || (messenger = aa8Var.h) == null) {
            return;
        }
        int andIncrement = aa8Var.l.getAndIncrement();
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i);
        bundle.putString("routeId", str);
        messageObtain.setData(bundle);
        messageObtain.replyTo = aa8Var.i;
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException | RemoteException unused) {
        }
    }

    @Override // defpackage.nb8
    public final void i(int i) throws RemoteException {
        aa8 aa8Var;
        MediaRouter2.RoutingController routingController;
        Messenger messenger;
        String str = this.a;
        if (str == null || (aa8Var = this.b) == null || (routingController = aa8Var.g) == null || routingController.isReleased() || (messenger = aa8Var.h) == null) {
            return;
        }
        int andIncrement = aa8Var.l.getAndIncrement();
        Message messageObtain = Message.obtain();
        messageObtain.what = 8;
        messageObtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i);
        bundle.putString("routeId", str);
        messageObtain.setData(bundle);
        messageObtain.replyTo = aa8Var.i;
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException | RemoteException unused) {
        }
    }
}
