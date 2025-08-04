package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e6g extends j5g {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ a6g c;

    public e6g(a6g a6gVar, IBinder iBinder) {
        this.c = a6gVar;
        this.b = iBinder;
    }

    @Override // defpackage.j5g
    public final void a() throws RemoteException {
        m3g j2gVar;
        a6g a6gVar = this.c;
        r6g r6gVar = (r6g) a6gVar.b;
        int i = c3g.d;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            j2gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            j2gVar = iInterfaceQueryLocalInterface instanceof m3g ? (m3g) iInterfaceQueryLocalInterface : new j2g(iBinder);
        }
        r6gVar.m = j2gVar;
        r6g r6gVar2 = (r6g) a6gVar.b;
        r6gVar2.b.b("linkToDeath", new Object[0]);
        try {
            r6gVar2.m.asBinder().linkToDeath(r6gVar2.j, 0);
        } catch (RemoteException unused) {
            Object[] objArr = new Object[0];
            boolean zIsLoggable = Log.isLoggable("PlayCore", 6);
            o15 o15Var = r6gVar2.b;
            if (zIsLoggable) {
                o15.c(o15Var.a, "linkToDeath failed", objArr);
            } else {
                o15Var.getClass();
            }
        }
        r6gVar2.g = false;
        Iterator it = r6gVar2.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        r6gVar2.d.clear();
    }
}
