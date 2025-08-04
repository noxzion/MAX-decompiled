package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ujb implements Parcelable {
    public static final Parcelable.Creator<ujb> CREATOR = new x3b(9);
    public final rjb a;

    public ujb(rjb rjbVar) {
        this.a = rjbVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ujb) && hhd.f(this.a, ((ujb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "QualityParc(value=" + this.a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        rjb rjbVar = this.a;
        parcel.writeString(rjbVar.a.a);
        parcel.writeInt(rjbVar.b);
        parcel.writeInt(rjbVar.c);
        parcel.writeInt(rjbVar.d);
        parcel.writeLong(rjbVar.e);
        parcel.writeByte(rjbVar.f ? (byte) 1 : (byte) 0);
    }
}
