package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class dnd extends pmd {
    public static final Parcelable.Creator<dnd> CREATOR = new xkd(7);
    public final List a;

    public dnd(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new bnd(parcel));
        }
        this.a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            bnd bndVar = (bnd) list.get(i2);
            parcel.writeLong(bndVar.a);
            parcel.writeByte(bndVar.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(bndVar.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(bndVar.d ? (byte) 1 : (byte) 0);
            List list2 = bndVar.f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                zmd zmdVar = (zmd) list2.get(i3);
                parcel.writeInt(zmdVar.a);
                parcel.writeLong(zmdVar.b);
            }
            parcel.writeLong(bndVar.e);
            parcel.writeByte(bndVar.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(bndVar.h);
            parcel.writeInt(bndVar.i);
            parcel.writeInt(bndVar.j);
            parcel.writeInt(bndVar.k);
        }
    }

    public dnd(ArrayList arrayList) {
        this.a = Collections.unmodifiableList(arrayList);
    }
}
