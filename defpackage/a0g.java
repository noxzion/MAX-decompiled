package defpackage;

import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes.dex */
public final class a0g implements h0g {
    public final /* synthetic */ int a;
    public final /* synthetic */ yha b;

    public /* synthetic */ a0g(yha yhaVar, int i) {
        this.a = i;
        this.b = yhaVar;
    }

    @Override // defpackage.h0g
    public final int a() {
        switch (this.a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }

    @Override // defpackage.h0g
    public final void b() {
        switch (this.a) {
            case 0:
                v2b v2bVar = (v2b) this.b.a;
                v2bVar.getClass();
                try {
                    s4g s4gVar = (s4g) v2bVar.c;
                    s4gVar.H0(s4gVar.G0(), 15);
                    return;
                } catch (RemoteException e) {
                    throw new RuntimeRemoteException(e);
                }
            default:
                v2b v2bVar2 = (v2b) this.b.a;
                v2bVar2.getClass();
                try {
                    s4g s4gVar2 = (s4g) v2bVar2.c;
                    s4gVar2.H0(s4gVar2.G0(), 5);
                    return;
                } catch (RemoteException e2) {
                    throw new RuntimeRemoteException(e2);
                }
        }
    }
}
