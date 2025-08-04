package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class w05 implements x29 {
    public static final Parcelable.Creator<w05> CREATOR;
    public static final xu5 Z;
    public static final xu5 w0;
    public final byte[] X;
    public int Y;
    public final String a;
    public final String b;
    public final long c;
    public final long o;

    static {
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l("application/id3");
        Z = uu5Var.a();
        uu5 uu5Var2 = new uu5();
        uu5Var2.m = c49.l("application/x-scte35");
        w0 = uu5Var2.a();
        CREATOR = new w33(18);
    }

    public w05(String str, String str2, long j, long j2, byte[] bArr) {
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
        if (obj == null || w05.class != obj.getClass()) {
            return false;
        }
        w05 w05Var = (w05) obj;
        return this.c == w05Var.c && this.o == w05Var.o && oze.a(this.a, w05Var.a) && oze.a(this.b, w05Var.b) && Arrays.equals(this.X, w05Var.X);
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

    @Override // defpackage.x29
    public final xu5 k() {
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

    @Override // defpackage.x29
    public final byte[] o() {
        if (k() != null) {
            return this.X;
        }
        return null;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.o + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.o);
        parcel.writeByteArray(this.X);
    }

    public w05(Parcel parcel) {
        String string = parcel.readString();
        int i = oze.a;
        this.a = string;
        this.b = parcel.readString();
        this.c = parcel.readLong();
        this.o = parcel.readLong();
        this.X = parcel.createByteArray();
    }
}
