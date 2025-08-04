package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class n2g extends bzf {
    public a d;
    public final int e;

    public n2g(a aVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 4);
        this.d = aVar;
        this.e = i;
    }

    @Override // defpackage.bzf
    public final boolean H0(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) e2g.a(parcel, Bundle.CREATOR);
            e2g.b(parcel);
            a24.p(this.d, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar = this.d;
            aVar.getClass();
            q3g q3gVar = new q3g(aVar, i2, strongBinder, bundle);
            p1g p1gVar = aVar.X;
            p1gVar.sendMessage(p1gVar.obtainMessage(1, this.e, -1, q3gVar));
            this.d = null;
        } else if (i == 2) {
            parcel.readInt();
            e2g.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i3 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            p4g p4gVar = (p4g) e2g.a(parcel, p4g.CREATOR);
            e2g.b(parcel);
            a aVar2 = this.d;
            a24.p(aVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            a24.o(p4gVar);
            aVar2.J0 = p4gVar;
            if (aVar2.t()) {
                ud3 ud3Var = p4gVar.o;
                nfc nfcVarO = nfc.o();
                ofc ofcVar = ud3Var == null ? null : ud3Var.a;
                synchronized (nfcVarO) {
                    if (ofcVar == null) {
                        ofcVar = nfc.o;
                    } else {
                        ofc ofcVar2 = (ofc) nfcVarO.b;
                        if (ofcVar2 == null || ofcVar2.a < ofcVar.a) {
                        }
                    }
                    nfcVarO.b = ofcVar;
                }
            }
            Bundle bundle2 = p4gVar.a;
            a24.p(this.d, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar3 = this.d;
            aVar3.getClass();
            q3g q3gVar2 = new q3g(aVar3, i3, strongBinder2, bundle2);
            p1g p1gVar2 = aVar3.X;
            p1gVar2.sendMessage(p1gVar2.obtainMessage(1, this.e, -1, q3gVar2));
            this.d = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
