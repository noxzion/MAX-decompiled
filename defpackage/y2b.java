package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class y2b implements Parcelable {
    public static final Parcelable.Creator<y2b> CREATOR = new ch9(29);
    public final Map a;
    public final List b;
    public final mi9 c;

    public y2b(LinkedHashMap linkedHashMap, ArrayList arrayList, mi9 mi9Var) {
        this.a = linkedHashMap;
        this.b = arrayList;
        this.c = mi9Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y2b)) {
            return false;
        }
        y2b y2bVar = (y2b) obj;
        return hhd.f(this.a, y2bVar.a) && hhd.f(this.b, y2bVar.b) && hhd.f(this.c, y2bVar.c);
    }

    public final int hashCode() {
        int iF = c3d.f(this.b, this.a.hashCode() * 31, 31);
        mi9 mi9Var = this.c;
        return iF + (mi9Var == null ? 0 : mi9Var.hashCode());
    }

    public final String toString() {
        return "PresetAvatarsModel(categories=" + this.a + ", avatars=" + this.b + ", selectedAvatar=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Map map = this.a;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeInt(((Number) entry.getKey()).intValue());
            parcel.writeString((String) entry.getValue());
        }
        List list = this.b;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((mi9) it.next()).writeToParcel(parcel, i);
        }
        mi9 mi9Var = this.c;
        if (mi9Var == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mi9Var.writeToParcel(parcel, i);
        }
    }
}
