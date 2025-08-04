package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class nt7 {
    public static final /* synthetic */ int t = 0;
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final HashMap c = new HashMap();
    public final mod d;
    public final st7 e;
    public final qmc f;
    public final g02 g;
    public final qr4 h;
    public final zl3 i;
    public final j67 j;
    public final j67 k;
    public final j67 l;
    public final j67 m;
    public pn1 n;
    public nfc o;
    public pn1 p;
    public long q;
    public pn1 r;
    public gvf s;

    public nt7(mod modVar, st7 st7Var, qmc qmcVar, g02 g02Var, qr4 qr4Var, zl3 zl3Var, j67 j67Var, j67 j67Var2, j67 j67Var3, j67 j67Var4) {
        this.d = modVar;
        this.e = st7Var;
        this.f = qmcVar;
        this.g = g02Var;
        this.h = qr4Var;
        this.i = zl3Var;
        this.j = j67Var;
        this.k = j67Var2;
        this.l = j67Var3;
        this.m = j67Var4;
    }

    public final void a() {
        gvf gvfVar = this.s;
        if (gvfVar == null) {
            return;
        }
        ly2 ly2Var = (ly2) gvfVar.b;
        ly2Var.getClass();
        try {
            z4g z4gVar = (z4g) ly2Var.a;
            z4gVar.H0(z4gVar.G0(), 1);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void b() {
        c();
        nfc nfcVar = this.o;
        if (nfcVar == null) {
            return;
        }
        a0b a0bVar = (a0b) nfcVar.b;
        a0bVar.getClass();
        try {
            i1g i1gVar = (i1g) a0bVar.a;
            i1gVar.H0(i1gVar.G0(), 1);
            this.o = null;
            this.q = 0L;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void c() {
        tic.b(this.p);
        tic.b(this.r);
        LinkedHashMap linkedHashMap = this.b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((sh0) it.next()).a.q();
        }
        linkedHashMap.clear();
    }

    public final void d(double d, double d2, Float f, Float f2, Float f3) {
        su1 su1Var = (su1) this.k.b();
        LatLng latLng = new LatLng(d, d2);
        ru1 ru1Var = su1Var.a;
        ru1Var.c = latLng;
        ru1Var.a = f.floatValue();
        ru1Var.b = f2.floatValue();
        float fFloatValue = f3.floatValue();
        ru1Var.getClass();
        CameraPosition cameraPosition = new CameraPosition((LatLng) ru1Var.c, ru1Var.a, ru1Var.b, fFloatValue);
        this.g.getClass();
        try {
            m1g m1gVar = mt0.i;
            a24.p(m1gVar, "CameraUpdateFactory is not initialized");
            Parcel parcelG0 = m1gVar.G0();
            u1g.b(parcelG0, cameraPosition);
            Parcel parcelR = m1gVar.R(parcelG0, 7);
            un6 un6VarK0 = ks9.K0(parcelR.readStrongBinder());
            parcelR.recycle();
            e(new gvf(6, new mod(un6VarK0)), false);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void e(gvf gvfVar, boolean z) {
        mod modVar = (mod) gvfVar.b;
        mod modVar2 = this.d;
        if (!z) {
            modVar2.getClass();
            qe4 qe4Var = (qe4) modVar2.b;
            qe4Var.getClass();
            try {
                a24.p(modVar, "CameraUpdate must not be null.");
                x3g x3gVar = (x3g) qe4Var.b;
                un6 un6Var = (un6) modVar.b;
                Parcel parcelG0 = x3gVar.G0();
                u1g.c(parcelG0, un6Var);
                x3gVar.H0(parcelG0, 4);
                return;
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
        modVar2.getClass();
        qe4 qe4Var2 = (qe4) modVar2.b;
        qe4Var2.getClass();
        try {
            a24.p(modVar, "CameraUpdate must not be null.");
            x3g x3gVar2 = (x3g) qe4Var2.b;
            un6 un6Var2 = (un6) modVar.b;
            Parcel parcelG02 = x3gVar2.G0();
            u1g.c(parcelG02, un6Var2);
            parcelG02.writeInt(800);
            parcelG02.writeStrongBinder(null);
            x3gVar2.H0(parcelG02, 7);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void f(int i) {
        int i2;
        mod modVar = this.d;
        modVar.getClass();
        if (i != 0) {
            i2 = 1;
            if (i != 1) {
                int i3 = 2;
                if (i != 2) {
                    i3 = 3;
                    if (i != 3) {
                        i3 = 4;
                        if (i != 4) {
                            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unknown tam map type = %d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
                        }
                    }
                }
                i2 = i3;
            }
        } else {
            i2 = 0;
        }
        qe4 qe4Var = (qe4) modVar.b;
        qe4Var.getClass();
        try {
            x3g x3gVar = (x3g) qe4Var.b;
            Parcel parcelG0 = x3gVar.G0();
            parcelG0.writeInt(i2);
            x3gVar.H0(parcelG0, 16);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void g(Context context, boolean z) {
        boolean z2 = false;
        mod modVar = this.d;
        if (!z) {
            modVar.R(false);
            return;
        }
        int iD = d8.d(context, "android.permission.ACCESS_FINE_LOCATION");
        int iD2 = d8.d(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (iD == 0 && iD2 == 0) {
            z2 = true;
        }
        modVar.R(z2);
    }
}
