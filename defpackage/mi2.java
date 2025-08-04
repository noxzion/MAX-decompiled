package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public enum mi2 implements Parcelable {
    DEFAULT,
    /* JADX INFO: Fake field, exist only in values array */
    SCHEDULED_SEND;

    public static final Parcelable.Creator<mi2> CREATOR;
    public static final gf6 b;
    public final r7e a = new r7e(new nl1(9, this));

    static {
        xhd xhdVar = md4.o;
        b = new gf6(8);
        CREATOR = new h6(25);
    }

    mi2() {
        name().substring(0, 3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
