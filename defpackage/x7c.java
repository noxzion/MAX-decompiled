package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class x7c extends ob8 implements ServiceConnection {
    public static final boolean F0 = Log.isLoggable("MediaRouteProviderProxy", 3);
    public boolean A0;
    public boolean B0;
    public s7c C0;
    public boolean D0;
    public ss8 E0;
    public final ComponentName x0;
    public final z59 y0;
    public final ArrayList z0;

    public x7c(Context context, ComponentName componentName) {
        super(context, new lv1(22, componentName));
        this.z0 = new ArrayList();
        this.x0 = componentName;
        this.y0 = new z59();
    }

    @Override // defpackage.ob8
    public final mb8 c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
        }
        pb8 pb8Var = this.Z;
        if (pb8Var != null) {
            List list = pb8Var.c;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((ta8) list.get(i)).c().equals(str)) {
                    v7c v7cVar = new v7c(this, str);
                    this.z0.add(v7cVar);
                    if (this.D0) {
                        v7cVar.b(this.C0);
                    }
                    m();
                    return v7cVar;
                }
            }
        }
        return null;
    }

    @Override // defpackage.ob8
    public final nb8 d(String str) {
        if (str != null) {
            return j(str, null);
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    @Override // defpackage.ob8
    public final nb8 e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return j(str, str2);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    @Override // defpackage.ob8
    public final void f(va8 va8Var) {
        if (this.D0) {
            s7c s7cVar = this.C0;
            int i = s7cVar.d;
            s7cVar.d = i + 1;
            s7cVar.b(10, i, 0, va8Var != null ? va8Var.a : null, null);
        }
        m();
    }

    public final void i() {
        if (this.B0) {
            return;
        }
        boolean z = F0;
        if (z) {
            toString();
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.x0);
        try {
            boolean zBindService = this.a.bindService(intent, this, 4097);
            this.B0 = zBindService;
            if (zBindService || !z) {
                return;
            }
            toString();
        } catch (SecurityException unused) {
            if (z) {
                toString();
            }
        }
    }

    public final w7c j(String str, String str2) {
        pb8 pb8Var = this.Z;
        if (pb8Var == null) {
            return null;
        }
        List list = pb8Var.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ta8) list.get(i)).c().equals(str)) {
                w7c w7cVar = new w7c(this, str, str2);
                this.z0.add(w7cVar);
                if (this.D0) {
                    w7cVar.b(this.C0);
                }
                m();
                return w7cVar;
            }
        }
        return null;
    }

    public final void k() {
        if (this.C0 != null) {
            g(null);
            this.D0 = false;
            ArrayList arrayList = this.z0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((t7c) arrayList.get(i)).c();
            }
            s7c s7cVar = this.C0;
            s7cVar.b(2, 0, 0, null, null);
            s7cVar.b.b.clear();
            s7cVar.a.getBinder().unlinkToDeath(s7cVar, 0);
            s7cVar.i.y0.post(new r7c(s7cVar, 0));
            this.C0 = null;
        }
    }

    public final void l() {
        if (this.B0) {
            if (F0) {
                toString();
            }
            this.B0 = false;
            k();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException unused) {
                toString();
            }
        }
    }

    public final void m() {
        if (!this.A0 || (this.X == null && this.z0.isEmpty())) {
            l();
        } else {
            i();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
        boolean z = F0;
        if (z) {
            toString();
        }
        if (this.B0) {
            k();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        s7c s7cVar = new s7c(this, messenger);
                        int i = s7cVar.d;
                        s7cVar.d = i + 1;
                        s7cVar.g = i;
                        if (s7cVar.b(1, i, 4, null, null)) {
                            try {
                                s7cVar.a.getBinder().linkToDeath(s7cVar, 0);
                                this.C0 = s7cVar;
                                return;
                            } catch (RemoteException unused) {
                                s7cVar.binderDied();
                            }
                        }
                        if (z) {
                            toString();
                            return;
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            toString();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (F0) {
            toString();
        }
        k();
    }

    public final String toString() {
        return "Service connection " + this.x0.flattenToShortString();
    }
}
