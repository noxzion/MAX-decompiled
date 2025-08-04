package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class vz1 extends o3 {
    public static final Parcelable.Creator<vz1> CREATOR = new h6(16);
    public final tk7 a;
    public final Uri b;

    public vz1(tk7 tk7Var, Uri uri) {
        this.a = tk7Var;
        this.b = uri;
    }

    @Override // defpackage.o3, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
    }
}
