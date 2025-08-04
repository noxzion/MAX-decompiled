package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class r2g extends bzf {
    public final /* synthetic */ int d;
    public final /* synthetic */ vde e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2g(int i, vde vdeVar) {
        super("com.google.android.gms.location.internal.ISettingsCallbacks", 5);
        this.d = i;
        switch (i) {
            case 1:
                this.e = vdeVar;
                super("com.google.android.gms.location.internal.ILocationStatusCallback", 5);
                break;
            default:
                this.e = vdeVar;
                break;
        }
    }

    @Override // defpackage.bzf
    public final boolean I0(Parcel parcel, int i) {
        switch (this.d) {
            case 0:
                if (i == 1) {
                    qm7 qm7Var = (qm7) t1g.a(parcel, qm7.CREATOR);
                    t1g.c(parcel);
                    ete.Y(qm7Var.a, new jk9(), this.e);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    Status status = (Status) t1g.a(parcel, Status.CREATOR);
                    Location location = (Location) t1g.a(parcel, Location.CREATOR);
                    t1g.c(parcel);
                    ete.Y(status, location, this.e);
                    break;
                }
                break;
        }
        return true;
    }
}
