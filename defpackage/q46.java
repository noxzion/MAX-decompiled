package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class q46 implements Parcelable {
    public static final Parcelable.Creator<q46> CREATOR = new w33(27);
    public static final q46 x0 = new q46(true, true, true, false, hw4.a, false, false);
    public final List X;
    public final boolean Y;
    public final boolean Z;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean o;
    public final boolean w0;

    public q46(boolean z, boolean z2, boolean z3, boolean z4, List list, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.o = z4;
        this.X = list;
        this.Y = z5;
        this.Z = z6;
        this.w0 = !z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q46)) {
            return false;
        }
        q46 q46Var = (q46) obj;
        return this.a == q46Var.a && this.b == q46Var.b && this.c == q46Var.c && this.o == q46Var.o && hhd.f(this.X, q46Var.X) && this.Y == q46Var.Y && this.Z == q46Var.Z;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.Z) + th2.f(c3d.f(this.X, th2.f(th2.f(th2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.o), 31), 31, this.Y);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryMode(needCameraView=");
        sb.append(this.a);
        sb.append(", useVideos=");
        sb.append(this.b);
        sb.append(", multiSelectionEnabled=");
        sb.append(this.c);
        sb.append(", isMessageEdit=");
        sb.append(this.o);
        sb.append(", selectedItems=");
        sb.append(this.X);
        sb.append(", profileCreation=");
        sb.append(this.Y);
        sb.append(", useTopInset=");
        return hr1.j(sb, this.Z, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a ? 1 : 0);
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.o ? 1 : 0);
        List list = this.X;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Parcelable) it.next(), i);
        }
        parcel.writeInt(this.Y ? 1 : 0);
        parcel.writeInt(this.Z ? 1 : 0);
    }
}
