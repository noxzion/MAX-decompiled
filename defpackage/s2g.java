package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class s2g extends bzf {
    public final /* synthetic */ Object d;
    public final /* synthetic */ vde e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2g(Boolean bool, vde vdeVar) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 0);
        this.d = bool;
        this.e = vdeVar;
    }

    @Override // defpackage.bzf
    public final boolean G0(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Status status = (Status) kzf.a(parcel, Status.CREATOR);
        kzf.b(parcel);
        ete.Y(status, this.d, this.e);
        return true;
    }
}
