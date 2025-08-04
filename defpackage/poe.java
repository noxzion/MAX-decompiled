package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class poe implements Parcelable {
    public final ooe a;
    public final List b;
    public static final poe c = new poe(ooe.y0, Collections.emptyList());
    public static final Parcelable.Creator<poe> CREATOR = new xkd(19);

    public poe(ooe ooeVar, List list) {
        this.a = ooeVar;
        this.b = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || poe.class != obj.getClass()) {
            return false;
        }
        poe poeVar = (poe) obj;
        if (this.a.equals(poeVar.a)) {
            return this.b.equals(poeVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackContainer{videoTrack=" + this.a + ", audioTracks=" + this.b + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeTypedList(this.b);
    }

    public poe(Parcel parcel) {
        this.a = (ooe) parcel.readParcelable(ooe.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        parcel.readTypedList(arrayList, ooe.CREATOR);
    }
}
