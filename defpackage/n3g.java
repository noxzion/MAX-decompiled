package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class n3g extends m4g {
    public final /* synthetic */ int b = 1;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3g(g4g g4gVar, vde vdeVar, vde vdeVar2) {
        super(vdeVar);
        this.c = vdeVar2;
        this.o = g4gVar;
    }

    @Override // defpackage.m4g
    public final void a() throws RemoteException {
        HashMap map;
        IInterface k2gVar = null;
        switch (this.b) {
            case 0:
                try {
                    g4g g4gVar = (g4g) this.o;
                    o3g o3gVar = (o3g) g4gVar.a.m;
                    String str = g4gVar.b;
                    Bundle bundle = new Bundle();
                    HashMap map2 = l4g.a;
                    synchronized (l4g.class) {
                        map = l4g.a;
                        map.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
                    if (map.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
                    }
                    if (map.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
                    }
                    g4g g4gVar2 = (g4g) this.o;
                    vde vdeVar = (vde) this.c;
                    String str2 = g4gVar2.b;
                    a4g a4gVar = new a4g(g4gVar2, vdeVar);
                    k2g k2gVar2 = (k2g) o3gVar;
                    k2gVar2.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    parcelObtain.writeString(str);
                    int i = y1g.a;
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(a4gVar);
                    try {
                        k2gVar2.c.transact(2, parcelObtain, null, 1);
                        parcelObtain.recycle();
                        return;
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    g4g g4gVar3 = (g4g) this.o;
                    mj4 mj4Var = g4g.c;
                    Object[] objArr = {g4gVar3.b};
                    if (Log.isLoggable("PlayCore", 6)) {
                        mj4.d(mj4Var.a, "error requesting in-app review for %s", objArr);
                    } else {
                        mj4Var.getClass();
                    }
                    ((vde) this.c).c(new RuntimeException(e));
                    return;
                }
            default:
                int i2 = w2g.d;
                IBinder iBinder = (IBinder) this.c;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    k2gVar = iInterfaceQueryLocalInterface instanceof o3g ? (o3g) iInterfaceQueryLocalInterface : new k2g(iBinder);
                }
                a6g a6gVar = (a6g) this.o;
                f6g f6gVar = (f6g) a6gVar.b;
                f6gVar.m = k2gVar;
                mj4 mj4Var2 = f6gVar.b;
                mj4Var2.b("linkToDeath", new Object[0]);
                try {
                    f6gVar.m.asBinder().linkToDeath(f6gVar.j, 0);
                } catch (RemoteException unused) {
                    Object[] objArr2 = new Object[0];
                    if (Log.isLoggable("PlayCore", 6)) {
                        mj4.d(mj4Var2.a, "linkToDeath failed", objArr2);
                    } else {
                        mj4Var2.getClass();
                    }
                }
                f6g f6gVar2 = (f6g) a6gVar.b;
                f6gVar2.g = false;
                Iterator it = f6gVar2.d.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                f6gVar2.d.clear();
                return;
        }
    }

    public n3g(a6g a6gVar, IBinder iBinder) {
        this.c = iBinder;
        this.o = a6gVar;
    }
}
