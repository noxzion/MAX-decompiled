package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* loaded from: classes.dex */
public final class u2g extends bzf implements m6g {
    public static final /* synthetic */ int e = 0;
    public final ud d;

    public u2g(ud udVar) {
        super("com.google.android.gms.location.ILocationCallback", 5);
        this.d = udVar;
    }

    @Override // defpackage.bzf
    public final boolean I0(Parcel parcel, int i) {
        ud udVar = this.d;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) t1g.a(parcel, LocationResult.CREATOR);
            t1g.c(parcel);
            udVar.x().b(new vle(locationResult));
        } else if (i == 2) {
            LocationAvailability locationAvailability = (LocationAvailability) t1g.a(parcel, LocationAvailability.CREATOR);
            t1g.c(parcel);
            udVar.x().b(new ygd(locationAvailability));
        } else {
            if (i != 3) {
                return false;
            }
            u();
        }
        return true;
    }

    @Override // defpackage.m6g
    public final void u() {
        this.d.x().b(new lyf(this));
    }
}
