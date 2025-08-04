package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public abstract class z1g extends bzf implements b6g {
    @Override // defpackage.bzf
    public final boolean J0(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case HttpStatus.SC_SWITCHING_PROTOCOLS /* 101 */:
                throw new UnsupportedOperationException();
            case HttpStatus.SC_PROCESSING /* 102 */:
                g((Status) s3g.a(parcel, Status.CREATOR));
                break;
            case 103:
                n((Status) s3g.a(parcel, Status.CREATOR));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public void g(Status status) {
        throw new UnsupportedOperationException();
    }

    public void n(Status status) {
        throw new UnsupportedOperationException();
    }
}
