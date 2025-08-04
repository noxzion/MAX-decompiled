package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class cnd extends omd {
    public static final Parcelable.Creator<cnd> CREATOR = new xkd(6);
    public final List a;

    public cnd(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new and(parcel));
        }
        this.a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            and andVar = (and) list.get(i2);
            parcel.writeLong(andVar.a);
            parcel.writeByte(andVar.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(andVar.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(andVar.d ? (byte) 1 : (byte) 0);
            List list2 = andVar.f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                ymd ymdVar = (ymd) list2.get(i3);
                parcel.writeInt(ymdVar.a);
                parcel.writeLong(ymdVar.b);
            }
            parcel.writeLong(andVar.e);
            parcel.writeByte(andVar.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(andVar.h);
            parcel.writeInt(andVar.i);
            parcel.writeInt(andVar.j);
            parcel.writeInt(andVar.k);
        }
    }

    public cnd(ArrayList arrayList) {
        this.a = Collections.unmodifiableList(arrayList);
    }
}
