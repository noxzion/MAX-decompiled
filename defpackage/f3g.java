package defpackage;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class f3g extends o3 {
    public static final Parcelable.Creator<f3g> CREATOR = new o1g(8);
    public final PendingIntent X;
    public final x5g Y;
    public final String Z;
    public final int a;
    public final e3g b;
    public final t6g c;
    public final m6g o;

    public f3g(int i, e3g e3gVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        t6g q6gVar;
        m6g h6gVar;
        this.a = i;
        this.b = e3gVar;
        x5g n5gVar = null;
        if (iBinder != null) {
            int i2 = s6g.d;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            q6gVar = iInterfaceQueryLocalInterface instanceof t6g ? (t6g) iInterfaceQueryLocalInterface : new q6g(iBinder, "com.google.android.gms.location.ILocationListener", 2);
        } else {
            q6gVar = null;
        }
        this.c = q6gVar;
        this.X = pendingIntent;
        if (iBinder2 != null) {
            int i3 = u2g.e;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            h6gVar = iInterfaceQueryLocalInterface2 instanceof m6g ? (m6g) iInterfaceQueryLocalInterface2 : new h6g(iBinder2, "com.google.android.gms.location.ILocationCallback", 2);
        } else {
            h6gVar = null;
        }
        this.o = h6gVar;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            n5gVar = iInterfaceQueryLocalInterface3 instanceof x5g ? (x5g) iInterfaceQueryLocalInterface3 : new n5g(iBinder3, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", 2);
        }
        this.Y = n5gVar;
        this.Z = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(this.a);
        ek8.j0(parcel, 2, this.b, i);
        t6g t6gVar = this.c;
        ek8.i0(parcel, 3, t6gVar == null ? null : t6gVar.asBinder());
        ek8.j0(parcel, 4, this.X, i);
        m6g m6gVar = this.o;
        ek8.i0(parcel, 5, m6gVar == null ? null : m6gVar.asBinder());
        x5g x5gVar = this.Y;
        ek8.i0(parcel, 6, x5gVar != null ? x5gVar.asBinder() : null);
        ek8.k0(parcel, 8, this.Z);
        ek8.o0(parcel, iN0);
    }
}
