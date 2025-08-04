package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.SparseArray;

/* loaded from: classes.dex */
public final class s7c implements IBinder.DeathRecipient {
    public final Messenger a;
    public final qc b;
    public final Messenger c;
    public int f;
    public int g;
    public final /* synthetic */ x7c i;
    public int d = 1;
    public int e = 1;
    public final SparseArray h = new SparseArray();

    public s7c(x7c x7cVar, Messenger messenger) {
        this.i = x7cVar;
        this.a = messenger;
        qc qcVar = new qc(this);
        this.b = qcVar;
        this.c = new Messenger(qcVar);
    }

    public final void a(int i) {
        int i2 = this.d;
        this.d = i2 + 1;
        b(5, i2, i, null, null);
    }

    public final boolean b(int i, int i2, int i3, Bundle bundle, Bundle bundle2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.arg1 = i2;
        messageObtain.arg2 = i3;
        messageObtain.obj = bundle;
        messageObtain.setData(bundle2);
        messageObtain.replyTo = this.c;
        try {
            this.a.send(messageObtain);
            return true;
        } catch (DeadObjectException | RemoteException unused) {
            return false;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.i.y0.post(new r7c(this, 1));
    }

    public final void c(int i, int i2) {
        Bundle bundleG = wn6.g(i2, "volume");
        int i3 = this.d;
        this.d = i3 + 1;
        b(7, i3, i, null, bundleG);
    }

    public final void d(int i, int i2) {
        Bundle bundleG = wn6.g(i2, "volume");
        int i3 = this.d;
        this.d = i3 + 1;
        b(8, i3, i, null, bundleG);
    }
}
