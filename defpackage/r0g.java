package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class r0g extends bzf {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0g(hy5 hy5Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", 1);
        this.e = hy5Var;
    }

    @Override // defpackage.bzf
    public final boolean H0(int i, Parcel parcel, Parcel parcel2) throws SecurityException {
        Object d1gVar;
        x3g x3gVar;
        int i2 = 20;
        Object obj = this.e;
        int i3 = 0;
        int i4 = 1;
        switch (this.d) {
            case 0:
                if (i != 1) {
                    return false;
                }
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    d1gVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                    d1gVar = iInterfaceQueryLocalInterface instanceof f1g ? (f1g) iInterfaceQueryLocalInterface : new d1g(strongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", 3);
                }
                u1g.a(parcel);
                a24.o(d1gVar);
                oh0 oh0Var = (oh0) ((hy5) obj).b;
                nt7 nt7Var = oh0Var.a;
                nt7Var.getClass();
                try {
                    d1g d1gVar2 = (d1g) d1gVar;
                    Parcel parcelR = d1gVar2.R(d1gVar2.G0(), 30);
                    un6 un6VarK0 = ks9.K0(parcelR.readStrongBinder());
                    parcelR.recycle();
                    Object objL0 = ks9.L0(un6VarK0);
                    if (objL0 instanceof Long) {
                        Long l = (Long) objL0;
                        l.getClass();
                        sh0 sh0Var = (sh0) nt7Var.a.get(l);
                        af9 af9Var = oh0Var.b;
                        if (sh0Var != null) {
                            av7 av7Var = sh0Var.b;
                            af9Var.getClass();
                            af9Var.o(new bi0(av7Var, i3));
                        } else {
                            sh0 sh0Var2 = (sh0) nt7Var.b.get(l);
                            if (sh0Var2 != null) {
                                av7 av7Var2 = sh0Var2.b;
                                af9Var.getClass();
                                af9Var.o(new bi0(av7Var2, i4));
                            }
                        }
                        i3 = 1;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                } catch (RemoteException e) {
                    throw new RuntimeRemoteException(e);
                }
            case 1:
                if (i != 1) {
                    return false;
                }
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    x3gVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    x3gVar = iInterfaceQueryLocalInterface2 instanceof x3g ? (x3g) iInterfaceQueryLocalInterface2 : new x3g(strongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", 3);
                }
                u1g.a(parcel);
                qe4 qe4Var = new qe4(x3gVar);
                x3e x3eVar = (x3e) obj;
                x3eVar.getClass();
                try {
                    x3g x3gVar2 = (x3g) qe4Var.b;
                    Parcel parcelG0 = x3gVar2.G0();
                    parcelG0.writeInt(0);
                    parcelG0.writeInt(0);
                    parcelG0.writeInt(0);
                    parcelG0.writeInt(0);
                    x3gVar2.H0(parcelG0, 39);
                    nt7 nt7Var2 = new nt7(new mod(i2, qe4Var), x3eVar.a, x3eVar.b, new g02(8), new qr4(7), new zl3(), new j67(15), new j67(16), new j67(17), new j67(18));
                    af9 af9Var2 = x3eVar.c;
                    af9Var2.O0 = nt7Var2;
                    kt7 kt7Var = af9Var2.P0;
                    boolean z = kt7Var.c;
                    boolean z2 = kt7Var.d;
                    boolean z3 = kt7Var.e;
                    Context context = (Context) af9Var2.b;
                    nt7Var2.g(context, z3);
                    mod modVar = nt7Var2.d;
                    qe4 qe4Var2 = (qe4) modVar.b;
                    vle vleVar = qe4Var2.z() == null ? null : new vle(qe4Var2.z());
                    if (vleVar != null) {
                        ple pleVar = (ple) vleVar.a;
                        pleVar.getClass();
                        g2g g2gVar = (g2g) pleVar.a;
                        try {
                            Parcel parcelG02 = g2gVar.G0();
                            parcelG02.writeInt(z ? 1 : 0);
                            g2gVar.H0(parcelG02, 1);
                            try {
                                Parcel parcelG03 = g2gVar.G0();
                                parcelG03.writeInt(z2 ? 1 : 0);
                                g2gVar.H0(parcelG03, 5);
                                try {
                                    Parcel parcelG04 = g2gVar.G0();
                                    parcelG04.writeInt(z2 ? 1 : 0);
                                    g2gVar.H0(parcelG04, 20);
                                    try {
                                        Parcel parcelG05 = g2gVar.G0();
                                        parcelG05.writeInt(0);
                                        g2gVar.H0(parcelG05, 18);
                                        try {
                                            Parcel parcelG06 = g2gVar.G0();
                                            parcelG06.writeInt(0);
                                            g2gVar.H0(parcelG06, 3);
                                        } catch (RemoteException e2) {
                                            throw new RuntimeRemoteException(e2);
                                        }
                                    } catch (RemoteException e3) {
                                        throw new RuntimeRemoteException(e3);
                                    }
                                } catch (RemoteException e4) {
                                    throw new RuntimeRemoteException(e4);
                                }
                            } catch (RemoteException e5) {
                                throw new RuntimeRemoteException(e5);
                            }
                        } catch (RemoteException e6) {
                            throw new RuntimeRemoteException(e6);
                        }
                    }
                    nt7Var2.f(kt7Var.f);
                    double d = kt7Var.a;
                    if (d != 1.401298464324817E-45d) {
                        double d2 = kt7Var.b;
                        if (d2 != 1.401298464324817E-45d) {
                            nt7Var2.d(d, d2, Float.valueOf(kt7Var.g), Float.valueOf(kt7Var.h), Float.valueOf(kt7Var.i));
                        }
                    }
                    hy5 hy5Var = new hy5(16, new oh0(nt7Var2, af9Var2));
                    qe4 qe4Var3 = (qe4) modVar.b;
                    qe4Var3.H(hy5Var);
                    qe4Var3.I(new hy5(15, new oh0(nt7Var2, af9Var2)));
                    if (km4.y0.n(context).g().g() == c33.b) {
                        nt7 nt7Var3 = af9Var2.O0;
                        int i5 = tsb.google_map_night_style;
                        if (i5 == 0) {
                            nt7Var3.getClass();
                        } else {
                            ut7 ut7Var = (ut7) nt7Var3.c.get(Integer.valueOf(i5));
                            if (ut7Var != null) {
                                ((qe4) nt7Var3.d.b).G(ut7Var.a);
                            } else {
                                tic.b(nt7Var3.n);
                                yhd yhdVarI = new mv9(1, new ph0(nt7Var3, context, i5, i3)).m(nt7Var3.f).i(de.a());
                                pn1 pn1Var = new pn1(new hc0(i5, i4, nt7Var3), 2, new pv0(28));
                                yhdVarI.k(pn1Var);
                                nt7Var3.n = pn1Var;
                            }
                        }
                    } else {
                        nt7 nt7Var4 = af9Var2.O0;
                        tic.b(nt7Var4.n);
                        ((qe4) nt7Var4.d.b).G(null);
                    }
                    for (be9 be9Var : (Set) af9Var2.a) {
                        be9Var.e2();
                        be9Var.d2();
                        long j = be9Var.G0.h;
                        if (j != 0) {
                            be9Var.g2(j);
                        }
                        be9Var.Y.a(be9Var);
                    }
                    parcel2.writeNoException();
                    return true;
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                }
            default:
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
                int i6 = u1g.a;
                LatLng latLngCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                u1g.a(parcel);
                oh0 oh0Var2 = (oh0) ((hy5) obj).b;
                oh0Var2.a.getClass();
                af9 af9Var3 = oh0Var2.b;
                af9Var3.getClass();
                Iterator it = ((Set) af9Var3.a).iterator();
                while (it.hasNext()) {
                    ((be9) it.next()).getClass();
                }
                parcel2.writeNoException();
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0g(hy5 hy5Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMapClickListener", 1);
        this.e = hy5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0g(x3e x3eVar) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", 1);
        this.e = x3eVar;
    }
}
