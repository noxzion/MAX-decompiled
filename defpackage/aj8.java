package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class aj8 implements Parcelable {
    public static final Parcelable.Creator<aj8> CREATOR = new vf7(16);
    public final long a;
    public final ch2 b;
    public final boolean c;
    public final Integer o;

    public /* synthetic */ aj8(long j, ch2 ch2Var, Integer num, int i) {
        this(j, ch2Var, true, (i & 8) != 0 ? null : num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj8)) {
            return false;
        }
        aj8 aj8Var = (aj8) obj;
        return this.a == aj8Var.a && this.b == aj8Var.b && this.c == aj8Var.c && hhd.f(this.o, aj8Var.o);
    }

    public final int hashCode() {
        int iF = th2.f((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
        Integer num = this.o;
        return iF + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "MembersListArgs(chatId=" + this.a + ", chatMemberType=" + this.b + ", isLongClickEnabled=" + this.c + ", memberLimit=" + this.o + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        parcel.writeLong(this.a);
        parcel.writeString(this.b.name());
        parcel.writeInt(this.c ? 1 : 0);
        Integer num = this.o;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
    }

    public aj8(long j, ch2 ch2Var, boolean z, Integer num) {
        this.a = j;
        this.b = ch2Var;
        this.c = z;
        this.o = num;
    }
}
