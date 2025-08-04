package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class v05 implements w29 {
    public static final Parcelable.Creator<v05> CREATOR;
    public static final vu5 Z;
    public static final vu5 w0;
    public final byte[] X;
    public int Y;
    public final String a;
    public final String b;
    public final long c;
    public final long o;

    static {
        tu5 tu5Var = new tu5();
        tu5Var.k = "application/id3";
        Z = tu5Var.a();
        tu5 tu5Var2 = new tu5();
        tu5Var2.k = "application/x-scte35";
        w0 = tu5Var2.a();
        CREATOR = new w33(17);
    }

    public v05(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.o = j2;
        this.X = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v05.class != obj.getClass()) {
            return false;
        }
        v05 v05Var = (v05) obj;
        return this.c == v05Var.c && this.o == v05Var.o && mze.a(this.a, v05Var.a) && mze.a(this.b, v05Var.b) && Arrays.equals(this.X, v05Var.X);
    }

    public final int hashCode() {
        if (this.Y == 0) {
            String str = this.a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.c;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.o;
            this.Y = Arrays.hashCode(this.X) + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.Y;
    }

    @Override // defpackage.w29
    public final vu5 k() {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return w0;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return Z;
            default:
                return null;
        }
    }

    @Override // defpackage.w29
    public final byte[] o() {
        if (k() != null) {
            return this.X;
        }
        return null;
    }

    public final String toString() {
        String str = this.a;
        int iE = me4.e(79, str);
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(me4.e(iE, str2));
        sb.append("EMSG: scheme=");
        sb.append(str);
        sb.append(", id=");
        sb.append(this.o);
        sb.append(", durationMs=");
        sb.append(this.c);
        sb.append(", value=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.o);
        parcel.writeByteArray(this.X);
    }

    public v05(Parcel parcel) {
        String string = parcel.readString();
        int i = mze.a;
        this.a = string;
        this.b = parcel.readString();
        this.c = parcel.readLong();
        this.o = parcel.readLong();
        this.X = parcel.createByteArray();
    }
}
