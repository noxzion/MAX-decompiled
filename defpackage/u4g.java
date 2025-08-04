package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class u4g implements IBinder.DeathRecipient {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u4g(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                f6g f6gVar = (f6g) obj;
                f6gVar.b.b("reportBinderDeath", new Object[0]);
                hr1.r(f6gVar.i.get());
                f6gVar.b.b("%s : Binder has died.", f6gVar.c);
                Iterator it = f6gVar.d.iterator();
                while (it.hasNext()) {
                    m4g m4gVar = (m4g) it.next();
                    RemoteException remoteException = new RemoteException(String.valueOf(f6gVar.c).concat(" : Binder has died."));
                    vde vdeVar = m4gVar.a;
                    if (vdeVar != null) {
                        vdeVar.c(remoteException);
                    }
                }
                f6gVar.d.clear();
                synchronized (f6gVar.f) {
                    f6gVar.c();
                }
                return;
            default:
                r6g r6gVar = (r6g) obj;
                r6gVar.b.b("reportBinderDeath", new Object[0]);
                hr1.r(r6gVar.i.get());
                r6gVar.b.b("%s : Binder has died.", r6gVar.c);
                Iterator it2 = r6gVar.d.iterator();
                while (it2.hasNext()) {
                    j5g j5gVar = (j5g) it2.next();
                    RemoteException remoteException2 = new RemoteException(String.valueOf(r6gVar.c).concat(" : Binder has died."));
                    vde vdeVar2 = j5gVar.a;
                    if (vdeVar2 != null) {
                        vdeVar2.c(remoteException2);
                    }
                }
                r6gVar.d.clear();
                synchronized (r6gVar.f) {
                    r6gVar.d();
                }
                return;
        }
    }
}
