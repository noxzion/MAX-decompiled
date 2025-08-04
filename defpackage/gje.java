package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class gje extends omd {
    public static final Parcelable.Creator<gje> CREATOR = new xkd(17);
    public final long a;
    public final long b;

    public gje(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static long a(long j, yze yzeVar) {
        long jV = yzeVar.v();
        if ((128 & jV) != 0) {
            return 8589934591L & ((((jV & 1) << 32) | yzeVar.w()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
    }
}
