package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class r5g extends bzf implements x5g {
    public r5g() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", 5);
    }

    @Override // defpackage.bzf
    public final boolean I0(Parcel parcel, int i) {
        if (i == 1) {
            y4g y4gVar = (y4g) t1g.a(parcel, y4g.CREATOR);
            t1g.c(parcel);
            h(y4gVar);
        } else {
            if (i != 2) {
                return false;
            }
            b0();
        }
        return true;
    }
}
